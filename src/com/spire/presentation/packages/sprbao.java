package com.spire.presentation.packages;

@sprtea
public final class sprbao {
   public static final int spr_u2019_ = 2;
   public static final int spr_u00B6_ = 7;
   public static final int spr_u201C_ = 6;
   public static final int spr_u2018_ = 5;
   public static final int spr_u2020_ = 4;
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 8;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 3;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 3 ^ 3 ^ 5;
      int k1 = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int l1 = 3 ^ 5;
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

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[8];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      aint[6] = 6;
      aint[7] = 7;
      return aint;
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprboo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u0017\"");
         case 1:
            return sprujha.spr_u2156__u201C_/* $VF was: spr⅖“ */("P8b");
         case 2:
            return sprboo.spr_u2156__u201C_/* $VF was: spr⅖“ */("(1\u001a\u0010");
         case 3:
            return sprujha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u007f%@");
         case 4:
            return sprboo.spr_u2156__u201C_/* $VF was: spr⅖“ */("(1\u001a\n");
         case 5:
            return sprujha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u007f%T");
         case 6:
            return sprboo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\u0007,,0");
         case 7:
            return sprujha.spr_u2156__u201C_/* $VF was: spr⅖“ */("P8b\u0013`");
         default:
            return sprboo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ";6\u00056\u0001/\u0000x><\b\u001c\u000b+\u001a1\u00009\u001a1\u00016(1\u001a\f\u0017(\u000bx\u00189\u0002-\u000bv"
            );
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprujha.spr_u2156__u201C_/* $VF was: spr⅖“ */("N(l").equals(s)) {
         return 0;
      } else if (sprboo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\u0007,").equals(s)) {
         return 1;
      } else if (sprujha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u007f%^").equals(s)) {
         return 2;
      } else if (sprboo.spr_u2156__u201C_/* $VF was: spr⅖“ */("(1\u001a\u000e").equals(s)) {
         return 3;
      } else if (sprujha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u007f%D").equals(s)) {
         return 4;
      } else if (sprboo.spr_u2156__u201C_/* $VF was: spr⅖“ */("(1\u001a\u001a").equals(s)) {
         return 5;
      } else if (sprujha.spr_u2156__u201C_/* $VF was: spr⅖“ */("P8b\u0013~").equals(s)) {
         return 6;
      } else if (sprboo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\u0007,,.").equals(s)) {
         return 7;
      } else {
         throw new IllegalArgumentException(sprujha.spr_u2156__u201C_/* $VF was: spr⅖“ */("C?}?y&xqF5p\u0015s\"b8x0b8y?P8b\u0005o!sqx0{48"));
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprboo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u0017\"");
         case 1:
            return sprujha.spr_u2156__u201C_/* $VF was: spr⅖“ */("P8b");
         case 2:
            return sprboo.spr_u2156__u201C_/* $VF was: spr⅖“ */("(1\u001a\u0010");
         case 3:
            return sprujha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u007f%@");
         case 4:
            return sprboo.spr_u2156__u201C_/* $VF was: spr⅖“ */("(1\u001a\n");
         case 5:
            return sprujha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u007f%T");
         case 6:
            return sprboo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\u0007,,0");
         case 7:
            return sprujha.spr_u2156__u201C_/* $VF was: spr⅖“ */("P8b\u0013`");
         default:
            return sprboo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ";6\u00056\u0001/\u0000x><\b\u001c\u000b+\u001a1\u00009\u001a1\u00016(1\u001a\f\u0017(\u000bx\u00189\u0002-\u000bv"
            );
      }
   }
}
