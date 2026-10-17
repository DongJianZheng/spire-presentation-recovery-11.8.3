package com.spire.presentation.packages;

@sprtea
public final class sprcvo {
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 1;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 1;
      int l1 = (3 ^ 5) << 3 ^ 2 ^ 5;
      int i2 = (3 ^ 5) << 3 ^ 1;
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
         case 1:

            return sprygn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t\u001a3\u001c");
         case 2:
            return sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("OLu`lZj");
         default:
            return sprygn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"$\u001c$\u0018=\u0019j##\u0011,>$\u001c\u0019\u0012>4%\u0005/W<\u0016&\u0002/Y");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 1:

            return sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("`lZj");
         case 2:
            return sprygn.spr_u2156__u201C_/* $VF was: spr⅖“ */("9%\u0003\t\u001a3\u001c");
         default:
            return sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("TMjMnTo\u0003UJgEHMjpdWBLsF!U`OtF/");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return new int[]{1, 2};
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprygn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t\u001a3\u001c").equals(s)) {
         return 1;
      } else if (sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("OLu`lZj").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(
            sprygn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\u0019!\u0019%\u0000$W\u001e\u001e,\u0011\u0003\u0019!$/\u0003\t\u00188\u0012j\u0019+\u001a/Y")
         );
      }
   }
}
