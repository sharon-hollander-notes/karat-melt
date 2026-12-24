# karat-melt

Melt a 10K ring with an 18K chain and what do you have? If both weigh the same,
14K. When the weights differ, the average of the karats is wrong, because each
piece counts by its weight.

```java
MeltPot pot = MeltPot.empty()
        .addKarat(10, 10)       // 10 g of 10K
        .addKarat(10, 18);      // 10 g of 18K

pot.karat();                    // 14.0
pot.fineGrams();                // 11.67 g of pure gold
pot.alloyToReach(10);           // 8.0 g of alloy brings it down to 10K
pot.fineGoldToReach(18);        // 13.33 g of 24K brings it up to 18K
```

Stamps in parts per thousand work too: `addFineness(5, 585)`.

## Good to know

- Weights are in grams. No melt loss is included, and real melts lose a little.
- Solder, stones and plating are not gold. Take them out of the weight first.
- 14K is 583.3 by karat, but the stamp is 585. Use the method that matches what
  you know about the piece.
- Gold can bring a pot close to 24K but never to exactly 24K. That needs refining,
  so `fineGoldToReach(24)` throws an error.

Java 8 or later. No dependencies. MIT license.

To see what the gold in the pot is worth today: https://spotgoldvalue.com
