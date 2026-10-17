package com.spire.presentation.packages;

public final class sprudy {
   public static final int spr_u2026_ = 0;
   public static final int spr_u203C_ = 3;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 2;

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprfzk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f\b+\u0000-\u0001,\u0001").equals(s)) {
         return 0;
      } else if (sprajp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nk(i").equals(s)) {
         return 1;
      } else if (sprfzk.spr_u2156__u201C_/* $VF was: spr⅖“ */("&&\u000b=\u0017&\t").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(sprajp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013l-l)u(\"\u0003z\tn#M$h\u0012{6g\u0003l3ofl'o#,"));
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprfzk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f\b+\u0000-\u0001,\u0001");
         case 1:
            return sprajp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nk(i");
         case 2:
            return sprfzk.spr_u2156__u201C_/* $VF was: spr⅖“ */("&&\u000b=\u0017&\t");
         default:
            return sprajp.spr_u2156__u201C_/* $VF was: spr⅖“ */("W(i(m1lfG>M*g\t`,V?r#G(w+\"0c*w#,");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprfzk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f\b+\u0000-\u0001,\u0001");
         case 1:
            return sprajp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nk(i");
         case 2:
            return sprfzk.spr_u2156__u201C_/* $VF was: spr⅖“ */("&&\u000b=\u0017&\t");
         default:
            return sprajp.spr_u2156__u201C_/* $VF was: spr⅖“ */("W(i(m1lfG>M*g\t`,V?r#G(w+\"0c*w#,");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 4 << 1;
      int l1 = (2 ^ 5) << 3 ^ 3 ^ 5;
      int i2 = (3 ^ 5) << 4 ^ 1;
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

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      return aint;
   }
}
