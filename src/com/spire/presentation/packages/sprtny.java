package com.spire.presentation.packages;

@sprtea
public final class sprtny {
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 2;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int i1 = 2 << 3 ^ 3 ^ 5;
      int k1 = s.length();
      char[] achar1 = new char[k1];
      boolean flag = true;
      int j;
      int j1 = j = k1 - 1;
      char[] achar = achar1;
      byte b0 = 5;
      l = j1;
      int i = i1;

      while (l >= 0) {
         i1 = j;
         int k = s.charAt(j);
         j--;
         achar[i1] = (char)(k ^ i);
         if (j < 0) {
            break;
         }

         k = j--;
         achar[k] = (char)(s.charAt(k) ^ b0);
         l = j;
      }

      return new String(achar);
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return new int[]{1, 2};
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 1:

            return sprzjh.spr_u2156__u201C_/* $VF was: spr⅖“ */("t2F*B\u000e^*B");
         case 2:
            return sprilaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u0014\u0007\u0015\u0016/\u000b\u000b\u0017");
         default:
            return sprzjh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fI1I5P4\u0007\u001fK?J?I.s#W?b4R7\u0007,F6R?\t");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprilaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u001a\u001a\u0002\u001e-/\u000b\u000b\u0017").equals(s)) {
         return 1;
      } else if (sprzjh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tH/I>x\u000e^*B").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(
            sprilaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "'\u0015\u0019\u0015\u001d\f\u001c[7\u0017\u0017\u0016\u0017\u0015\u0006/\u000b\u000b\u0017>\u001c\u000e\u001f[\u001c\u001a\u001f\u001e\\"
            )
         );
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 1:

            return sprzjh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tO;W?x\u000e^*B");
         case 2:
            return sprilaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u001d\u000e\u001c\u001f-/\u000b\u000b\u0017");
         default:
            return sprzjh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fI1I5P4\u0007\u001fK?J?I.s#W?b4R7\u0007,F6R?\t");
      }
   }
}
