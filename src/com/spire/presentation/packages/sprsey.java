package com.spire.presentation.packages;

@sprtea
public final class sprsey {
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 2;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprnra.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"T\bE1e\u0001n<X\tY\u001a");
         case 1:
            return sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("p4E5V\u0002v2}\u0011G;V");
         default:
            return sprnra.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0000Z\u0000^\u0019_Ne\u000bI\u001au\u0007C\u000bR\u001aX\u0001_+_\u001b\\NG\u000f]\u001bT@");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[2];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("n8D)}\tM\u0002p4E5V").equals(s)) {
         return 0;
      } else if (sprnra.spr_u2156__u201C_/* $VF was: spr⅖“ */("<X\tY\u001an:^1}\u000bW\u001a").equals(s)) {
         return 1;
      } else {
         throw new IllegalArgumentException(sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("w3I3M*L}v8Z)f4P8A)K2L\u0018L(O}L<O8\f"));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 4 << 1;
      int l1 = 4 << 4 ^ 2 << 2 ^ 3;
      int i2 = 5 << 3 ^ 3 ^ 5;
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

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprnra.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"T\bE:^<X\tY\u001a");
         case 1:
            return sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("p4E5V\tM\u0011G;V");
         default:
            return sprnra.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0000Z\u0000^\u0019_Ne\u000bI\u001au\u0007C\u000bR\u001aX\u0001_+_\u001b\\NG\u000f]\u001bT@");
      }
   }
}
