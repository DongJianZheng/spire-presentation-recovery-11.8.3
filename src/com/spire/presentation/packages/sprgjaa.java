package com.spire.presentation.packages;

public final class sprgjaa {
   public static final int spr_u2026_ = 3;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 0;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return "Tab";
         case 1:
            return "Space";
         case 2:
            return sprywj.spr_u2156__u201C_/* $VF was: spr⅖“ */("$s\u001et\u0003r\r");
         default:
            return sprzfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("=X\u0003X\u0007A\u0006\u0016.Y\u0004Z\u0007A+^\tD\tU\u001cS\u001ab\u0011F\r\u0016\u001eW\u0004C\r\u0018");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("Tab".equals(s)) {
         return 0;
      } else if ("Space".equals(s)) {
         return 1;
      } else if (sprywj.spr_u2156__u201C_/* $VF was: spr⅖“ */("$s\u001et\u0003r\r").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(
            sprzfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\u0006]\u0006Y\u001fXHp\u0007Z\u0004Y\u001fu\u0000W\u001aW\u000bB\rD<O\u0018SHX\t[\r\u0018")
         );
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return "Tab";
         case 1:
            return "Space";
         case 2:
            return sprywj.spr_u2156__u201C_/* $VF was: spr⅖“ */("$s\u001et\u0003r\r");
         default:
            return sprzfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("=X\u0003X\u0007A\u0006\u0016.Y\u0004Z\u0007A+^\tD\tU\u001cS\u001ab\u0011F\r\u0016\u001eW\u0004C\r\u0018");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      return aint;
   }
}
