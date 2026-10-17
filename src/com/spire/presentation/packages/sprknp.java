package com.spire.presentation.packages;

@sprtea
public final class sprknp {
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 2;

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprirp.spr_u2156__u201C_/* $VF was: spr⅖“ */(" &\u0007.\u0001\u0007\u00119").equals(s)) {
         return 0;
      } else if (sprzfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("-[\nS\fd\u001cZ").equals(s)) {
         return 1;
      } else {
         throw new IllegalArgumentException(sprirp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\u000b \u000b$\u0012%E\t\f/\f\u0007\u0000=\u0000'E%\u0004&\u0000e"));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 4;
      int l1 = (3 ^ 5) << 4 ^ 5;
      int i2 = 4 << 3 ^ 4;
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

            return sprzfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("-[\nS\fz\u001cD");
         case 1:
            return sprirp.spr_u2156__u201C_/* $VF was: spr⅖“ */(" &\u0007.\u0001\u0019\u0011'");
         default:
            return sprzfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("=X\u0003X\u0007A\u0006\u0016*_\f_$S\u001eS\u0004\u0016\u001eW\u0004C\r\u0018");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[2];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprirp.spr_u2156__u201C_/* $VF was: spr⅖“ */(" &\u0007.\u0001\u0007\u00119");
         case 1:
            return sprzfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("-[\nS\fd\u001cZ");
         default:
            return sprirp.spr_u2156__u201C_/* $VF was: spr⅖“ */("0%\u000e%\n<\u000bk'\"\u0001\").\u0013.\tk\u0013*\t>\u0000e");
      }
   }
}
