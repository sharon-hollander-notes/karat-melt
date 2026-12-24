import com.spotgoldvalue.karatmelt.MeltPot;
public class MeltPotCheck {
  static int n;
  static void eq(double a,double b){ if(Math.abs(a-b)>1e-9) throw new AssertionError(a+" != "+b); n++; }
  static void fails(Runnable r){ try{r.run();}catch(IllegalArgumentException|IllegalStateException e){n++;return;} throw new AssertionError("no error"); }
  public static void main(String[] x){
    MeltPot p=MeltPot.empty().addKarat(10,10).addKarat(10,18);
    eq(p.karat(),14); eq(p.totalGrams(),20); eq(p.fineGrams(),280/24.0);
    double a=p.alloyToReach(10); eq(a,8);
    eq(p.fineGrams()/(p.totalGrams()+a)*24,10);
    double g=p.fineGoldToReach(18); eq(p.addKarat(g,24).karat(),18); eq(g,80/6.0);
    eq(p.alloyToReach(14),0); eq(p.fineGoldToReach(14),0);
    eq(MeltPot.empty().addFineness(5,750).karat(),18); eq(MeltPot.empty().addFineness(5,585).fineness(),585);
    eq(MeltPot.empty().totalGrams(),0);
    fails(()->MeltPot.empty().karat()); fails(()->MeltPot.empty().alloyToReach(10)); fails(()->p.alloyToReach(18)); fails(()->p.fineGoldToReach(10)); fails(()->p.fineGoldToReach(24));
    fails(()->p.addKarat(0,14)); fails(()->p.addKarat(-1,14)); fails(()->p.addKarat(Double.NaN,14)); fails(()->p.addKarat(1,25)); fails(()->p.addKarat(1,Double.NaN)); fails(()->p.addFineness(1,1001));
    System.out.println(p+" checks passed: "+n);
  }
}
