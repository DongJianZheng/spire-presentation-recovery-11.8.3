package com.spire.presentation.packages;

public class sprtes extends sprros {
   private static final String spr_u203C_ = "adj2";
   private static final String spr_u201D_ = "adj3";
   private static final String spr_u2031_ = "adj1";

   @Override
   public sprnhs spr_u25A5__u2530_/* $VF was: spr▥┰ */() {
      return sprnhs.spr_uFE3B_;
   }

   @Override
   public void spr_u2508__u2544_/* $VF was: spr┈╄ */(sprkfa sprkfa) {
      sprkfa.spr_u2582__u00A9_/* $VF was: spr▂© */("adj1", 50000.0);
      sprkfa.spr_u2582__u00A9_/* $VF was: spr▂© */("adj2", 50000.0);
      sprkfa.spr_u2582__u00A9_/* $VF was: spr▂© */("adj3", 16667.0);
   }

   public sprtes(sprgms sprgms) {
      super(sprgms);
   }

   @Override
   public sprqms spr_u2527__u2557_/* $VF was: spr┧╗ */() {
      double d0 = spr_u2102__u2543_/* $VF was: sprℂ╃ */(0.0, Double.valueOf(this.spr_u2555__u253C_/* $VF was: spr╕┼ */().spr_u251A_/* $VF was: spr┚ */("adj3")), 33333.0);
      double d1 = spr_u2553__u2543_/* $VF was: spr╓╃ */(100000.0, 0.0, d0);
      double d2 = spr_u2102__u2543_/* $VF was: sprℂ╃ */(0.0, Double.valueOf(this.spr_u2555__u253C_/* $VF was: spr╕┼ */().spr_u251A_/* $VF was: spr┚ */("adj1")), d1);
      double d3 = spr_u2553__u2543_/* $VF was: spr╓╃ */(
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 2.0,
         0.0,
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 32.0
      );
      double d4 = spr_u2444__u2543_/* $VF was: spr⑄╃ */(
         100000.0,
         d3,
         Math.min(
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(),
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */()
         )
      );
      double a = spr_u2102__u2543_/* $VF was: sprℂ╃ */(0.0, Double.valueOf(this.spr_u2555__u253C_/* $VF was: spr╕┼ */().spr_u251A_/* $VF was: spr┚ */("adj2")), d4);
      double ax = spr_u2444__u2543_/* $VF was: spr⑄╃ */(
         Math.min(
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(),
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */()
         ),
         a,
         100000.0
      );
      double axx = spr_u2553__u2543_/* $VF was: spr╓╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(), 0.0, ax);
      double axxx = spr_u2444__u2543_/* $VF was: spr⑄╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(), d2, 200000.0);
      double axxxx = spr_u2444__u2543_/* $VF was: spr⑄╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(), d0, -200000.0);
      double axxxxx = spr_u2553__u2543_/* $VF was: spr╓╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */() / 2.0, axxxx, axxx);
      double d11 = spr_u2553__u2543_/* $VF was: spr╓╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */() / 2.0, axxx, axxxx);
      double axxxxxx = spr_u2553__u2543_/* $VF was: spr╓╃ */(axxxxx, axxx, 0.0);
      double d13 = spr_u2553__u2543_/* $VF was: spr╓╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(), 0.0, axxxxxx);
      double axxxxxxx = spr_u2444__u2543_/* $VF was: spr⑄╃ */(axxxxxx, 2.0, 1.0);
      double d15 = spr_u2553__u2543_/* $VF was: spr╓╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(), 0.0, axxxxxxx);
      double axxxxxxxx = spr_u2553__u2543_/* $VF was: spr╓╃ */(axxxxxxx, 0.0, axxxxx);
      double d17 = spr_u2553__u2543_/* $VF was: spr╓╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(), 0.0, axxxxxxxx);
      double axxxxxxxxx = spr_u2444__u2543_/* $VF was: spr⑄╃ */(
         d0,
         Math.min(
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(),
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */()
         ),
         400000.0
      );
      double axxxxxxxxxx = spr_u2553__u2543_/* $VF was: spr╓╃ */(
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 2.0,
         0.0,
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 32.0
      );
      double d20 = spr_u2553__u2543_/* $VF was: spr╓╃ */(
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 2.0,
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 32.0,
         0.0
      );
      double d21 = spr_u2553__u2543_/* $VF was: spr╓╃ */(axxxxx, axxxxxxxxx, 0.0);
      double d22 = spr_u2553__u2543_/* $VF was: spr╓╃ */(d17, 0.0, axxxxxxxxx);
      sprqms axxxxxxxxxxx = new sprqms(this.spr_u2514__u2544_/* $VF was: spr└╄ */());
      axxxxxxxxxxx.spr_u2543__u2547_/* $VF was: spr╃╇ */(
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(),
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(),
         sprpis.spr_u2020_,
         false,
         false
      );
      axxxxxxxxxxx.spr_u2242__u2512_/* $VF was: spr≂┒ */(0.0, axxxxxx);
      axxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(ax, 0.0);
      axxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(ax, axxxxx);
      axxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 2.0, axxxxx);
      axxxxxxxxxxx.spr_u2523__u2547_/* $VF was: spr┣╇ */(
         axxxxxxxxx, this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 32.0, 1.62E7, 1.08E7
      );
      axxxxxxxxxxx.spr_u2523__u2547_/* $VF was: spr┣╇ */(
         axxxxxxxxx, this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 32.0, 1.62E7, -1.08E7
      );
      axxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axx, d17);
      axxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axx, d15);
      axxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(), d13);
      axxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axx, this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */());
      axxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axx, d11);
      axxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 2.0, d11);
      axxxxxxxxxxx.spr_u2523__u2547_/* $VF was: spr┣╇ */(
         axxxxxxxxx, this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 32.0, 5400000.0, 5400000.0
      );
      axxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axxxxxxxxxx, axxxxxxxx);
      axxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(ax, axxxxxxxx);
      axxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(ax, axxxxxxx);
      axxxxxxxxxxx.spr_u252B__u00AE_/* $VF was: spr┫® */();
      axxxxxxxxxxx.spr_u2543__u2547_/* $VF was: spr╃╇ */(
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(),
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(),
         sprpis.spr_u2018_,
         false,
         false
      );
      axxxxxxxxxxx.spr_u2242__u2512_/* $VF was: spr≂┒ */(d20, d21);
      axxxxxxxxxxx.spr_u2523__u2547_/* $VF was: spr┣╇ */(
         axxxxxxxxx, this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 32.0, 0.0, 5400000.0
      );
      axxxxxxxxxxx.spr_u2523__u2547_/* $VF was: spr┣╇ */(
         axxxxxxxxx, this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 32.0, 1.62E7, -1.08E7
      );
      axxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(d20, d17);
      axxxxxxxxxxx.spr_u252B__u00AE_/* $VF was: spr┫® */();
      axxxxxxxxxxx.spr_u2543__u2547_/* $VF was: spr╃╇ */(
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(),
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(),
         sprpis.spr_u2026_,
         false,
         true
      );
      axxxxxxxxxxx.spr_u2242__u2512_/* $VF was: spr≂┒ */(0.0, axxxxxx);
      axxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(ax, 0.0);
      axxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(ax, axxxxx);
      axxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 2.0, axxxxx);
      axxxxxxxxxxx.spr_u2523__u2547_/* $VF was: spr┣╇ */(
         axxxxxxxxx, this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 32.0, 1.62E7, 1.08E7
      );
      axxxxxxxxxxx.spr_u2523__u2547_/* $VF was: spr┣╇ */(
         axxxxxxxxx, this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 32.0, 1.62E7, -1.08E7
      );
      axxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axx, d17);
      axxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axx, d15);
      axxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(), d13);
      axxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axx, this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */());
      axxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axx, d11);
      axxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 2.0, d11);
      axxxxxxxxxxx.spr_u2523__u2547_/* $VF was: spr┣╇ */(
         axxxxxxxxx, this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 32.0, 5400000.0, 5400000.0
      );
      axxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axxxxxxxxxx, axxxxxxxx);
      axxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(ax, axxxxxxxx);
      axxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(ax, axxxxxxx);
      axxxxxxxxxxx.spr_u252B__u00AE_/* $VF was: spr┫® */();
      axxxxxxxxxxx.spr_u2242__u2512_/* $VF was: spr≂┒ */(d20, d21);
      axxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(d20, d17);
      axxxxxxxxxxx.spr_u2242__u2512_/* $VF was: spr≂┒ */(axxxxxxxxxx, d22);
      axxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axxxxxxxxxx, axxxxxxxx);
      axxxxxxxxxxx.spr_u21AE__u2557_/* $VF was: spr↮╗ */(new sprjbs(ax, axxxxx, axx, d11));
      return axxxxxxxxxxx;
   }
}
