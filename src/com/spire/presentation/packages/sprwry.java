package com.spire.presentation.packages;

public final class sprwry {
   public static final int spr_u2030_ = 3;
   public static final int spr_uFE3C_ = 10;
   public static final int spr_u2023_ = 11;
   public static final int spr_u2013_ = 2;
   public static final int spr_uFEFF__u2014_ = 18;
   public static final int spr_u00AC_ = 21;
   public static final int spr_uFE3B_ = 12;
   public static final int spr_u203B_ = 9;
   public static final int spr_u00A7_ = 17;
   public static final int spr_u2046_ = 22;
   public static final int spr_u2122_ = 5;
   public static final int spr_u2021_ = 4;
   public static final int spr_u2022_ = 20;
   public static final int spr_u00AE_ = 6;
   public static final int spr_u00A9_ = 8;
   public static final int spr_u2019_ = 16;
   public static final int spr_u00B6_ = 15;
   public static final int spr_u201C_ = 14;
   public static final int spr_u2018_ = 7;
   public static final int spr_u2020_ = 13;
   public static final int spr_u2026_ = 19;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 23;
   public static final int spr_u2031_ = 0;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[23];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      aint[6] = 6;
      aint[7] = 7;
      aint[8] = 8;
      aint[9] = 9;
      aint[10] = 10;
      aint[11] = 11;
      aint[12] = 12;
      aint[13] = 13;
      aint[14] = 14;
      aint[15] = 15;
      aint[16] = 16;
      aint[17] = 17;
      aint[18] = 18;
      aint[19] = 19;
      aint[20] = 20;
      aint[21] = 21;
      aint[22] = 22;
      return aint;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 3 ^ 5;
      int l1 = 4 << 4 ^ (2 ^ 5) << 1;
      int i2 = 4 << 4 ^ 1;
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

            return sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u001fP\rC\tv\u0014G\t]\u001fZ\u0003]");
         case 1:
            return sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011U7G$C\u0015H3J1c8J=V'C\u0000I");
         case 2:
            return sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */(")@\u000fR\u001cV-]\u000b_\tv\u0000_\u0005C\u001fV");
         case 3:
            return sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c'E5V1g&E\u0000I");
         case 4:
            return sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u001fP\rC\tr\u001eP");
         case 5:
            return sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011U7G$C\u0017J;E?Q=U1g&E\u0000I");
         case 6:
            return sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */(")@\u000fR\u001cV/_\u0003P\u0007D\u0005@\tr\u001eP");
         case 7:
            return sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c'E5V1c8J=V O7G8w!G0T5H ~");
         case 8:
            return sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u001fP\rC\tv\u0000_\u0005C\u0018Z\u000fR\u0000b\u0019R\bA\r]\u0018j");
         case 9:
            return sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c'E5V1w!G0T5R=E\u0016C.O1T");
         case 10:
            return sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */(")@\u000fR\u001cV\"\\*Z\u0000_");
         case 11:
            return sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011U7G$C\u001aI\u0018O:C");
         case 12:
            return sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */(")@\u000fR\u001cV-F\u0018\\ Z\u0002V");
         case 13:
            return sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c'E5V1g!R;e!T\"C");
         case 14:
            return sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */(")@\u000fR\u001cV/\\\u001e]\tA Z\u0002V");
         case 15:
            return sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c'E5V1e;T:C&e!T\"C");
         case 16:
            return sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */(")@\u000fR\u001cV?^\u0003\\\u0018[ Z\u0002V");
         case 17:
            return sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c'E5V1u9I;R<e!T\"C");
         case 18:
            return sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u001fP\rC\t`\u0015^\u0001V\u0018A\u0005P Z\u0002V");
         case 19:
            return sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011U7G$C\u0007_9K1R&O7e!T\"C");
         case 20:
            return sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */(")@\u000fR\u001cV*A\tV\n\\\u001e^");
         case 21:
            return sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c'E5V1`=J8e;J;T");
         case 22:
            return sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u001fP\rC\t\u007f\u0005]\tp\u0003_\u0003A");
         default:
            return sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("s:M:I#Htc'v5R<c'E5V1\u0006\"G8S1\b");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */(")@\u000fR\u001cV3v\u0014G\t]\u001fZ\u0003]").equals(s)) {
         return 0;
      } else if (sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c'E5V1y\u0015H3J1y\u0011J8O$U1y\u0000I").equals(s)) {
         return 1;
      } else if (sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */(")@\u000fR\u001cV3r\u0002T\u0000V3v\u0000_\u0005C\u001fV").equals(s)) {
         return 2;
      } else if (sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c'E5V1y\u0015T7y\u0000I").equals(s)) {
         return 3;
      } else if (sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */(")@\u000fR\u001cV3r\u001eP").equals(s)) {
         return 4;
      } else if (sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c'E5V1y\u0017J;E?Q=U1y\u0015T7y\u0000I").equals(s)) {
         return 5;
      } else if (sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */(")@\u000fR\u001cV3p\u0000\\\u000fX\u001bZ\u001fV3r\u001eP").equals(s)) {
         return 6;
      } else if (sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011U7G$C\u000bc8J=V O7G8y\u0005S5B&G:R\u000b~").equals(s)) {
         return 7;
      } else if (sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */(")@\u000fR\u001cV3v\u0000_\u0005C\u0018Z\u000fR\u0000l=F\rW\u001eR\u0002G3j").equals(s)) {
         return 8;
      } else if (sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c'E5V1y\u0005S5B&G O7y\u0016C.O1T").equals(s)) {
         return 9;
      } else if (sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */(")@\u000fR\u001cV3}\u0003l*Z\u0000_").equals(s)) {
         return 10;
      } else if (sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011U7G$C\u000bh;y\u0018O:C").equals(s)) {
         return 11;
      } else if (sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */(")@\u000fR\u001cV3r\u0019G\u0003l Z\u0002V").equals(s)) {
         return 12;
      } else if (sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c'E5V1y\u0015S I\u000be!T\"C").equals(s)) {
         return 13;
      } else if (sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */(")@\u000fR\u001cV3p\u0003A\u0002V\u001el Z\u0002V").equals(s)) {
         return 14;
      } else if (sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c'E5V1y\u0017I&H1T\u000be!T\"C").equals(s)) {
         return 15;
      } else if (sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */(")@\u000fR\u001cV3`\u0001\\\u0003G\u0004l Z\u0002V").equals(s)) {
         return 16;
      } else if (sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c'E5V1y\u0007K;I N\u000be!T\"C").equals(s)) {
         return 17;
      } else if (sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u001fP\rC\tl?J\u0001^\tG\u001eZ\u000fl Z\u0002V").equals(s)) {
         return 18;
      } else if (sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011U7G$C\u000bu-K9C T=E\u000be!T\"C").equals(s)) {
         return 19;
      } else if (sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u001fP\rC\tl*A\tV\n\\\u001e^").equals(s)) {
         return 20;
      } else if (sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c'E5V1y\u0012O8J\u000be;J;T").equals(s)) {
         return 21;
      } else if (sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u001fP\rC\tl Z\u0002V3p\u0003_\u0003A").equals(s)) {
         return 22;
      } else {
         throw new IllegalArgumentException(sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001H?H;Q:\u0006\u0011U\u0004G N\u0011U7G$CtH5K1\b"));
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */(")@\u000fR\u001cV3v\u0014G\t]\u001fZ\u0003]");
         case 1:
            return sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c'E5V1y\u0015H3J1y\u0011J8O$U1y\u0000I");
         case 2:
            return sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */(")@\u000fR\u001cV3r\u0002T\u0000V3v\u0000_\u0005C\u001fV");
         case 3:
            return sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c'E5V1y\u0015T7y\u0000I");
         case 4:
            return sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */(")@\u000fR\u001cV3r\u001eP");
         case 5:
            return sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c'E5V1y\u0017J;E?Q=U1y\u0015T7y\u0000I");
         case 6:
            return sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */(")@\u000fR\u001cV3p\u0000\\\u000fX\u001bZ\u001fV3r\u001eP");
         case 7:
            return sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011U7G$C\u000bc8J=V O7G8y\u0005S5B&G:R\u000b~");
         case 8:
            return sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */(")@\u000fR\u001cV3v\u0000_\u0005C\u0018Z\u000fR\u0000l=F\rW\u001eR\u0002G3j");
         case 9:
            return sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c'E5V1y\u0005S5B&G O7y\u0016C.O1T");
         case 10:
            return sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */(")@\u000fR\u001cV3}\u0003l*Z\u0000_");
         case 11:
            return sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011U7G$C\u000bh;y\u0018O:C");
         case 12:
            return sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */(")@\u000fR\u001cV3r\u0019G\u0003l Z\u0002V");
         case 13:
            return sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c'E5V1y\u0015S I\u000be!T\"C");
         case 14:
            return sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */(")@\u000fR\u001cV3p\u0003A\u0002V\u001el Z\u0002V");
         case 15:
            return sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c'E5V1y\u0017I&H1T\u000be!T\"C");
         case 16:
            return sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */(")@\u000fR\u001cV3`\u0001\\\u0003G\u0004l Z\u0002V");
         case 17:
            return sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c'E5V1y\u0007K;I N\u000be!T\"C");
         case 18:
            return sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u001fP\rC\tl?J\u0001^\tG\u001eZ\u000fl Z\u0002V");
         case 19:
            return sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011U7G$C\u000bu-K9C T=E\u000be!T\"C");
         case 20:
            return sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u001fP\rC\tl*A\tV\n\\\u001e^");
         case 21:
            return sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c'E5V1y\u0012O8J\u000be;J;T");
         case 22:
            return sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u001fP\rC\tl Z\u0002V3p\u0003_\u0003A");
         default:
            return sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("s:M:I#Htc'v5R<c'E5V1\u0006\"G8S1\b");
      }
   }
}
