package com.spire.presentation.packages;

public final class sprelaa {
   public static final int spr_u2020_ = 0;
   public static final int spr_u2026_ = 3;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 4;
   public static final int spr_u2031_ = 2;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return "Top";
         case 1:
            return sprqvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("C|jqbp");
         case 2:
            return sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("*?\u0013>\t,\t/\u0004");
         case 3:
            return "Bottom";
         default:
            return sprqvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("[{e{ab`5^tipOygr`xk{z5xtb`k;");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return "Top";
         case 1:
            return sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\t.\u0004&\u0005");
         case 2:
            return sprqvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("_{fz|h|kq");
         case 3:
            return "Bottom";
         default:
            return sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\u000e!\u000e%\u0017$@\u001a\u0001-\u0005\u000b\f#\u0007$\r/\u000e>@<\u0001&\u0015/N");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("Top".equals(s)) {
         return 0;
      } else if (sprqvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("C|jqbp").equals(s)) {
         return 1;
      } else if (sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("*?\u0013>\t,\t/\u0004").equals(s)) {
         return 2;
      } else if ("Bottom".equals(s)) {
         return 3;
      } else {
         throw new IllegalArgumentException(sprqvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("@`~`zy{.EorkTb|i{cp`a.{oxk;"));
      }
   }
}
