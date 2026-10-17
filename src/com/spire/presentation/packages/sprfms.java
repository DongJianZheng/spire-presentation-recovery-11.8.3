package com.spire.presentation.packages;

public class sprfms extends sprros {
   private static final String spr_u2031_ = "adj";

   @Override
   public sprqms spr_u2527__u2557_/* $VF was: spr┧╗ */() {
      double a = spr_u2102__u2543_/* $VF was: sprℂ╃ */(0.0, Double.valueOf(this.spr_u2555__u253C_/* $VF was: spr╕┼ */().spr_u251A_/* $VF was: spr┚ */("adj")), 50000.0);
      double ax = spr_u2444__u2543_/* $VF was: spr⑄╃ */(
         Math.min(
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(),
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */()
         ),
         a,
         100000.0
      );
      double d2 = spr_u2553__u2543_/* $VF was: spr╓╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(), 0.0, ax);
      double d3 = spr_u2444__u2543_/* $VF was: spr⑄╃ */(ax, 1.0, 2.0);
      double d4 = spr_u251C__u2544_/* $VF was: spr├╄ */(d2, this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(), 2.0);
      sprqms axx;
      sprqms sprqmsx = axx = new sprqms(this.spr_u2514__u2544_/* $VF was: spr└╄ */());
      axx.spr_u2543__u2547_/* $VF was: spr╃╇ */(
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(),
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(),
         sprpis.spr_u2020_,
         false,
         true
      );
      axx.spr_u2242__u2512_/* $VF was: spr≂┒ */(0.0, 0.0);
      axx.spr_u2509__u250F_/* $VF was: spr┉┏ */(d2, 0.0);
      axx.spr_u2509__u250F_/* $VF was: spr┉┏ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(), ax);
      axx.spr_u2509__u250F_/* $VF was: spr┉┏ */(
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(),
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */()
      );
      axx.spr_u2509__u250F_/* $VF was: spr┉┏ */(0.0, this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */());
      sprqmsx.spr_u252B__u00AE_/* $VF was: spr┫® */();
      axx.spr_u21AE__u2557_/* $VF was: spr↮╗ */(new sprjbs(0.0, d3, d4, this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */()));
      return sprqmsx;
   }

   @Override
   public void spr_u2508__u2544_/* $VF was: spr┈╄ */(sprkfa sprkfa) {
      sprkfa.spr_u2582__u00A9_/* $VF was: spr▂© */("adj", 16667.0);
   }

   @Override
   public sprnhs spr_u25A5__u2530_/* $VF was: spr▥┰ */() {
      return sprnhs.spr_u2530__uFEFF__u2014_;
   }

   public sprfms(sprgms sprgms) {
      super(sprgms);
   }
}
