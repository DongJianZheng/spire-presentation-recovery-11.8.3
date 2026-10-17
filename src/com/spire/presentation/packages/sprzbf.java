package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;

public class sprzbf {
   private static final int[] spr_u2020_ = new int[]{1, 1, 1, 0, 0, 0, 1, 0, 1};
   private static final int[] spr_u2026_;
   private static final int[] spr_u203C_ = new int[]{1, 0, 1, 0, 0, 1, 1, 1, 0};
   private static final int[] spr_u201D_ = new int[]{1, 1, 1, 1, 0, 0, 0, 1, 0};
   private static final int[] spr_u2031_;

   public static int[] spr_u2544__u2021_/* $VF was: spr╄‡ */(InputStream inputstream, int i, int j) throws IOException {
      int k = 31 - Integer.numberOfLeadingZeros(j);
      int l = (i * k + 7) / 8;
      return spr_u00A7__u2020_/* $VF was: spr§† */(sprmdf.spr_u201D__u2020_/* $VF was: spr”† */(inputstream, l), i, j);
   }

   public static byte[] spr_u252D__u2020_/* $VF was: spr┭† */(int[] aint) {
      byte[] aint2 = new byte[((aint.length * 3 + 1) / 2 + 7) / 8];
      boolean flag = true;
      byte[] abyte = (byte[])aint2;
      int i = 0;
      int j = 0;
      int k = 0;

      while (k < aint.length / 2 * 2) {
         int j2 = aint[k] + 1;
         k++;
         int l = j2;
         int l1 = aint[k] + 1;
         k++;
         int i1 = l1;
         if (l == 0 && i1 == 0) {
            throw new IllegalStateException(sprkgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("%z\u0000s\u000bw\u00006\tx\u000fy\b\u007f\u0002qM"));
         }

         int j1 = l * 3 + i1;
         int[] aint2__int_array_735_21 = new int[3];
         flag = true;
         aint2__int_array_735_21[0] = spr_u2020_[j1];
         aint2__int_array_735_21[1] = spr_u201D_[j1];
         aint2__int_array_735_21[2] = spr_u203C_[j1];
         int[] aint1 = aint2__int_array_735_21;

         int k1;
         for (int i2 = k1 = 0; i2 < 3; i2 = ++k1) {
            abyte[j] = (byte)(abyte[j] | aint1[k1] << i);
            if (i == 7) {
               j++;
               i = 0;
            } else {
               i++;
            }
         }
      }

      return abyte;
   }

   public static byte[] spr_u2540__u2021_/* $VF was: spr╀‡ */(int[] aint) {
      BigInteger biginteger = BigInteger.ZERO;

      int i;
      for (int j = i = aint.length - 1; j >= 0; j = i) {
         BigInteger biginteger1 = biginteger.multiply(BigInteger.valueOf(3L));
         long k = aint[i] + 1;
         i--;
         biginteger = biginteger1.add(BigInteger.valueOf(k));
      }

      i = (BigInteger.valueOf(3L).pow(aint.length).bitLength() + 7) / 8;
      byte[] abyte;
      if ((abyte = biginteger.toByteArray()).length < i) {
         byte[] abyte2 = new byte[i];
         boolean flag = true;
         byte[] abyte1 = abyte2;
         System.arraycopy(abyte, 0, abyte1, i - abyte.length, abyte.length);
         return abyte1;
      }

      if (abyte.length > i) {
         abyte = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, 1, abyte.length);
      }

      return abyte;
   }

   static {
      int[] aint = new int[8];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 0;
      aint[2] = 0;
      aint[3] = 1;
      aint[4] = 1;
      aint[5] = 1;
      aint[6] = -1;
      aint[7] = -1;
      spr_u2026_ = aint;
      aint = new int[8];
      flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = -1;
      aint[3] = 0;
      aint[4] = 1;
      aint[5] = -1;
      aint[6] = 0;
      aint[7] = 1;
      spr_u2031_ = aint;
   }

   public static int[] spr_u2522__u2021_/* $VF was: spr┢‡ */(byte[] abyte, int i) {
      BigInteger biginteger = new BigInteger(1, abyte);
      int[] aint1 = new int[i];
      boolean flag = true;
      int[] aint = aint1;

      int j;
      for (int k = j = 0; k < i; k = j) {
         aint[j] = biginteger.mod(BigInteger.valueOf(3L)).intValue() - 1;
         if (aint[j] > 1) {
            aint[j] -= 3;
         }

         j++;
         biginteger = biginteger.divide(BigInteger.valueOf(3L));
      }

      return aint;
   }

   public static int[] spr_u2504__u2020_/* $VF was: spr┄† */(byte[] abyte, int i) {
      int[] aint1 = new int[i];
      boolean flag = true;
      int[] aint = aint1;
      int j = 0;
      int k = 0;

      while (k < abyte.length * 8) {
         int l = spr_u215F__u2021_/* $VF was: spr⅟‡ */(abyte, k);
         int i1 = spr_u215F__u2021_/* $VF was: spr⅟‡ */(abyte, ++k);
         int j1 = spr_u215F__u2021_/* $VF was: spr⅟‡ */(abyte, ++k);
         k++;
         int k1 = l * 4 + i1 * 2 + j1;
         aint[j++] = spr_u2026_[k1];
         aint[j++] = spr_u2031_[k1];
         if (j > i - 2) {
            return aint;
         }
      }

      return aint;
   }

   public static int[] spr_u258F__u2021_/* $VF was: spr▏‡ */(InputStream inputstream, int i) throws IOException {
      int j = (int)Math.ceil(i * Math.log(3.0) / Math.log(2.0) / 8.0);
      return spr_u2522__u2021_/* $VF was: spr┢‡ */(sprmdf.spr_u201D__u2020_/* $VF was: spr”† */(inputstream, j), i);
   }

   public static int[] spr_u00A7__u2020_/* $VF was: spr§† */(byte[] abyte, int i, int j) {
      int[] aint1 = new int[i];
      int i2 = 1;
      int[] aint = aint1;
      int k = 31 - Integer.numberOfLeadingZeros(j);
      int l = i * k;
      int i1 = 0;

      int j1;
      for (int l1 = j1 = 0; l1 < l; l1 = j1) {
         if (j1 > 0 && j1 % k == 0) {
            i1++;
         }

         int k1 = spr_u215F__u2021_/* $VF was: spr⅟‡ */(abyte, j1);
         i2 = aint[i1] + (k1 << j1 % k);
         j1++;
         aint[i1] = i2;
      }

      return aint;
   }

   public static byte[] spr_u2102__u2021_/* $VF was: sprℂ‡ */(int[] aint, int i) {
      int j = 31 - Integer.numberOfLeadingZeros(i);
      byte[] abyte1 = new byte[(aint.length * j + 7) / 8];
      boolean flag = true;
      byte[] abyte = abyte1;
      int k = 0;
      int l = 0;

      int i1;
      int j1;
      for (int l1 = i1 = 0; l1 < aint.length; l1 = ++i1) {
         for (int i2 = j1 = 0; i2 < j; i2 = ++j1) {
            int k1 = aint[i1] >> j1 & 1;
            abyte[l] = (byte)(abyte[l] | k1 << k);
            if (k == 7) {
               l++;
               k = 0;
            } else {
               k++;
            }
         }
      }

      return abyte;
   }

   private static int spr_u215F__u2021_(byte[] arg0, int arg1) {
      int var2 = arg1 / 8;
      return (arg0[var2] & 255) >> arg1 % 8 & 1;
   }
}
