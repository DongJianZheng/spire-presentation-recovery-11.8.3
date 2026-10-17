package com.spire.presentation.packages;

public class sprvfs extends sprros {
   private static final String spr_u201D_ = "adj1";
   private static final String spr_u2031_ = "adj2";

   @Override
   public void spr_u2508__u2544_/* $VF was: spr┈╄ */(sprkfa sprkfa) {
      sprkfa.spr_u2582__u00A9_/* $VF was: spr▂© */("adj1", 25000.0);
      sprkfa.spr_u2582__u00A9_/* $VF was: spr▂© */("adj2", 16667.0);
   }

   @Override
   public sprnhs spr_u25A5__u2530_/* $VF was: spr▥┰ */() {
      return sprnhs.spr_u2023__uFEFF__u2014_;
   }

   public sprvfs(sprgms sprgms) {
      super(sprgms);
   }

   @Override
   public sprqms spr_u2527__u2557_/* $VF was: spr┧╗ */() {
      double d0 = spr_u2102__u2543_/* $VF was: sprℂ╃ */(1.0, Double.valueOf(this.spr_u2555__u253C_/* $VF was: spr╕┼ */().spr_u251A_/* $VF was: spr┚ */("adj1")), 75000.0);
      double d1 = spr_u2444__u2543_/* $VF was: spr⑄╃ */(
         70000.0,
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(),
         Math.min(
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(),
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */()
         )
      );
      double d2 = spr_u2102__u2543_/* $VF was: sprℂ╃ */(0.0, Double.valueOf(this.spr_u2555__u253C_/* $VF was: spr╕┼ */().spr_u251A_/* $VF was: spr┚ */("adj2")), d1);
      double a = spr_u2444__u2543_/* $VF was: spr⑄╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(), d0, 100000.0);
      double ax = spr_u2444__u2543_/* $VF was: spr⑄╃ */(
         Math.min(
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(),
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */()
         ),
         d2,
         100000.0
      );
      double axx = spr_u2553__u2543_/* $VF was: spr╓╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(), 0.0, ax);
      double d6 = spr_u2553__u2543_/* $VF was: spr╓╃ */(
         0.0,
         Math.min(
               this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(),
               this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */()
            )
            / 8.0,
         0.0
      );
      double axxx = spr_u2444__u2543_/* $VF was: spr⑄╃ */(5400000.0, 1.0, 14.0);
      double d8 = spr_u2543__u2543_/* $VF was: spr╃╃ */(
         Math.min(
               this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(),
               this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */()
            )
            / 8.0,
         axxx
      );
      double d9 = spr_u2553__u2543_/* $VF was: spr╓╃ */(axx, 0.0, d8);
      double d10 = spr_u2543__u2543_/* $VF was: spr╃╃ */(a, axxx);
      double d11 = spr_u2553__u2543_/* $VF was: spr╓╃ */(d6, a, 0.0);
      double axxxx;
      double d13 = spr_u2553__u2543_/* $VF was: spr╓╃ */(axxxx = spr_u2553__u2543_/* $VF was: spr╓╃ */(axx, d10, 0.0), d8, 0.0);
      double axxxxx;
      double axxxxxx = spr_u2444__u2543_/* $VF was: spr⑄╃ */(
         spr_u2553__u2543_/* $VF was: spr╓╃ */(
            axxxxx = spr_u2553__u2543_/* $VF was: spr╓╃ */(
               d11,
               Math.min(
                     this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(),
                     this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */()
                  )
                  / 8.0,
               0.0
            ),
            0.0,
            0.0
         ),
         1.0,
         2.0
      );
      double d16 = spr_u2444__u2543_/* $VF was: spr⑄╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(), 1.0, 20.0);
      double axxxxxxx = spr_u2553__u2543_/* $VF was: spr╓╃ */(0.0, axxxxxx, d16);
      double axxxxxxxx = spr_u2444__u2543_/* $VF was: spr⑄╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */() / 6.0, 1.0, 1.0);
      double axxxxxxxxx = spr_u2553__u2543_/* $VF was: spr╓╃ */(
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */() / 6.0, axxxxxxxx, 0.0
      );
      double axxxxxxxxxx = this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 6.0;
      double d21 = spr_u2444__u2543_/* $VF was: spr⑄╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */() / 6.0, 1.0, 2.0);
      double axxxxxxxxxxx = spr_u2553__u2543_/* $VF was: spr╓╃ */(d11, d21, 0.0);
      double d23 = this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 4.0;
      sprqms axxxxxxxxxxxx;
      sprqms sprqmsx = axxxxxxxxxxxx = new sprqms(this.spr_u2514__u2544_/* $VF was: spr└╄ */());
      axxxxxxxxxxxx.spr_u2543__u2547_/* $VF was: spr╃╇ */(
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(),
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(),
         sprpis.spr_u2020_,
         false,
         true
      );
      axxxxxxxxxxxx.spr_u2242__u2512_/* $VF was: spr≂┒ */(0.0, this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */());
      axxxxxxxxxxxx.spr_u2534__u2557_/* $VF was: spr┴╗ */(new sprfcs(axxxxxxxxxx, axxxxxxxxx), new sprfcs(axx, d6));
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(d9, 0.0);
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(), axxxxxxx);
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(d13, axxxxx);
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axxxx, d11);
      sprqmsx.spr_u2534__u2557_/* $VF was: spr┴╗ */(
         new sprfcs(d23, axxxxxxxxxxx), new sprfcs(0.0, this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */())
      );
      sprqmsx.spr_u252B__u00AE_/* $VF was: spr┫® */();
      sprqmsx.spr_u21AE__u2557_/* $VF was: spr↮╗ */(
         new sprjbs(
            0.0,
            0.0,
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(),
            this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */()
         )
      );
      return sprqmsx;
   }
}
