package com.spire.presentation.packages;

@sprtea
public final class spryio {
   public static final int spr_u2026_ = 0;
   public static final int spr_u203C_ = 3;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 1;

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e7! ").equals(s)) {
         return 0;
      } else if (sprnjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("vH[YP_").equals(s)) {
         return 1;
      } else if (sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014! ").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(sprnjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("`C^CZZ[\rp@S}YXF~A_\\CRlYDRCXH[Y\u0015CT@P\u0003"));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 2 << 2 ^ 3;
      int k1 = (2 ^ 5) << 4 ^ 3;
      int l1 = 4 << 3 ^ 3;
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

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e7! ");
         case 1:
            return sprnjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("vH[YP_");
         case 2:
            return sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014! ");
         default:
            return sprnjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("x[F[BBC\u0015hXKeA@^fYGD[JtA\\J[@PCA\rCLYXP\u0003");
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

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e7! ");
         case 1:
            return sprnjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("vH[YP_");
         case 2:
            return sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014! ");
         default:
            return sprnjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("x[F[BBC\u0015hXKeA@^fYGD[JtA\\J[@PCA\rCLYXP\u0003");
      }
   }
}
