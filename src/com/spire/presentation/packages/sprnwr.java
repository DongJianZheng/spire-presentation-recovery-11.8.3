package com.spire.presentation.packages;

public class sprnwr extends sprttr {
   private static final String spr_u2031_ = "adj";

   @Override
   public sprgns spr_u2536__u2543_/* $VF was: spr┶╃ */() {
      double d0 = this.spr_u2555__u253C_/* $VF was: spr╕┼ */().spr_u251A_/* $VF was: spr┚ */("adj")
         - (this.spr_u2555__u253C_/* $VF was: spr╕┼ */().spr_u251A_/* $VF was: spr┚ */("adj") - 1.08E7) * 0.25;
      double d1 = spr_u2102__u2543_/* $VF was: sprℂ╃ */(0.0, d0, 2.1599999E7);
      double d2 = spr_u2553__u2543_/* $VF was: spr╓╃ */(1.08E7, 0.0, d1);
      double d3 = spr_u2553__u2543_/* $VF was: spr╓╃ */(3.24E7, 0.0, d1);
      double d4 = spr_u201C__u2544_/* $VF was: spr“╄ */(d2, d2, d3);
      double d5 = spr_u2553__u2543_/* $VF was: spr╓╃ */(5400000.0, 0.0, d1);
      double d6 = spr_u2553__u2543_/* $VF was: spr╓╃ */(1.62E7, 0.0, d1);
      double d7 = spr_u2553__u2543_/* $VF was: spr╓╃ */(d4, 0.0, d1);
      double d8 = spr_u2553__u2543_/* $VF was: spr╓╃ */(2.16E7, d7, 0.0);
      double d9 = spr_u201C__u2544_/* $VF was: spr“╄ */(d6, d7, d8);
      double d10 = spr_u201C__u2544_/* $VF was: spr“╄ */(d2, d8, d9);
      double a = spr_u201C__u2544_/* $VF was: spr“╄ */(d5, d7, d10);
      double ax = spr_u322D__u20DF__u2543_/* $VF was: spr㈭⃟╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 2.0, d0);
      double axx = spr_u2510__u2544_/* $VF was: spr┐╄ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */() / 2.0, d0);
      double axxx = spr_u257D__u2543_/* $VF was: spr╽╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 2.0, axx, ax);
      double axxxx = spr_u322C__u20DD__u2543_/* $VF was: spr㈬⃝╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */() / 2.0, axx, ax);
      double axxxxx = spr_u2553__u2543_/* $VF was: spr╓╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 2.0, axxx, 0.0);
      double d17 = spr_u2553__u2543_/* $VF was: spr╓╃ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */() / 2.0, axxxx, 0.0);
      sprgns axxxxxx = new sprgns(
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */(),
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */(),
         sprpis.spr_u2020_,
         false,
         true
      );
      axxxxxx.spr_u2535__u2476_/* $VF was: spr┵⑶ */();
      axxxxxx.spr_u2242__u2512_/* $VF was: spr≂┒ */(axxxxx, d17);
      axxxxxx.spr_u2523__u2547_/* $VF was: spr┣╇ */(
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */() / 2.0,
         this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 2.0,
         d1,
         a
      );
      return axxxxxx;
   }

   @Override
   public sprgyr spr_u201D__u253C_/* $VF was: spr”┼ */() {
      return sprgyr.spr_u232C_;
   }

   @Override
   public sprwyr spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      sprnwr sprnwr = new sprnwr();
      sprnwr.spr_u2555__u253C_/* $VF was: spr╕┼ */().spr_u258E__u00AE_/* $VF was: spr▎® */("adj", Double.valueOf(this.spr_u2555__u253C_/* $VF was: spr╕┼ */().spr_u251A_/* $VF was: spr┚ */("adj")));
      return sprnwr;
   }

   @Override
   public void spr_u2508__u2544_/* $VF was: spr┈╄ */(sprkfa sprkfa) {
      sprkfa.spr_u2582__u00A9_/* $VF was: spr▂© */("adj", 1.08E7);
   }
}
