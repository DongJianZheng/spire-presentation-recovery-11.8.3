package com.spire.presentation.packages;

public final class sprmiaa {
   public static final int spr_u2018_ = 5;
   public static final int spr_u2020_ = -4;
   public static final int spr_u2026_ = -12;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = -8;
   public static final int spr_u2031_ = -16;

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("Left".equals(s)) {
         return 0;
      } else if (sprcwq.spr_u2156__u201C_/* $VF was: spr⅖“ */("?9\u0012(\u0019.").equals(s)) {
         return -4;
      } else if ("Right".equals(s)) {
         return -8;
      } else if (spreqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("sBIE^I").equals(s)) {
         return -12;
      } else if (sprcwq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013\t(\u000f5\u00189").equals(s)) {
         return -16;
      } else {
         throw new IllegalArgumentException(spreqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("yTGTCMB\u001a|[K_bOAXIHmVE]BWITX\u001aB[A_\u0002"));
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[5];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = -4;
      aint[2] = -8;
      aint[3] = -12;
      aint[4] = -16;
      return aint;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 3 ^ 5;
      int l1 = (2 ^ 5) << 4 ^ 1 << 1;
      int i2 = 2 << 3 ^ 3 ^ 5;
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
         case -16:

            return sprcwq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013\t(\u000f5\u00189");
         case -12:
            return spreqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("sBIE^I");
         case -8:
            return "Right";
         case -4:
            return sprcwq.spr_u2156__u201C_/* $VF was: spr⅖“ */("?9\u0012(\u0019.");
         case 0:
            return "Left";
         default:
            return spreqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("oBQBU[T\fjM]ItYWN_^{@SKTA_BN\fLMVY_\u0002");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case -16:

            return sprcwq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013\t(\u000f5\u00189");
         case -12:
            return spreqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("sBIE^I");
         case -8:
            return "Right";
         case -4:
            return sprcwq.spr_u2156__u201C_/* $VF was: spr⅖“ */("?9\u0012(\u0019.");
         case 0:
            return "Left";
         default:
            return spreqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("oBQBU[T\fjM]ItYWN_^{@SKTA_BN\fLMVY_\u0002");
      }
   }
}
