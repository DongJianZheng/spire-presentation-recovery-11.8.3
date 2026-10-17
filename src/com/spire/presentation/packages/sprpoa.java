package com.spire.presentation.packages;

public final class sprpoa {
   public static long spr_u2581__u2020_/* $VF was: spr▁† */(byte[] abyte, int i) {
      int j3 = abyte[i] & 255;
      i++;
      long j = j3;
      int k3 = abyte[i] & 255;
      i++;
      long k = j | k3 << 8;
      k3 = abyte[i] & 255;
      i++;
      long l = k | k3 << 16;
      long i2 = abyte[i];
      i++;
      long i1 = l | (i2 & 255L) << 24;
      long j2 = abyte[i];
      i++;
      long j1 = i1 | (j2 & 255L) << 32;
      long k2 = abyte[i];
      i++;
      long k1 = j1 | (k2 & 255L) << 40;
      long l2 = abyte[i];
      i++;
      long l1 = k1 | (l2 & 255L) << 48;
      long i3 = abyte[i];
      i++;
      return l1 | (i3 & 255L) << 56;
   }

   public static byte[] spr_u2541__u2021_/* $VF was: spr╁‡ */(int i) {
      byte[] abyte1 = new byte[4];
      boolean flag = true;
      byte[] abyte = abyte1;
      abyte[0] = (byte)i;
      abyte[1] = (byte)(i >>> 8);
      abyte[2] = (byte)(i >>> 16);
      abyte[3] = (byte)(i >>> 24);
      return abyte;
   }

   public static int spr_u222D__u2020_/* $VF was: spr∭† */(byte[] abyte) {
      return abyte[0] & 0xFF | (abyte[1] & 0xFF) << 8 | (abyte[2] & 0xFF) << 16 | (abyte[3] & 0xFF) << 24;
   }

   public static byte[] spr_u2523__u2020_/* $VF was: spr┣† */(long i) {
      byte[] abyte1 = new byte[8];
      boolean flag = true;
      byte[] abyte = abyte1;
      abyte[0] = (byte)i;
      abyte[1] = (byte)(i >>> 8);
      abyte[2] = (byte)(i >>> 16);
      abyte[3] = (byte)(i >>> 24);
      abyte[4] = (byte)(i >>> 32);
      abyte[5] = (byte)(i >>> 40);
      abyte[6] = (byte)(i >>> 48);
      abyte[7] = (byte)(i >>> 56);
      return abyte;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 3 ^ 4;
      int l1 = 5 << 4 ^ (2 ^ 5) << 1;
      int i2 = 4 << 3 ^ 3;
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

   public static int spr_u251D__u2020_/* $VF was: spr┝† */(byte[] abyte, int i) {
      return abyte[i] & 0xFF | (abyte[++i] & 0xFF) << 8 | (abyte[++i] & 0xFF) << 16 | (abyte[++i] & 0xFF) << 24;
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

   public static void spr_u2534__u2020_/* $VF was: spr┴† */(int i, byte[] abyte, int j) {
      int j1 = j;
      byte b0 = (byte)i;
      j++;
      abyte[j1] = b0;
      int i1 = j;
      j1 = i >>> 8;
      j++;
      abyte[i1] = (byte)j1;
      int l = j;
      i1 = i >>> 16;
      j++;
      abyte[l] = (byte)i1;
      int k = j;
      l = i >>> 24;
      j++;
      abyte[k] = (byte)l;
   }

   public static void spr_u250B__u2020_/* $VF was: spr┋† */(long i, byte[] abyte, int j) {
      int k3 = j;
      byte b0 = (byte)i;
      j++;
      abyte[k3] = b0;
      int j3 = j;
      long l1 = i >>> 8;
      j++;
      abyte[j3] = (byte)l1;
      int i3 = j;
      long k1 = i >>> 16;
      j++;
      abyte[i3] = (byte)k1;
      int l2 = j;
      long j1 = i >>> 24;
      j++;
      abyte[l2] = (byte)j1;
      int k2 = j;
      long i1 = i >>> 32;
      j++;
      abyte[k2] = (byte)i1;
      int j2 = j;
      long l = i >>> 40;
      j++;
      abyte[j2] = (byte)l;
      int i2 = j;
      long k = i >>> 48;
      j++;
      abyte[i2] = (byte)k;
      abyte[j] = (byte)(i >>> 56);
   }

   public static void spr_u2594__u2021_/* $VF was: spr▔‡ */(int i, byte[] abyte, int j, int k) {
      int l;
      for (int i1 = l = k - 1; i1 >= 0; i1 = l) {
         int j1 = j + l;
         byte b0 = (byte)(i >>> 8 * l);
         l--;
         abyte[j1] = b0;
      }
   }

   public static int spr_u257E__u2021_/* $VF was: spr╾‡ */(byte[] abyte, int i, int j) {
      int k = 0;

      int l;
      for (int i1 = l = j - 1; i1 >= 0; i1 = l) {
         int j1 = abyte[i + l] & 255;
         int k1 = 8 * l;
         l--;
         k |= j1 << k1;
      }

      return k;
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
}
