package com.spire.presentation.packages;

@sprtea
public final class sprykaa {
   public static final int spr_u201C_ = 0;
   public static final int spr_u2018_ = 6;
   public static final int spr_u2020_ = 1;
   public static final int spr_u2026_ = 3;
   public static final int spr_u203C_ = 4;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 0;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprzvm.spr_u2156__u201C_/* $VF was: spr⅖“ */("nlNf\u0000\u007f\u0000GEeAvLw");
         case 1:
            return sprrnm.spr_u2156__u201C_/* $VF was: spr⅖“ */("Jvmw|");
         case 2:
            return sprzvm.spr_u2156__u201C_/* $VF was: spr⅖“ */("srUbRf");
         case 3:
            return sprrnm.spr_u2156__u201C_/* $VF was: spr⅖“ */("Yw\u007fu}");
         case 4:
            return sprzvm.spr_u2156__u201C_/* $VF was: spr⅖“ */("@UqLz");
         default:
            return sprrnm.spr_u2156__u201C_/* $VF was: spr⅖“ */("Lvrvvow8Zwtzpv|Zkyzs|lj8oyum|6");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 3 ^ 5;
      int l1 = (2 ^ 5) << 4 ^ 3 << 1;
      int i2 = (2 ^ 5) << 4 ^ 2 << 2 ^ 1;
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

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[6];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 0;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprzvm.spr_u2156__u201C_/* $VF was: spr⅖“ */("nlNf\u0000\u007f\u0000GEeAvLw");
         case 1:
            return sprrnm.spr_u2156__u201C_/* $VF was: spr⅖“ */("Jvmw|");
         case 2:
            return sprzvm.spr_u2156__u201C_/* $VF was: spr⅖“ */("srUbRf");
         case 3:
            return sprrnm.spr_u2156__u201C_/* $VF was: spr⅖“ */("Yw\u007fu}");
         case 4:
            return sprzvm.spr_u2156__u201C_/* $VF was: spr⅖“ */("@UqLz");
         default:
            return sprrnm.spr_u2156__u201C_/* $VF was: spr⅖“ */("Lvrvvow8Zwtzpv|Zkyzs|lj8oyum|6");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprzvm.spr_u2156__u201C_/* $VF was: spr⅖“ */("nlNf").equals(s)) {
         return 0;
      } else if (sprrnm.spr_u2156__u201C_/* $VF was: spr⅖“ */("Jvmw|").equals(s)) {
         return 1;
      } else if (sprzvm.spr_u2156__u201C_/* $VF was: spr⅖“ */("srUbRf").equals(s)) {
         return 2;
      } else if (sprrnm.spr_u2156__u201C_/* $VF was: spr⅖“ */("Yw\u007fu}").equals(s)) {
         return 3;
      } else if (sprzvm.spr_u2156__u201C_/* $VF was: spr⅖“ */("@UqLz").equals(s)) {
         return 4;
      } else if ("Default".equals(s)) {
         return 0;
      } else {
         throw new IllegalArgumentException(sprrnm.spr_u2156__u201C_/* $VF was: spr⅖“ */("Mwswwnv9[vu{qw}[jx{r}mk9vxu|6"));
      }
   }
}
