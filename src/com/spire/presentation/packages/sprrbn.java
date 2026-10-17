package com.spire.presentation.packages;

@sprtea
public final class sprrbn {
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 3;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 2;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return "Default";
         case 1:
            return sprpzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019^3C:E:S");
         case 2:
            return sprjpfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\t\u001f\u001a\u0014\u001d\u00173\u0017\u0010\u0000");
         default:
            return sprpzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nY4Y0@1\u0017\u001cX2G-R,D6X1d+E>C:P&\u0017)V3B:\u0019");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return "Default";
         case 1:
            return sprjpfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\u0010\u0010\r\u0019\u000b\u0019\u001d");
         case 2:
            return sprpzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f*Q9Z>Y\u0010Y3N");
         default:
            return sprjpfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ")\u0017\u0017\u0017\u0013\u000e\u0012Y?\u0016\u0011\t\u000e\u001c\u000f\n\u0015\u0016\u0012*\b\u000b\u001d\r\u0019\u001e\u0005Y\n\u0018\u0010\f\u0019W"
            );
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("Default".equals(s)) {
         return 0;
      } else if (sprpzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019^3C:E:S").equals(s)) {
         return 1;
      } else if (sprjpfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\t\u001f\u001a\u0014\u001d\u00173\u0017\u0010\u0000").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(sprpzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("b1\\1X(Y\u007ft0Z/E:D,^0Y\fC-V+R8N\u007fY>Z:\u0019"));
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
