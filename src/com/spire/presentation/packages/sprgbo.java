package com.spire.presentation.packages;

@sprtea
public final class sprgbo {
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 3;
   public static final int spr_u2031_ = 0;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return spramb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eY>S");
         case 1:
            return sprdab.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012f |%s3v");
         case 2:
            return spramb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dS$W4W$W");
         default:
            return sprdab.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014|*|.e/2\u0011v'Q4a5},B3}1w3f(w2W9b.`5Q.`$27s-g$<");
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

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return spramb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eY>S");
         case 1:
            return sprdab.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012f |%s3v");
         case 2:
            return spramb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dS$W4W$W");
         default:
            return sprdab.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014|*|.e/2\u0011v'Q4a5},B3}1w3f(w2W9b.`5Q.`$27s-g$<");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (spramb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eY>S").equals(s)) {
         return 0;
      } else if (sprdab.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012f |%s3v").equals(s)) {
         return 1;
      } else if (spramb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dS$W4W$W").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(sprdab.spr_u2156__u201C_/* $VF was: spr⅖“ */("G/y/}6|aB%t\u0002g2f.\u007f\u0011`.b$`5{$a\u0004j1}3f\u0002}3wa| \u007f$<"));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 3 << 2 ^ 1;
      int k1 = (2 ^ 5) << 3 ^ 1;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      int i1 = k;
      byte b0 = 4;

      while (i1 >= 0) {
         j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }
}
