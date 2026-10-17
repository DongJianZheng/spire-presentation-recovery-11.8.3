package com.spire.presentation.packages;

public class sprbfs extends sprros {
   private static final String spr_u2026_ = "adj2";
   private static final String spr_u203C_ = "adj1";
   private static final String spr_u201D_ = "adj4";
   private static final String spr_u2031_ = "adj3";

   public sprbfs(sprgms sprgms) {
      super(sprgms);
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
      double a;
      double d2 = spr_u2444__u2543_/* $VF was: spr⑄╃ */(
         a = spr_u2102__u2543_/* $VF was: sprℂ╃ */(0.0, Double.valueOf(this.spr_u2555__u253C_/* $VF was: spr╕┼ */().spr_u251A_/* $VF was: spr┚ */("adj2")), d0), 2.0, 1.0
      );
      double d3 = spr_u2102__u2543_/* $VF was: sprℂ╃ */(0.0, Double.valueOf(this.spr_u2555__u253C_/* $VF was: spr╕┼ */().spr_u251A_/* $VF was: spr┚ */("adj1")), d2);
      double d4 = spr_u2444__u2543_/* $VF was: spr⑄╃ */(
         50000.0,
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(),
         Math.min(
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(),
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */()
         )
      );
      double ax;
      double d6 = spr_u2444__u2543_/* $VF was: spr⑄╃ */(
         ax = spr_u2102__u2543_/* $VF was: sprℂ╃ */(0.0, Double.valueOf(this.spr_u2555__u253C_/* $VF was: spr╕┼ */().spr_u251A_/* $VF was: spr┚ */("adj3")), d4),
         Math.min(
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(),
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */()
         ),
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */() / 2.0
      );
      double d7 = spr_u2553__u2543_/* $VF was: spr╓╃ */(100000.0, 0.0, d6);
      double d8 = spr_u2102__u2543_/* $VF was: sprℂ╃ */(0.0, Double.valueOf(this.spr_u2555__u253C_/* $VF was: spr╕┼ */().spr_u251A_/* $VF was: spr┚ */("adj4")), d7);
      double axx = spr_u2444__u2543_/* $VF was: spr⑄╃ */(
         Math.min(
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(),
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */()
         ),
         a,
         100000.0
      );
      double axxx = spr_u2444__u2543_/* $VF was: spr⑄╃ */(
         Math.min(
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(),
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */()
         ),
         d3,
         200000.0
      );
      double axxxx = spr_u2553__u2543_/* $VF was: spr╓╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 2.0, 0.0, axx);
      double axxxxx = spr_u2553__u2543_/* $VF was: spr╓╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 2.0, 0.0, axxx);
      double axxxxxx = spr_u2553__u2543_/* $VF was: spr╓╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 2.0, axxx, 0.0);
      double axxxxxxx = spr_u2553__u2543_/* $VF was: spr╓╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 2.0, axx, 0.0);
      double axxxxxxxx = spr_u2444__u2543_/* $VF was: spr⑄╃ */(
         Math.min(
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(),
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */()
         ),
         ax,
         100000.0
      );
      double axxxxxxxxx = spr_u2553__u2543_/* $VF was: spr╓╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(), 0.0, axxxxxxxx);
      double axxxxxxxxxx = spr_u2444__u2543_/* $VF was: spr⑄╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(), d8, 200000.0);
      double axxxxxxxxxxx = spr_u2553__u2543_/* $VF was: spr╓╃ */(
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */() / 2.0, 0.0, axxxxxxxxxx
      );
      double d19 = spr_u2553__u2543_/* $VF was: spr╓╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */() / 2.0, axxxxxxxxxx, 0.0);
      sprqms axxxxxxxxxxxx;
      sprqms sprqmsx = axxxxxxxxxxxx = new sprqms(this.spr_u2514__u2544_/* $VF was: spr└╄ */());
      axxxxxxxxxxxx.spr_u2543__u2547_/* $VF was: spr╃╇ */(
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(),
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(),
         sprpis.spr_u2020_,
         false,
         true
      );
      axxxxxxxxxxxx.spr_u2242__u2512_/* $VF was: spr≂┒ */(0.0, axxxxxxxxxxx);
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axxxxx, axxxxxxxxxxx);
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axxxxx, axxxxxxxx);
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axxxx, axxxxxxxx);
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 2.0, 0.0);
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axxxxxxx, axxxxxxxx);
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axxxxxx, axxxxxxxx);
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axxxxxx, axxxxxxxxxxx);
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(), axxxxxxxxxxx);
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(), d19);
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axxxxxx, d19);
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axxxxxx, axxxxxxxxx);
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axxxxxxx, axxxxxxxxx);
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 2.0,
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */()
      );
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axxxx, axxxxxxxxx);
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axxxxx, axxxxxxxxx);
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axxxxx, d19);
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(0.0, d19);
      sprqmsx.spr_u252B__u00AE_/* $VF was: spr┫® */();
      axxxxxxxxxxxx.spr_u21AE__u2557_/* $VF was: spr↮╗ */(
         new sprjbs(0.0, axxxxxxxxxxx, this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(), d19)
      );
      return sprqmsx;
   }

   @Override
   public sprnhs spr_u25A5__u2530_/* $VF was: spr▥┰ */() {
      return sprnhs.spr_u2515_;
   }

   @Override
   public void spr_u2508__u2544_/* $VF was: spr┈╄ */(sprkfa sprkfa) {
      sprkfa.spr_u2582__u00A9_/* $VF was: spr▂© */("adj1", 25000.0);
      sprkfa.spr_u2582__u00A9_/* $VF was: spr▂© */("adj2", 25000.0);
      sprkfa.spr_u2582__u00A9_/* $VF was: spr▂© */("adj3", 25000.0);
      sprkfa.spr_u2582__u00A9_/* $VF was: spr▂© */("adj4", 48123.0);
   }
}
