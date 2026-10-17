package com.spire.presentation.packages;

import java.util.Arrays;

public final class sprugga {
   public static final boolean spr_u2031_ = !sprugga.class.desiredAssertionStatus();

   public static float[] spr_u253B__u2121_/* $VF was: spr┻℡ */(float[] afloat, int i, int j) {
      return afloat.length >= i + j ? afloat : Arrays.copyOf(afloat, 2 * (i + j));
   }

   public static void spr_u25CD__u2121_/* $VF was: spr◍℡ */(float[] afloat, int i, float[] afloat1, int j, float[] afloat2, int k, int l) {
      switch (l) {
         case 6:

            spr_u2509__u2121_/* $VF was: spr┉℡ */(afloat, i, afloat1, j, afloat2, k);
            return;
         case 8:
            spr_u251A__u2121_/* $VF was: spr┚℡ */(afloat, i, afloat1, j, afloat2, k);
            return;
         default:
            throw new InternalError(sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("I.w.s7r`\u007f5n6y`h9l%"));
      }
   }

   public static int[] spr_u322E__u20DE__u2122_/* $VF was: spr㈮⃞™ */(int[] aint, int i, int j) {
      return aint.length >= i + j ? aint : Arrays.copyOf(aint, 2 * (i + j));
   }

   public static void spr_u2158__u2122_/* $VF was: spr⅘™ */(float f, float[] afloat, int i, float[] afloat1, int j, float[] afloat2, int k) {
      float f1 = afloat[i + 0];
      float f2 = afloat[i + 1];
      float f3 = afloat[i + 2];
      float f4 = afloat[i + 3];
      float f5 = afloat[i + 4];
      float f6 = afloat[i + 5];
      float f7 = afloat[i + 6];
      float f8 = afloat[i + 7];
      if (afloat1 != null) {
         afloat1[j + 0] = f1;
         afloat1[j + 1] = f2;
      }

      if (afloat2 != null) {
         afloat2[k + 6] = f7;
         afloat2[k + 7] = f8;
      }

      f1 += f * (f3 - f1);
      f2 += f * (f4 - f2);
      f7 = f5 + f * (f7 - f5);
      f8 = f6 + f * (f8 - f6);
      float f9 = f3 + f * (f5 - f3);
      float f10 = f4 + f * (f6 - f4);
      f3 = f1 + f * (f9 - f1);
      f4 = f2 + f * (f10 - f2);
      f5 = f9 + f * (f7 - f9);
      f6 = f10 + f * (f8 - f10);
      f9 = f3 + f * (f5 - f3);
      f10 = f4 + f * (f6 - f4);
      if (afloat1 != null) {
         afloat1[j + 2] = f1;
         afloat1[j + 3] = f2;
         afloat1[j + 4] = f3;
         afloat1[j + 5] = f4;
         afloat1[j + 6] = f9;
         afloat1[j + 7] = f10;
      }

      if (afloat2 != null) {
         afloat2[k + 0] = f9;
         afloat2[k + 1] = f10;
         afloat2[k + 2] = f5;
         afloat2[k + 3] = f6;
         afloat2[k + 4] = f7;
         afloat2[k + 5] = f8;
      }
   }

   public static void spr_u251A__u2121_/* $VF was: spr┚℡ */(float[] afloat, int i, float[] afloat1, int j, float[] afloat2, int k) {
      float f = afloat[i + 0];
      float f1 = afloat[i + 1];
      float f2 = afloat[i + 2];
      float f3 = afloat[i + 3];
      float f4 = afloat[i + 4];
      float f5 = afloat[i + 5];
      float f6 = afloat[i + 6];
      float f7 = afloat[i + 7];
      if (afloat1 != null) {
         afloat1[j + 0] = f;
         afloat1[j + 1] = f1;
      }

      if (afloat2 != null) {
         afloat2[k + 6] = f6;
         afloat2[k + 7] = f7;
      }

      f = (f + f2) / 2.0F;
      f1 = (f1 + f3) / 2.0F;
      f6 = (f6 + f4) / 2.0F;
      f7 = (f7 + f5) / 2.0F;
      float f8 = (f2 + f4) / 2.0F;
      float f9 = (f3 + f5) / 2.0F;
      f2 = (f + f8) / 2.0F;
      f3 = (f1 + f9) / 2.0F;
      f4 = (f6 + f8) / 2.0F;
      f5 = (f7 + f9) / 2.0F;
      f8 = (f2 + f4) / 2.0F;
      f9 = (f3 + f5) / 2.0F;
      if (afloat1 != null) {
         afloat1[j + 2] = f;
         afloat1[j + 3] = f1;
         afloat1[j + 4] = f2;
         afloat1[j + 5] = f3;
         afloat1[j + 6] = f8;
         afloat1[j + 7] = f9;
      }

      if (afloat2 != null) {
         afloat2[k + 0] = f8;
         afloat2[k + 1] = f9;
         afloat2[k + 2] = f4;
         afloat2[k + 3] = f5;
         afloat2[k + 4] = f6;
         afloat2[k + 5] = f7;
      }
   }

   public static float spr_u215E__u2046__uFEFF__u2014_/* $VF was: spr⅞⁆﻿— */(float[] afloat, int i, int j) {
      if (spr_u2031_ || j % 2 == 0 && afloat.length >= i + j) {
         float f = 0.0F;

         int k;
         for (int l = k = i + 2; l < i + j; l = k) {
            float f1 = afloat[k];
            float f2 = afloat[k + 1];
            float f3 = afloat[k - 2];
            float f4 = afloat[k - 1];
            k += 2;
            f += spr_u2585__u2046__uFEFF__u2014_/* $VF was: spr▅⁆﻿— */(f1, f2, f3, f4);
         }

         return f;
      } else {
         throw new AssertionError("");
      }
   }

   public static float spr_u2585__u2046__uFEFF__u2014_/* $VF was: spr▅⁆﻿— */(float f, float f1, float f2, float f3) {
      float f4 = f2 - f;
      float f5 = f3 - f1;
      return (float)Math.sqrt(f4 * f4 + f5 * f5);
   }

   public static void spr_u2509__u2121_/* $VF was: spr┉℡ */(float[] afloat, int i, float[] afloat1, int j, float[] afloat2, int k) {
      float f = afloat[i + 0];
      float f1 = afloat[i + 1];
      float f2 = afloat[i + 2];
      float f3 = afloat[i + 3];
      float f4 = afloat[i + 4];
      float f5 = afloat[i + 5];
      if (afloat1 != null) {
         afloat1[j + 0] = f;
         afloat1[j + 1] = f1;
      }

      if (afloat2 != null) {
         afloat2[k + 4] = f4;
         afloat2[k + 5] = f5;
      }

      f = (f + f2) / 2.0F;
      f1 = (f1 + f3) / 2.0F;
      f4 = (f4 + f2) / 2.0F;
      f5 = (f5 + f3) / 2.0F;
      f2 = (f + f4) / 2.0F;
      f3 = (f1 + f5) / 2.0F;
      if (afloat1 != null) {
         afloat1[j + 2] = f;
         afloat1[j + 3] = f1;
         afloat1[j + 4] = f2;
         afloat1[j + 5] = f3;
      }

      if (afloat2 != null) {
         afloat2[k + 0] = f2;
         afloat2[k + 1] = f3;
         afloat2[k + 2] = f4;
         afloat2[k + 3] = f5;
      }
   }

   public static boolean spr_uFE34__u2121_/* $VF was: spr︴℡ */(double d0, double d1, double d2) {
      double d3;
      return (d3 = d1 - d0) <= d2 && d3 >= -d2;
   }

      public static float spr_u2547__u2046__uFEFF__u2014_(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprsuja arg1) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue1 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
      float recoveredValue2 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue3 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
      float recoveredValue4 = com.spire.presentation.packages.sprugga.spr_u2585__u2046__uFEFF__u2014_((float)(recoveredValue0), (float)(recoveredValue1), (float)(recoveredValue2), (float)(recoveredValue3));
      return (float)(recoveredValue4);
   }


   public static int spr_u25A0__u2121_/* $VF was: spr■℡ */(float f, float f1, float f2, float[] afloat, int i) {
      int j = i;
      if (f != 0.0F) {
         float f4;
         if ((f4 = f1 * f1 - 4.0F * f * f2) > 0.0F) {
            float f5 = (float)Math.sqrt(f4);
            if (f1 >= 0.0F) {
               int j1 = j;
               float f10 = 2.0F * f2;
               j++;
               afloat[j1] = f10 / (-f1 - f5);
               int i1 = j;
               float f7 = -f1;
               j++;
               afloat[i1] = (f7 - f5) / (2.0F * f);
            } else {
               int l = j;
               float f9 = -f1;
               j++;
               afloat[l] = (f9 + f5) / (2.0F * f);
               int k = j;
               float f8 = 2.0F * f2;
               j++;
               afloat[k] = f8 / (-f1 + f5);
            }
         } else if (f4 == 0.0F) {
            float f3 = -f1 / (2.0F * f);
            afloat[j++] = f3;
         }
      } else if (f1 != 0.0F) {
         float f6 = -f2 / f1;
         afloat[j++] = f6;
      }

      return j - i;
   }

   public static int spr_u322E__u20DE__u2121_/* $VF was: spr㈮⃞℡ */(float[] afloat, int i, int j, float f, float f1) {
      int k = i;

      int l;
      for (int i1 = l = i; i1 < i + j; i1 = ++l) {
         if (afloat[l] >= f && afloat[l] < f1) {
            afloat[k++] = afloat[l];
         }
      }

      return k;
   }

   public static float spr_u2156__u2121_/* $VF was: spr⅖℡ */(float f, float f1, float f2, float f3, float f4) {
      return f4 * (f4 * (f4 * f + f1) + f2) + f3;
   }

   public static void spr_uFEFF__u2014__u2121_/* $VF was: spr﻿—℡ */(float f, float[] afloat, int i, float[] afloat1, int j, float[] afloat2, int k) {
      float f1 = afloat[i + 0];
      float f2 = afloat[i + 1];
      float f3 = afloat[i + 2];
      float f4 = afloat[i + 3];
      float f5 = afloat[i + 4];
      float f6 = afloat[i + 5];
      if (afloat1 != null) {
         afloat1[j + 0] = f1;
         afloat1[j + 1] = f2;
      }

      if (afloat2 != null) {
         afloat2[k + 4] = f5;
         afloat2[k + 5] = f6;
      }

      f1 += f * (f3 - f1);
      f2 += f * (f4 - f2);
      f5 = f3 + f * (f5 - f3);
      f6 = f4 + f * (f6 - f4);
      f3 = f1 + f * (f5 - f1);
      f4 = f2 + f * (f6 - f2);
      if (afloat1 != null) {
         afloat1[j + 2] = f1;
         afloat1[j + 3] = f2;
         afloat1[j + 4] = f3;
         afloat1[j + 5] = f4;
      }

      if (afloat2 != null) {
         afloat2[k + 0] = f3;
         afloat2[k + 1] = f4;
         afloat2[k + 2] = f5;
         afloat2[k + 3] = f6;
      }
   }

   public static float spr_u2153__u2121_/* $VF was: spr⅓℡ */(float f) {
      int i;
      if ((i = ((Float.floatToRawIntBits(f) & 2139095040) >> 23) - 127) == 128) {
         return Math.abs(f);
      }

      if (i == -127) {
         return Float.MIN_VALUE;
      }

      int j;
      return (j = i - 23) >= -126 ? Float.intBitsToFloat(j + 127 << 23 & 2139095040) : Float.intBitsToFloat(1 << j - -149);
   }

   public static void spr_u2158__u2121_/* $VF was: spr⅘℡ */(float f, float[] afloat, int i, float[] afloat1, int j, float[] afloat2, int k, int l) {
      switch (l) {
         case 6:

            spr_uFEFF__u2014__u2121_/* $VF was: spr﻿—℡ */(f, afloat, i, afloat1, j, afloat2, k);
         default:
            return;
         case 8:
            spr_u2158__u2122_/* $VF was: spr⅘™ */(f, afloat, i, afloat1, j, afloat2, k);
      }
   }

   public static float spr_u252E__u2121_/* $VF was: spr┮℡ */(float f, float f1, float f2, float f3) {
      return f3 * (f3 * f + f1) + f2;
   }

   public static void spr_u2524__u2121_/* $VF was: spr┤℡ */(float[] afloat, int i, int j) {
      int k;
      for (int k1 = k = i + 1; k1 < i + j; k1 = k) {
         float f = afloat[k];

         int l;
         for (int i1 = l = k - 1; i1 >= i && afloat[l] > f; i1 = l) {
            int l1 = l + 1;
            float f1 = afloat[l];
            l--;
            afloat[l1] = f1;
         }

         int j1 = l + 1;
         k++;
         afloat[j1] = f;
      }
   }

   public static int spr_u233E__u2120_/* $VF was: spr⌾℠ */(float f, float f1, float f2, float f3, float[] afloat, int i, float f4, float f5) {
      if (f == 0.0F) {
         int k = spr_u25A0__u2121_/* $VF was: spr■℡ */(f1, f2, f3, afloat, i);
         return spr_u322E__u20DE__u2121_/* $VF was: spr㈮⃞℡ */(afloat, i, k, f4, f5) - i;
      }

      f1 /= f;
      f2 /= f;
      f3 /= f;
      double d0 = f1 * f1;
      double d1 = 0.3333333333333333 * (-0.3333333333333333 * d0 + f2);
      double d2 = 0.5 * (0.07407407407407407 * f1 * d0 - 0.3333333333333333 * f1 * f2 + f3);
      double d3 = d1 * d1 * d1;
      double d4;
      byte b0;
      if ((d4 = d2 * d2 + d3) < 0.0) {
         double d5 = 0.3333333333333333 * Math.acos(-d2 / Math.sqrt(-d3));
         double d6 = 2.0 * Math.sqrt(-d1);
         afloat[i + 0] = (float)(d6 * Math.cos(d5));
         afloat[i + 1] = (float)(-d6 * Math.cos(d5 + (Math.PI / 3)));
         afloat[i + 2] = (float)(-d6 * Math.cos(d5 - (Math.PI / 3)));
         b0 = 3;
      } else {
         double d8;
         double d9 = Math.cbrt((d8 = Math.sqrt(d4)) - d2);
         double d7 = -Math.cbrt(d8 + d2);
         afloat[i] = (float)(d9 + d7);
         b0 = 1;
         if (spr_uFE34__u2121_/* $VF was: spr︴℡ */(d4, 0.0, 1.0E-8)) {
            afloat[i + 1] = -(afloat[i] / 2.0F);
            b0 = 2;
         }
      }

      float f6 = 0.33333334F * f1;

      int j;
      for (int l = j = 0; l < b0; l = j) {
         int i1 = i + j;
         float f7 = afloat[i + j] - f6;
         j++;
         afloat[i1] = f7;
      }

      return spr_u322E__u20DE__u2121_/* $VF was: spr㈮⃞℡ */(afloat, i, b0, f4, f5) - i;
   }

   public static double spr_u2593__u2121_/* $VF was: spr▓℡ */(double d0) {
      int i;
      if ((i = (int)(((Double.doubleToRawLongBits(d0) & 9218868437227405312L) >> 52) - 1023L)) == 1024) {
         return Math.abs(d0);
      }

      if (i == -1023) {
         return Double.MIN_VALUE;
      }

      int j;
      return (j = i - 52) >= -1022 ? Double.longBitsToDouble(j + 1023L << 52 & 9218868437227405312L) : Double.longBitsToDouble(1L << j - -1074);
   }

   public static boolean spr_u322C__u20DD__u2121_/* $VF was: spr㈬⃝℡ */(float f, float f1, float f2) {
      float f3;
      return (f3 = f1 - f) <= f2 && f3 >= -f2;
   }
}
