package com.spire.presentation.packages;

@sprtea
public final class sprbgaa {
   public static final int spr_u2026_ = 3;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 2;

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */(".5\u0013;\u0011919\u000b9\u0011").equals(s)) {
         return 0;
      } else if (sprfiz.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u001b\t\u001a\f\"\u0000\u0018\u0000\u0002").equals(s)) {
         return 1;
      } else if (sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014\u0004>\u000f5\u0019\u0011\b0\t519\u000b9\u0011").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(
            sprfiz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "0\u0000\u000e\u0000\n\u0019\u000bN)\u0007\u0016\u001a)\u000b\u0013\u000b\t\u001d1\u0017\u0015\u000bE\u0000\u0004\u0003\u0000@"
            )
         );
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 2 << 2 ^ 1;
      int l1 = 5 << 3 ^ 4;
      int i2 = 2 << 3 ^ 4;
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

            return sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */(".5\u0013;\u0011919\u000b9\u0011");
         case 1:
            return sprfiz.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u001b\t\u001a\f\"\u0000\u0018\u0000\u0002");
         case 2:
            return sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014\u0004>\u000f5\u0019\u0011\b0\t519\u000b9\u0011");
         default:
            return sprfiz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ";\u000b\u0005\u000b\u0001\u0012\u0000E\"\f\u001d\u0011\"\u0000\u0018\u0000\u0002\u0016:\u001c\u001e\u0000N\u0013\u000f\t\u001b\u0000@"
            );
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */(".5\u0013;\u0011919\u000b9\u0011");
         case 1:
            return sprfiz.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u001b\t\u001a\f\"\u0000\u0018\u0000\u0002");
         case 2:
            return sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014\u0004>\u000f5\u0019\u0011\b0\t519\u000b9\u0011");
         default:
            return sprfiz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ";\u000b\u0005\u000b\u0001\u0012\u0000E\"\f\u001d\u0011\"\u0000\u0018\u0000\u0002\u0016:\u001c\u001e\u0000N\u0013\u000f\t\u001b\u0000@"
            );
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
