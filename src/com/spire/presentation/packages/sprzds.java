package com.spire.presentation.packages;

public class sprzds extends sprros {
   private static final String spr_u203C_ = "adj2";
   private static final String spr_u201D_ = "adj3";
   private static final String spr_u2031_ = "adj1";

   public sprzds(sprgms sprgms) {
      super(sprgms);
   }

   @Override
   public sprnhs spr_u25A5__u2530_/* $VF was: spr▥┰ */() {
      return sprnhs.spr_u232C_;
   }

   @Override
   public void spr_u2508__u2544_/* $VF was: spr┈╄ */(sprkfa sprkfa) {
      sprkfa.spr_u2582__u00A9_/* $VF was: spr▂© */("adj1", 25000.0);
      sprkfa.spr_u2582__u00A9_/* $VF was: spr▂© */("adj2", 50000.0);
      sprkfa.spr_u2582__u00A9_/* $VF was: spr▂© */("adj3", 12500.0);
   }

   @Override
   public sprqms spr_u2527__u2557_/* $VF was: spr┧╗ */() {
      double d0 = spr_u2102__u2543_/* $VF was: sprℂ╃ */(0.0, Double.valueOf(this.spr_u2555__u253C_/* $VF was: spr╕┼ */().spr_u251A_/* $VF was: spr┚ */("adj1")), 100000.0);
      double d1 = spr_u2102__u2543_/* $VF was: sprℂ╃ */(25000.0, Double.valueOf(this.spr_u2555__u253C_/* $VF was: spr╕┼ */().spr_u251A_/* $VF was: spr┚ */("adj2")), 75000.0);
      double d2 = spr_u2444__u2543_/* $VF was: spr⑄╃ */(spr_u2553__u2543_/* $VF was: spr╓╃ */(100000.0, 0.0, d0), 1.0, 2.0);
      double d3 = spr_u2553__u2543_/* $VF was: spr╓╃ */(d0, 0.0, d2);
      double d4 = spr_u2102__u2543_/* $VF was: sprℂ╃ */(Math.max(0.0, d3), Double.valueOf(this.spr_u2555__u253C_/* $VF was: spr╕┼ */().spr_u251A_/* $VF was: spr┚ */("adj3")), d0);
      double a = spr_u2444__u2543_/* $VF was: spr⑄╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(), d1, 200000.0);
      double ax;
      double axx = spr_u2553__u2543_/* $VF was: spr╓╃ */(
         ax = spr_u2553__u2543_/* $VF was: spr╓╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 2.0, 0.0, a),
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 8.0,
         0.0
      );
      double axxx = spr_u2553__u2543_/* $VF was: spr╓╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(), 0.0, axx);
      double axxxx = spr_u2553__u2543_/* $VF was: spr╓╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(), 0.0, ax);
      double axxxxx = spr_u2553__u2543_/* $VF was: spr╓╃ */(
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(),
         0.0,
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 8.0
      );
      double d11 = spr_u2444__u2543_/* $VF was: spr⑄╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(), d4, 100000.0);
      double d12 = spr_u2444__u2543_/* $VF was: spr⑄╃ */(4.0, d11, this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */());
      double d13 = spr_u2444__u2543_/* $VF was: spr⑄╃ */(axx, axx, this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */());
      double d14 = spr_u2553__u2543_/* $VF was: spr╓╃ */(axx, 0.0, d13);
      double d15 = spr_u2444__u2543_/* $VF was: spr⑄╃ */(d12, d14, 1.0);
      double d16 = spr_u2444__u2543_/* $VF was: spr⑄╃ */(axx, 1.0, 2.0);
      double axxxxxx = spr_u2444__u2543_/* $VF was: spr⑄╃ */(d12, d16, 1.0);
      double axxxxxxx = spr_u2553__u2543_/* $VF was: spr╓╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(), 0.0, d16);
      double d19 = spr_u2553__u2543_/* $VF was: spr╓╃ */(
         d13 = spr_u2444__u2543_/* $VF was: spr⑄╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(), d0, 100000.0), 0.0, d11
      );
      double d20 = spr_u2444__u2543_/* $VF was: spr⑄╃ */(ax, ax, this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */());
      double d21 = spr_u2553__u2543_/* $VF was: spr╓╃ */(ax, 0.0, d20);
      double axxxxxxxx;
      double d23 = spr_u2553__u2543_/* $VF was: spr╓╃ */(axxxxxxxx = spr_u2444__u2543_/* $VF was: spr⑄╃ */(d12, d21, 1.0), d19, 0.0);
      double axxxxxxxxx = spr_u2553__u2543_/* $VF was: spr╓╃ */(spr_u2553__u2543_/* $VF was: spr╓╃ */(spr_u2553__u2543_/* $VF was: spr╓╃ */(d11, d19, d23), d11, 0.0), d19, 0.0);
      double d25 = spr_u2553__u2543_/* $VF was: spr╓╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(), 0.0, d13);
      double d26 = spr_u251C__u2544_/* $VF was: spr├╄ */(spr_u2444__u2543_/* $VF was: spr⑄╃ */(d11, 14.0, 16.0), d25, 2.0);
      double d27 = spr_u2553__u2543_/* $VF was: spr╓╃ */(axxxxxxxx, d25, 0.0);
      double d28 = spr_u2553__u2543_/* $VF was: spr╓╃ */(d23, d25, 0.0);
      double d29 = spr_u2444__u2543_/* $VF was: spr⑄╃ */(ax, 1.0, 2.0);
      double axxxxxxxxxx = spr_u2553__u2543_/* $VF was: spr╓╃ */(spr_u2444__u2543_/* $VF was: spr⑄╃ */(d12, d29, 1.0), d25, 0.0);
      double d31 = spr_u2553__u2543_/* $VF was: spr╓╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(), 0.0, d29);
      double d32 = spr_u2553__u2543_/* $VF was: spr╓╃ */(axxxxxxxxx, d25, 0.0);
      double d33 = spr_u2553__u2543_/* $VF was: spr╓╃ */(d15, d19, 0.0);
      double axxxxxxxxxxx = spr_u2553__u2543_/* $VF was: spr╓╃ */(d13, d13, d33);
      double d35 = spr_u2553__u2543_/* $VF was: spr╓╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(), 0.0, d11);
      sprqms axxxxxxxxxxxx;
      sprqms sprqmsx = axxxxxxxxxxxx = new sprqms(this.spr_u2514__u2544_/* $VF was: spr└╄ */());
      axxxxxxxxxxxx.spr_u2543__u2547_/* $VF was: spr╃╇ */(
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(),
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(),
         sprpis.spr_u2020_,
         false,
         false
      );
      axxxxxxxxxxxx.spr_u2242__u2512_/* $VF was: spr≂┒ */(0.0, 0.0);
      axxxxxxxxxxxx.spr_u2534__u2557_/* $VF was: spr┴╗ */(new sprfcs(d16, axxxxxx), new sprfcs(axx, d15));
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(ax, d23);
      axxxxxxxxxxxx.spr_u2534__u2557_/* $VF was: spr┴╗ */(
         new sprfcs(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 2.0, axxxxxxxxx), new sprfcs(axxxx, d23)
      );
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axxx, d15);
      axxxxxxxxxxxx.spr_u2534__u2557_/* $VF was: spr┴╗ */(
         new sprfcs(axxxxxxx, axxxxxx), new sprfcs(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(), 0.0)
      );
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axxxxx, d26);
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(), d25);
      axxxxxxxxxxxx.spr_u2534__u2557_/* $VF was: spr┴╗ */(new sprfcs(d31, axxxxxxxxxx), new sprfcs(axxxx, d27));
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axxxx, d28);
      axxxxxxxxxxxx.spr_u2534__u2557_/* $VF was: spr┴╗ */(
         new sprfcs(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 2.0, d32), new sprfcs(ax, d28)
      );
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(ax, d27);
      axxxxxxxxxxxx.spr_u2534__u2557_/* $VF was: spr┴╗ */(new sprfcs(d29, axxxxxxxxxx), new sprfcs(0.0, d25));
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 8.0, d26);
      axxxxxxxxxxxx.spr_u252B__u00AE_/* $VF was: spr┫® */();
      axxxxxxxxxxxx.spr_u2543__u2547_/* $VF was: spr╃╇ */(
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(),
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(),
         sprpis.spr_u2018_,
         false,
         false
      );
      axxxxxxxxxxxx.spr_u2242__u2512_/* $VF was: spr≂┒ */(axx, d33);
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axx, d15);
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(ax, d23);
      axxxxxxxxxxxx.spr_u2534__u2557_/* $VF was: spr┴╗ */(
         new sprfcs(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 2.0, axxxxxxxxx), new sprfcs(axxxx, d23)
      );
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axxx, d15);
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axxx, d33);
      axxxxxxxxxxxx.spr_u2534__u2557_/* $VF was: spr┴╗ */(
         new sprfcs(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 2.0, axxxxxxxxxxx), new sprfcs(axx, d33)
      );
      axxxxxxxxxxxx.spr_u252B__u00AE_/* $VF was: spr┫® */();
      axxxxxxxxxxxx.spr_u2543__u2547_/* $VF was: spr╃╇ */(
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(),
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(),
         sprpis.spr_u2026_,
         false,
         true
      );
      axxxxxxxxxxxx.spr_u2242__u2512_/* $VF was: spr≂┒ */(0.0, 0.0);
      axxxxxxxxxxxx.spr_u2534__u2557_/* $VF was: spr┴╗ */(new sprfcs(d16, axxxxxx), new sprfcs(axx, d15));
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(ax, d23);
      axxxxxxxxxxxx.spr_u2534__u2557_/* $VF was: spr┴╗ */(
         new sprfcs(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 2.0, axxxxxxxxx), new sprfcs(axxxx, d23)
      );
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axxx, d15);
      axxxxxxxxxxxx.spr_u2534__u2557_/* $VF was: spr┴╗ */(
         new sprfcs(axxxxxxx, axxxxxx), new sprfcs(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(), 0.0)
      );
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axxxxx, d26);
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(), d25);
      axxxxxxxxxxxx.spr_u2534__u2557_/* $VF was: spr┴╗ */(new sprfcs(d31, axxxxxxxxxx), new sprfcs(axxxx, d27));
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axxxx, d28);
      axxxxxxxxxxxx.spr_u2534__u2557_/* $VF was: spr┴╗ */(
         new sprfcs(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 2.0, d32), new sprfcs(ax, d28)
      );
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(ax, d27);
      axxxxxxxxxxxx.spr_u2534__u2557_/* $VF was: spr┴╗ */(new sprfcs(d29, axxxxxxxxxx), new sprfcs(0.0, d25));
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 8.0, d26);
      axxxxxxxxxxxx.spr_u252B__u00AE_/* $VF was: spr┫® */();
      axxxxxxxxxxxx.spr_u2242__u2512_/* $VF was: spr≂┒ */(ax, d27);
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(ax, d23);
      axxxxxxxxxxxx.spr_u2242__u2512_/* $VF was: spr≂┒ */(axxxx, d23);
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axxxx, d27);
      axxxxxxxxxxxx.spr_u2242__u2512_/* $VF was: spr≂┒ */(axx, d15);
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axx, d33);
      axxxxxxxxxxxx.spr_u2242__u2512_/* $VF was: spr≂┒ */(axxx, d33);
      axxxxxxxxxxxx.spr_u2509__u250F_/* $VF was: spr┉┏ */(axxx, d15);
      sprqmsx.spr_u21AE__u2557_/* $VF was: spr↮╗ */(new sprjbs(ax, d13, axxxx, d28));
      return sprqmsx;
   }
}
