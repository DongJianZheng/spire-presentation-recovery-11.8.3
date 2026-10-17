package com.spire.presentation.packages;

@sprtea
public final class sprlyn {
   public static final int spr_u2020_ = 1;
   public static final int spr_u2026_ = 4;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 3;
   public static final int spr_u2031_ = 2;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      return aint;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 2 << 2 ^ 3;
      int k1 = 5 << 3 ^ 1;
      int l1 = (3 ^ 5) << 4 ^ 4 << 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u001b$");
         case 1:
            return spruuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\n");
         case 2:
            return sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\"");
         case 3:
            return spruuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\f\u0015");
         default:
            return sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\u0001!\u0001%\u0018$O\u001a\u000b,.)\u001d%)%\u001d')#\n&\u000b\u001e\u0016:\nj\u0019+\u0003?\nd");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (spruuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u0011\u001c").equals(s)) {
         return 0;
      } else if (sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */(";2").equals(s)) {
         return 1;
      } else if (spruuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("&\u001a").equals(s)) {
         return 2;
      } else if (sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\u0006-").equals(s)) {
         return 3;
      } else {
         throw new IllegalArgumentException(
            spruuy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "0\u001c\u000e\u001c\n\u0005\u000bR5\u0016\u00033\u0006\u0000\n4\n\u0000\b4\f\u0017\t\u00161\u000b\u0015\u0017E\u001c\u0004\u001f\u0000\\"
            )
         );
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u001b$");
         case 1:
            return spruuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\n");
         case 2:
            return sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\"");
         case 3:
            return spruuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\f\u0015");
         default:
            return sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\u0001!\u0001%\u0018$O\u001a\u000b,.)\u001d%)%\u001d')#\n&\u000b\u001e\u0016:\nj\u0019+\u0003?\nd");
      }
   }
}
