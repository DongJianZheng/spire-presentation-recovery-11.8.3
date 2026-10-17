package com.spire.presentation.packages;

public final class sprspy {
   public static final int spr_u00B6_ = 0;
   public static final int spr_u201C_ = 2;
   public static final int spr_u2018_ = 3;
   public static final int spr_u2020_ = 1;
   public static final int spr_u2026_ = 6;
   public static final int spr_u203C_ = 4;
   public static final int spr_u201D_ = 7;
   public static final int spr_u2031_ = 5;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[7];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      aint[6] = 6;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("#H\u0001D\u001bN").equals(s)) {
         return 0;
      } else if (sprfcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u0015\u0016\u0016\u0001?0\u000f").equals(s)) {
         return 1;
      } else if (sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u0000W\n~;N").equals(s)) {
         return 2;
      } else if ("Close".equals(s)) {
         return 3;
      } else if ("End".equals(s)) {
         return 4;
      } else if (sprfcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u0013\u0007\u0001\u0014\u0005").equals(s)) {
         return 5;
      } else if (sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\u0003H\nO\u001b~*R\f@\u001fD").equals(s)) {
         return 6;
      } else {
         throw new IllegalArgumentException(
            sprfcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u000e\u000f\u000e\u000b\u0017\n@!\u00134\u0001\u0010\b0\u0019\u0014\u0005D\u000e\u0005\r\u0001N")
         );
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("#H\u0001D\u001bN");
         case 1:
            return sprfcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u0015\u0016\u0016\u0001?0\u000f");
         case 2:
            return sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u0000W\n~;N");
         case 3:
            return "Close";
         case 4:
            return "End";
         case 5:
            return sprfcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u0013\u0007\u0001\u0014\u0005");
         case 6:
            return sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\u0003H\nO\u001b~*R\f@\u001fD");
         default:
            return sprfcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\n\u000b\n\u000f\u0013\u000eD%\u00170\u0005\u0014\f4\u001d\u0010\u0001@\u0012\u0001\b\u0015\u0001N");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("#H\u0001D\u001bN");
         case 1:
            return sprfcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\u0011\u0012\u0012\u00050\u000f");
         case 2:
            return sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"N\u0019D;N");
         case 3:
            return "Close";
         case 4:
            return "End";
         case 5:
            return sprfcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u0013\u0007\u0001\u0014\u0005");
         case 6:
            return sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */(",M\u0006D\u0001U*R\f@\u001fD");
         default:
            return sprfcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\n\u000b\n\u000f\u0013\u000eD%\u00170\u0005\u0014\f4\u001d\u0010\u0001@\u0012\u0001\b\u0015\u0001N");
      }
   }
}
