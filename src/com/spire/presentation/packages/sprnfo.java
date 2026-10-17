package com.spire.presentation.packages;

@sprtea
public final class sprnfo {
   public static final int spr_u201C_ = 2;
   public static final int spr_u2018_ = 4;
   public static final int spr_u2020_ = 0;
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 6;
   public static final int spr_u201D_ = -1;
   public static final int spr_u2031_ = 3;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3;
      int l1 = 4 << 4 ^ 1 << 1;
      int i2 = 3 << 3 ^ 1;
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
         case -1:

            return sprtza.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f~ q:y2");
         case 0:
            return sprmro.spr_u2156__u201C_/* $VF was: spr⅖“ */("s\u0018]8Q\u001aU\tX\b");
         case 1:
            return sprtza.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ey1x\u0005`3u2");
         case 2:
            return sprmro.spr_u2156__u201C_/* $VF was: spr⅖“ */("4]\u001b\\-A\u001dX\u0015@\u0005");
         case 3:
            return sprtza.spr_u2156__u201C_/* $VF was: spr⅖“ */("^9~3");
         case 4:
            return sprmro.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u001dX\u001a");
         default:
            return sprmro.spr_u2156__u201C_/* $VF was: spr⅖“ */(")Z\u0017Z\u0013C\u0012\u0014;P\u0015d\u0015L\u0019X3R\u001aG\u0019@1[\u0018Q\\B\u001dX\tQR");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[6];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = -1;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case -1:

            return sprmro.spr_u2156__u201C_/* $VF was: spr⅖“ */("5Z\nU\u0010]\u0018");
         case 0:
            return sprtza.spr_u2156__u201C_/* $VF was: spr⅖“ */("W2y\u0012u0q#|\"");
         case 1:
            return sprmro.spr_u2156__u201C_/* $VF was: spr⅖“ */("4]\u001b\\/D\u0019Q\u0018");
         case 2:
            return sprtza.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ey1x\u0007e7|?d/");
         case 3:
            return sprmro.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u0013Z\u0019");
         case 4:
            return sprtza.spr_u2156__u201C_/* $VF was: spr⅖“ */("X7|0");
         default:
            return sprtza.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003~=~9g80\u0011t?@?h3|\u0019v0c3d\u001b\u007f2uvf7|#ux");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprmro.spr_u2156__u201C_/* $VF was: spr⅖“ */("s\u0018]8Q\u001aU\tX\b").equals(s)) {
         return 0;
      } else if (sprtza.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ey1x\u0005`3u2").equals(s)) {
         return 1;
      } else if (sprmro.spr_u2156__u201C_/* $VF was: spr⅖“ */("4]\u001b\\-A\u001dX\u0015@\u0005").equals(s)) {
         return 2;
      } else if (sprtza.spr_u2156__u201C_/* $VF was: spr⅖“ */("^9~3").equals(s)) {
         return 3;
      } else if (sprmro.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u001dX\u001a").equals(s)) {
         return 4;
      } else if (sprtza.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f~ q:y2").equals(s)) {
         return -1;
      } else {
         throw new IllegalArgumentException(
            sprmro.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\u0012_\u0012[\u000bZ\\s\u0018],]\u0004Q\u0010{\u001aR\u000fQ\by\u0013P\u0019\u0014\u0012U\u0011QR")
         );
      }
   }
}
