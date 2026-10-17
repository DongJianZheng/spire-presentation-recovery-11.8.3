package com.spire.presentation.packages;

@sprtea
public final class sprkkaa {
   public static final int spr_u201C_ = 3;
   public static final int spr_u2018_ = 1;
   public static final int spr_u2020_ = 2;
   public static final int spr_u2026_ = 6;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 4;
   public static final int spr_u2031_ = 5;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 3;
      int l1 = 4 << 4;
      int i2 = 5 << 3 ^ 4;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return "Top";
         case 1:
            return "Bottom";
         case 2:
            return "Left";
         case 3:
            return "Right";
         case 4:
            return sprvan.spr_u2156__u201C_/* $VF was: spr⅖“ */("C[uId[o");
         case 5:
            return sprhtc.spr_u2156__u201C_/* $VF was: spr⅖“ */("W!g");
         default:
            return sprvan.spr_u2156__u201C_/* $VF was: spr⅖“ */("TPjPnIo\u001eCQsZdLRWe[!H`Rt[/");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("Top".equals(s)) {
         return 0;
      } else if ("Bottom".equals(s)) {
         return 1;
      } else if ("Left".equals(s)) {
         return 2;
      } else if ("Right".equals(s)) {
         return 3;
      } else if (sprhtc.spr_u2156__u201C_/* $VF was: spr⅖“ */("W%a7p%{").equals(s)) {
         return 4;
      } else if (sprvan.spr_u2156__u201C_/* $VF was: spr⅖“ */("C_s").equals(s)) {
         return 5;
      } else {
         throw new IllegalArgumentException(sprhtc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015{+{/b.5\u0002z2q%g\u0013|$p`{!x%;"));
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[6];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return "Top";
         case 1:
            return "Bottom";
         case 2:
            return "Left";
         case 3:
            return "Right";
         case 4:
            return sprvan.spr_u2156__u201C_/* $VF was: spr⅖“ */("C[uId[o");
         case 5:
            return sprhtc.spr_u2156__u201C_/* $VF was: spr⅖“ */("W!g");
         default:
            return sprvan.spr_u2156__u201C_/* $VF was: spr⅖“ */("TPjPnIo\u001eCQsZdLRWe[!H`Rt[/");
      }
   }
}
