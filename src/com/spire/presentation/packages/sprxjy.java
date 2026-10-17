package com.spire.presentation.packages;

public final class sprxjy {
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 2;

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("Vertical".equals(s)) {
         return 1;
      } else if ("Horizontal".equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(sprveda.spr_u2156__u201C_/* $VF was: spr⅖“ */("5I\u000bI\u000fP\u000e\u0007%T4B\u0018S&K\u000fP\u0013\u0007\u000eF\rBN"));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 1;
      int l1 = 1 << 3 ^ 4;
      int i2 = 4 << 3 ^ 1;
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

            return "Vertical";
         case 2:
            return "Horizontal";
         default:
            return sprprca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003Z=Z9C8\u0014\u0013G\u0002Q.@\u0010X9C%\u0014 U:A3\u001a");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 1:

            return "Vertical";
         case 2:
            return "Horizontal";
         default:
            return sprveda.spr_u2156__u201C_/* $VF was: spr⅖“ */("r\u000eL\u000eH\u0017I@b\u0013s\u0005_\u0014a\fH\u0017T@Q\u0001K\u0015BN");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return new int[]{1, 2};
   }
}
