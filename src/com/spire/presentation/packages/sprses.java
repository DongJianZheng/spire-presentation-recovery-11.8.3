package com.spire.presentation.packages;

public class sprses extends sprros {
   private static final String spr_u201D_ = "adj2";
   private static final String spr_u2031_ = "adj1";

   public sprses(sprgms sprgms) {
      super(sprgms);
   }

   @Override
   public sprnhs spr_u25A5__u2530_/* $VF was: spr▥┰ */() {
      return sprnhs.spr_u2247_;
   }

   @Override
   public void spr_u2508__u2544_/* $VF was: spr┈╄ */(sprkfa sprkfa) {
      sprkfa.spr_u2582__u00A9_/* $VF was: spr▂© */("adj1", 25000.0);
      sprkfa.spr_u2582__u00A9_/* $VF was: spr▂© */("adj2", 25000.0);
   }

   @Override
   public sprqms spr_u2527__u2557_/* $VF was: spr┧╗ */() {
      double d0 = spr_u2444__u2543_/* $VF was: spr⑄╃ */(
         50000.0,
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(),
         Math.min(
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(),
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */()
         )
      );
      double d1 = spr_u2102__u2543_/* $VF was: sprℂ╃ */(0.0, Double.valueOf(this.spr_u2555__u253C_/* $VF was: spr╕┼ */().spr_u251A_/* $VF was: spr┚ */("adj1")), d0);
      double d2 = spr_u2102__u2543_/* $VF was: sprℂ╃ */(0.0, Double.valueOf(this.spr_u2555__u253C_/* $VF was: spr╕┼ */().spr_u251A_/* $VF was: spr┚ */("adj2")), d0);
      double a = spr_u2444__u2543_/* $VF was: spr⑄╃ */(
         Math.min(
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(),
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */()
         ),
         d1,
         200000.0
      );
      double ax = spr_u2444__u2543_/* $VF was: spr⑄╃ */(
         Math.min(
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(),
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */()
         ),
         d1,
         100000.0
      );
      double axx = spr_u2444__u2543_/* $VF was: spr⑄╃ */(
         Math.min(
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(),
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */()
         ),
         d2,
         100000.0
      );
      double axxx = spr_u2553__u2543_/* $VF was: spr╓╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(), 0.0, axx);
      double axxxx = spr_u251C__u2544_/* $VF was: spr├╄ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(), axxx, 2.0);
      double d8 = spr_u2444__u2543_/* $VF was: spr⑄╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 3.0, d1, d0);
      double axxxxx = Math.max(d1, d2);
      double axxxxxx = spr_u2444__u2543_/* $VF was: spr⑄╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */() / 3.0, axxxxx, d0);
      double axxxxxxx = spr_u2444__u2543_/* $VF was: spr⑄╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 3.0, d2, d0);
      double d12 = spr_u2553__u2543_/* $VF was: spr╓╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(), 0.0, axxxxxxx);
      sprqms axxxxxxxx;
      sprqms sprqmsx = axxxxxxxx = new sprqms(this.spr_u2514__u2544_/* $VF was: spr└╄ */());
      axxxxxxxx.spr_u2543__u2547_/* $VF was: spr╃╇ */(
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(),
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(),
         sprpis.spr_u2020_,
         false,
         true
      );
      axxxxxxxx.spr_u2242__u2512_/* $VF was: spr≂┒ */(0.0, this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */());
      axxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(ax, 0.0);
      axxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axxx, 0.0);
      axxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(),
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */()
      );
      sprqmsx.spr_u252B__u00AE_/* $VF was: spr┫® */();
      axxxxxxxx.spr_u21AE__u2557_/* $VF was: spr↮╗ */(
         new sprjbs(d8, axxxxxx, d12, this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */())
      );
      return sprqmsx;
   }
}
