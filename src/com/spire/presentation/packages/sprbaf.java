package com.spire.presentation.packages;

public final class sprbaf {
   public static int spr_u222D__u2020_/* $VF was: spr∭† */(byte[] abyte) {
      if (abyte.length > 4) {
         throw new ArithmeticException(sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bi\u0017f\rn\u0005'\bi\u0011r\u0015'\rb\u000f`\u0015o"));
      }

      if (abyte.length == 0) {
         return 0;
      }

      int i = 0;

      int j;
      for (int k = j = 0; k < abyte.length; k = j) {
         int l = abyte[j] & 255;
         int i1 = 8 * (abyte.length - 1 - j);
         j++;
         i |= l << i1;
      }

      return i;
   }

   public static int[] spr_u257E__u2020_/* $VF was: spr╾† */(byte[] abyte) {
      int i = (abyte.length + 3) / 4;
      int j = abyte.length & 3;
      int[] aint1 = new int[i];
      int j1 = 1;
      int[] aint = aint1;
      byte b0 = 0;

      int k;
      for (int l = k = 0; l <= i - 2; l = k) {
         int i1 = k;
         j1 = spr_u251D__u2020_/* $VF was: spr┝† */(abyte, b0);
         k++;
         aint[i1] = j1;
         b0 += 4;
      }

      if (j != 0) {
         aint[i - 1] = spr_u257E__u2021_/* $VF was: spr╾‡ */(abyte, b0, j);
         return aint;
      } else {
         aint[i - 1] = spr_u251D__u2020_/* $VF was: spr┝† */(abyte, b0);
         return aint;
      }
   }

   public static byte[] spr_u2247__u2046_/* $VF was: spr≇⁆ */(int i, int j) throws ArithmeticException {
      if (i < 0) {
         return null;
      }

      int k;
      if ((k = sproef.spr_u2154__u2021_/* $VF was: spr⅔‡ */(i)) > j) {
         throw new ArithmeticException(
            sprzxe.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "%B\bM\tWFF\b@\tG\u0003\u0003\u0001J\u0010F\b\u0003\u000fM\u0012F\u0001F\u0014\u0003\u000fM\u0012LFP\u0016F\u0005J\u0000J\u0003GFM\u0013N\u0004F\u0014\u0003\tEFL\u0005W\u0003W\u0015\r"
            )
         );
      }

      byte[] abyte1 = new byte[j];
      byte b0 = 1;
      byte[] abyte = abyte1;

      int l;
      for (int i1 = l = j - 1; i1 >= j - k; i1 = l) {
         int j1 = l;
         b0 = (byte)(i >>> 8 * (j - 1 - l));
         l--;
         abyte[j1] = b0;
      }

      return abyte;
   }

   public static int spr_u251D__u2020_/* $VF was: spr┝† */(byte[] abyte, int i) {
      int j = abyte[i] & 255;
      i++;
      return j << 24 | (abyte[i] & 0xFF) << 16 | (abyte[++i] & 0xFF) << 8 | abyte[++i] & 0xFF;
   }

   public static void spr_u2594__u2021_/* $VF was: spr▔‡ */(int i, byte[] abyte, int j, int k) {
      int l;
      for (int i1 = l = k - 1; i1 >= 0; i1 = l) {
         int j1 = j + l;
         byte b0 = (byte)(i >>> 8 * (k - 1 - l));
         l--;
         abyte[j1] = b0;
      }
   }

   public static byte[] spr_u2541__u2021_/* $VF was: spr╁‡ */(int i) {
      byte[] abyte1 = new byte[4];
      boolean flag = true;
      byte[] abyte = abyte1;
      abyte[0] = (byte)(i >>> 24);
      abyte[1] = (byte)(i >>> 16);
      abyte[2] = (byte)(i >>> 8);
      abyte[3] = (byte)i;
      return abyte;
   }

   public static long spr_u2581__u2020_/* $VF was: spr▁† */(byte[] abyte, int i) {
      long j = abyte[i];
      i++;
      j = (j & 255L) << 56;
      long k = abyte[i];
      i++;
      j |= (k & 255L) << 48;
      k = abyte[i];
      i++;
      j |= (k & 255L) << 40;
      k = abyte[i];
      i++;
      j |= (k & 255L) << 32;
      k = abyte[i];
      i++;
      return j | (k & 255L) << 24 | (abyte[i] & 255) << 16 | (abyte[++i] & 255) << 8 | abyte[++i] & 0xFF;
   }

   public static void spr_u2534__u2020_/* $VF was: spr┴† */(int i, byte[] abyte, int j) {
      int i1 = j;
      int j1 = i >>> 24;
      j++;
      abyte[i1] = (byte)j1;
      int l = j;
      i1 = i >>> 16;
      j++;
      abyte[l] = (byte)i1;
      int k = j;
      l = i >>> 8;
      j++;
      abyte[k] = (byte)l;
      abyte[j] = (byte)i;
   }

   public static void spr_u250B__u2020_/* $VF was: spr┋† */(long i, byte[] abyte, int j) {
      int k3 = j;
      long l3 = i >>> 56;
      j++;
      abyte[k3] = (byte)l3;
      int j3 = j;
      long l1 = i >>> 48;
      j++;
      abyte[j3] = (byte)l1;
      int i3 = j;
      long k1 = i >>> 40;
      j++;
      abyte[i3] = (byte)k1;
      int l2 = j;
      long j1 = i >>> 32;
      j++;
      abyte[l2] = (byte)j1;
      int k2 = j;
      long i1 = i >>> 24;
      j++;
      abyte[k2] = (byte)i1;
      int j2 = j;
      long l = i >>> 16;
      j++;
      abyte[j2] = (byte)l;
      int i2 = j;
      long k = i >>> 8;
      j++;
      abyte[i2] = (byte)k;
      abyte[j] = (byte)i;
   }

   public static int spr_u257E__u2021_/* $VF was: spr╾‡ */(byte[] abyte, int i, int j) {
      if (abyte.length != 0 && abyte.length >= i + j - 1) {
         int k = 0;

         int l;
         for (int i1 = l = 0; i1 < j; i1 = l) {
            int j1 = abyte[i + l] & 255;
            int k1 = 8 * (j - l - 1);
            l++;
            k |= j1 << k1;
         }

         return k;
      } else {
         return 0;
      }
   }

   public static byte[] spr_u21AE__u2020_/* $VF was: spr↮† */(int[] aint, int i) {
      int j = aint.length;
      byte[] abyte1 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte1;
      byte b0 = 0;

      int k;
      for (int l = k = 0; l <= j - 2; l = k) {
         int i1 = aint[k];
         k++;
         spr_u2534__u2020_/* $VF was: spr┴† */(i1, abyte, b0);
         b0 += 4;
      }

      spr_u2594__u2021_/* $VF was: spr▔‡ */(aint[j - 1], abyte, b0, i - b0);
      return abyte;
   }

   public static byte[] spr_u322C__u20DD__u2046_/* $VF was: spr㈬⃝⁆ */(int[] aint) {
      byte[] abyte1 = new byte[aint.length << 2];
      boolean flag = true;
      byte[] abyte = abyte1;

      int i;
      for (int j = i = 0; j < aint.length; j = i) {
         spr_u2534__u2020_/* $VF was: spr┴† */(aint[i], abyte, i++ << 2);
      }

      return abyte;
   }

   public static byte[] spr_u2523__u2020_/* $VF was: spr┣† */(long i) {
      byte[] abyte1 = new byte[8];
      boolean flag = true;
      byte[] abyte = abyte1;
      abyte[0] = (byte)(i >>> 56);
      abyte[1] = (byte)(i >>> 48);
      abyte[2] = (byte)(i >>> 40);
      abyte[3] = (byte)(i >>> 32);
      abyte[4] = (byte)(i >>> 24);
      abyte[5] = (byte)(i >>> 16);
      abyte[6] = (byte)(i >>> 8);
      abyte[7] = (byte)i;
      return abyte;
   }
   private sprbaf() {
   }
}
