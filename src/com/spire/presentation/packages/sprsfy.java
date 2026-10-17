package com.spire.presentation.packages;

@sprtea
public final class sprsfy {
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 3;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 2;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      return aint;
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprmro.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\bF\u0015Z\u001b");
         case 1:
            return spruoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("hsKdCt");
         case 2:
            return "Color";
         default:
            return sprmro.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ")Z\u0017Z\u0013C\u0012\u0014(]\u0011Q=Z\u0015Y\u001d@\u0019v\u0019\\\u001dB\u0015[\u000eb\u001dX\tQ(M\fQ9Z\tY\\B\u001dX\tQR"
            );
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (spruoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("urToHa").equals(s)) {
         return 0;
      } else if (sprmro.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\tY\u001eQ\u000e").equals(s)) {
         return 1;
      } else if ("Color".equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(spruoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("shMhIqH&roKcghOkGrCDCnGpOiTPGjScr\u007fVcchSk\u0006hGkC("));
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprmro.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\bF\u0015Z\u001b");
         case 1:
            return spruoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("hsKdCt");
         case 2:
            return "Color";
         default:
            return sprmro.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ")Z\u0017Z\u0013C\u0012\u0014(]\u0011Q=Z\u0015Y\u001d@\u0019v\u0019\\\u001dB\u0015[\u000eb\u001dX\tQ(M\fQ9Z\tY\\B\u001dX\tQR"
            );
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 3 ^ 2;
      int k1 = (2 ^ 5) << 4 ^ 5;
      int l1 = 4 << 4 ^ 2 ^ 5;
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
}
