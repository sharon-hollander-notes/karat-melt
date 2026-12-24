package com.spotgoldvalue.karatmelt;

/**
 * Works out what comes out of the crucible when gold of different karats is melted together.
 *
 * <p>Instances are immutable: every {@code add} returns a new pot. Weights are in grams. The
 * figures assume no metal is lost in the melt.</p>
 */
public final class MeltPot {

    private static final MeltPot EMPTY = new MeltPot(0, 0);

    private final double total;
    private final double fine;

    private MeltPot(double total, double fine) {
        this.total = total;
        this.fine = fine;
    }

    /**
     * Returns a pot with nothing in it.
     *
     * @return the empty pot
     */
    public static MeltPot empty() {
        return EMPTY;
    }

    /**
     * Adds gold described by karat.
     *
     * @param grams weight of the piece, more than 0
     * @param karat karat of the piece, more than 0 and at most 24
     * @return a new pot that includes the piece
     */
    public MeltPot addKarat(double grams, double karat) {
        return add(grams, purityOfKarat(karat));
    }

    /**
     * Adds gold described by its stamp in parts per thousand, such as 585 or 750.
     *
     * @param grams weight of the piece, more than 0
     * @param fineness parts per thousand, more than 0 and at most 1000
     * @return a new pot that includes the piece
     */
    public MeltPot addFineness(double grams, double fineness) {
        if (!(fineness > 0 && fineness <= 1000)) {
            throw new IllegalArgumentException("fineness must be more than 0 and at most 1000: " + fineness);
        }
        return add(grams, fineness / 1000);
    }

    private MeltPot add(double grams, double purity) {
        if (!(grams > 0) || Double.isInfinite(grams)) {
            throw new IllegalArgumentException("grams must be a positive number: " + grams);
        }
        return new MeltPot(total + grams, fine + grams * purity);
    }

    /**
     * Total weight in the pot.
     *
     * @return grams of metal
     */
    public double totalGrams() {
        return total;
    }

    /**
     * Pure gold in the pot.
     *
     * @return grams of fine gold
     */
    public double fineGrams() {
        return fine;
    }

    /**
     * Karat of the melted bar.
     *
     * @return karat from 0 to 24
     * @throws IllegalStateException if the pot is empty
     */
    public double karat() {
        return purity() * 24;
    }

    /**
     * Fineness of the melted bar.
     *
     * @return parts of gold per thousand
     * @throws IllegalStateException if the pot is empty
     */
    public double fineness() {
        return purity() * 1000;
    }

    /**
     * Alloy (metal with no gold in it) needed to bring the pot down to a lower karat.
     *
     * @param targetKarat karat wanted, not above the karat of the pot
     * @return grams of alloy to add
     */
    public double alloyToReach(double targetKarat) {
        double target = purityOfKarat(targetKarat);
        double grams = fine / target - requireMetal();
        if (grams < -1e-9 * total) {
            throw new IllegalArgumentException("alloy cannot raise the karat; use fineGoldToReach");
        }
        return Math.max(0, grams);
    }

    /**
     * Pure 24K gold needed to bring the pot up to a higher karat.
     *
     * @param targetKarat karat wanted, below 24 and not below the karat of the pot
     * @return grams of fine gold to add
     */
    public double fineGoldToReach(double targetKarat) {
        double target = purityOfKarat(targetKarat);
        requireMetal();
        if (target >= 1) {
            throw new IllegalArgumentException("adding gold never reaches exactly 24K; the bar must be refined");
        }
        double grams = (target * total - fine) / (1 - target);
        if (grams < -1e-9 * total) {
            throw new IllegalArgumentException("fine gold cannot lower the karat; use alloyToReach");
        }
        return Math.max(0, grams);
    }

    private double purity() {
        return fine / requireMetal();
    }

    private double requireMetal() {
        if (total == 0) {
            throw new IllegalStateException("the pot is empty");
        }
        return total;
    }

    private static double purityOfKarat(double karat) {
        if (!(karat > 0 && karat <= 24)) {
            throw new IllegalArgumentException("karat must be more than 0 and at most 24: " + karat);
        }
        return karat / 24;
    }

    @Override
    public String toString() {
        return total == 0
                ? "MeltPot[empty]"
                : String.format(java.util.Locale.ROOT, "MeltPot[%.3f g, %.2fK]", total, karat());
    }
}
