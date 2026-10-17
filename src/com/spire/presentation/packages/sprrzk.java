package com.spire.presentation.packages;

public abstract class sprrzk {
   public static final int spr_u2020_ = 4;
   private static final int spr_u2026_ = -520093696;
   private static final long spr_u203C_ = -2233785415175766016L;
   public static final int spr_u201D_ = 16;
   public static final int spr_u2031_ = 2;

   public static void spr_u258E__uFE3B_/* $VF was: spr▎︻ */(int[] aint, int[] aint1) {
      int i = aint[0];
      int j = aint[1];
      int k = aint[2];
      int l;
      int i1 = (l = aint[3]) << 31 >> 31;
      aint1[0] = i >>> 1 ^ i1 & -520093696;
      aint1[1] = j >>> 1 | i << 31;
      aint1[2] = k >>> 1 | j << 31;
      aint1[3] = l >>> 1 | k << 31;
   }

   public static void spr_u215D__u2447_/* $VF was: spr⅝⑇ */(byte[] abyte, byte[] abyte1) {
      int i;
      for (int j = i = 0; j < 16; j = i) {
         int k = i;
         byte b0 = abyte[i];
         i++;
         abyte1[k] = b0;
      }
   }

   public static byte[] spr_u222E__uFE3C_/* $VF was: spr∮︼ */(int[] aint) {
      byte[] abyte1 = new byte[16];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprpxe.spr_u2592__u222C_/* $VF was: spr▒∬ */(aint, 0, 4, abyte, 0);
      return abyte1;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 5 << 1;
      int l1 = (2 ^ 5) << 4 ^ 1 << 1;
      int i2 = (2 ^ 5) << 4 ^ 1 << 1;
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

   public static void spr_u2534__uFE3C_/* $VF was: spr┴︼ */(int[] aint, int[] aint1, int[] aint2) {
      aint2[0] = aint[0] ^ aint1[0];
      aint2[1] = aint[1] ^ aint1[1];
      aint2[2] = aint[2] ^ aint1[2];
      aint2[3] = aint[3] ^ aint1[3];
   }

   public static void spr_u203B__u2449_/* $VF was: spr※⑉ */(byte[] abyte, int i, byte[] abyte1, int j, int k) {
      while (--k >= 0) {
         abyte[i + k] = (byte)(abyte[i + k] ^ abyte1[j + k]);
      }
   }

   public static int spr_u2447__u201D_/* $VF was: spr⑇” */(int[] aint, int[] aint1) {
      int i = 0;
      int j;
      return ((j = (i = 0 | aint[0] ^ aint1[0]) | aint[1] ^ aint1[1] | aint[2] ^ aint1[2] | aint[3] ^ aint1[3]) >>> 1 | j & 1) - 1 >> 31;
   }

   public static long[] spr_u25A7__uFE3C_/* $VF was: spr▧︼ */() {
      long[] along = new long[2];
      boolean flag = true;
      along[0] = Long.MIN_VALUE;
      return along;
   }

   public static void spr_u2020__uFE3C_/* $VF was: spr†︼ */(int[] aint, int[] aint1) {
      int i = aint[0];
      int j = aint[1];
      int k = aint[2];
      int l;
      int i1 = (l = aint[3]) << 24;
      aint1[0] = i >>> 8 ^ i1 ^ i1 >>> 1 ^ i1 >>> 2 ^ i1 >>> 7;
      aint1[1] = j >>> 8 | i << 24;
      aint1[2] = k >>> 8 | j << 24;
      aint1[3] = l >>> 8 | k << 24;
   }

   public static void spr_u2589__uFE3B_/* $VF was: spr▉︻ */(int[] aint, byte[] abyte) {
      sprpxe.spr_u2592__u222C_/* $VF was: spr▒∬ */(aint, 0, 4, abyte, 0);
   }

   public static void spr_u2247__u2447_/* $VF was: spr≇⑇ */(long[] along, long[] along1) {
      long i = along[0];
      long j;
      long k = (j = along[1]) << 63 >> 63;
      along1[0] = i >>> 1 ^ k & -2233785415175766016L;
      along1[1] = j >>> 1 | i << 63;
   }

   public static long[] spr_u2553__uFE3B_/* $VF was: spr╓︻ */(byte[] abyte) {
      long[] along1 = new long[2];
      boolean flag = true;
      long[] along = along1;
      sprpxe.spr_u2159__u222C_/* $VF was: spr⅙∬ */(abyte, 0, along, 0, 2);
      return along;
   }

   public static byte spr_u2520__u201D_/* $VF was: spr┠” */(byte[] abyte, byte[] abyte1) {
      int i = 0;

      int j;
      for (int k = j = 0; k < 16; k = j) {
         byte b0 = abyte[j];
         byte b1 = abyte1[j];
         j++;
         i |= b0 ^ b1;
      }

      return (byte)((i >>> 1 | i & 1) - 1 >> 31);
   }

   public static void spr_u2109__u2446_/* $VF was: spr℉⑆ */(long[] along, long[] along1) {
      long i = along[0];
      long j;
      long k = (j = along[1]) << 60;
      along1[0] = i >>> 4 ^ k ^ k >>> 1 ^ k >>> 2 ^ k >>> 7;
      along1[1] = j >>> 4 | i << 60;
   }

   public static void spr_u215B__u2447_/* $VF was: spr⅛⑇ */(long[] along) {
      long i = along[0];
      long j;
      long k = (j = along[1]) << 48;
      along[0] = i >>> 16 ^ k ^ k >>> 1 ^ k >>> 2 ^ k >>> 7;
      along[1] = j >>> 16 | i << 48;
   }

   public static void spr_u25D1__uFE3C_/* $VF was: spr◑︼ */(byte[] abyte, int[] aint) {
      sprpxe.spr_u257B__u222C_/* $VF was: spr╻∬ */(abyte, 0, aint, 0, 4);
   }

   public static void spr_u2042__uFE3C_/* $VF was: spr⁂︼ */(long[] along, long[] along1) {
      along[0] ^= along1[0];
      along[1] ^= along1[1];
   }

   public static void spr_u2522__uFE3C_/* $VF was: spr┢︼ */(int[] aint) {
      int i = aint[0];
      int j = aint[1];
      int k = aint[2];
      int l;
      int i1 = (l = aint[3]) << 24;
      aint[0] = i >>> 8 ^ i1 ^ i1 >>> 1 ^ i1 >>> 2 ^ i1 >>> 7;
      aint[1] = j >>> 8 | i << 24;
      aint[2] = k >>> 8 | j << 24;
      aint[3] = l >>> 8 | k << 24;
   }

   public static void spr_u254B__uFE3C_/* $VF was: spr╋︼ */(long[] along, byte[] abyte) {
      sprpxe.spr_u2046__u222D_/* $VF was: spr⁆∭ */(along, 0, 2, abyte, 0);
   }

   public static void spr_u00AC__u06E9_/* $VF was: spr¬۩ */(byte[] abyte, byte[] abyte1, int i, int j) {
      while (--j >= 0) {
         abyte[j] ^= abyte1[i + j];
      }
   }

   public static byte[] spr_u2122__uFE3C_/* $VF was: spr™︼ */() {
      byte[] abyte = new byte[16];
      boolean flag = true;
      abyte[0] = -128;
      return abyte;
   }

   public static void spr_u2525__u2447_/* $VF was: spr┥⑇ */(long[] along, long[] along1) {
      long i = along[0];
      long j = along[1];
      long k = i >> 63;
      i ^= k & -2233785415175766016L;
      along1[0] = i << 1 | j >>> 63;
      along1[1] = j << 1 | -k;
   }

   public static long[] spr_u2556__u2447_/* $VF was: spr╖⑇ */() {
      long[] along = new long[2];
      boolean flag = true;
      along[0] = 4611686018427387904L;
      return along;
   }

   public static void spr_u25A0__uFE3B_/* $VF was: spr■︻ */(byte[] abyte, byte[] abyte1) {
      long[] along = spr_u2553__uFE3B_/* $VF was: spr╓︻ */(abyte);
      long[] along1 = spr_u2553__uFE3B_/* $VF was: spr╓︻ */(abyte1);
      spr_u2578__uFE3B_/* $VF was: spr╸︻ */(along, along1);
      spr_u254B__uFE3C_/* $VF was: spr╋︼ */(along, abyte);
   }

   public static void spr_u2589__uFE3C_/* $VF was: spr▉︼ */(int[] aint) {
      int i = aint[0];
      int j = aint[1];
      int k = aint[2];
      int l;
      int i1 = (l = aint[3]) << 31 >> 31;
      aint[0] = i >>> 1 ^ i1 & -520093696;
      aint[1] = j >>> 1 | i << 31;
      aint[2] = k >>> 1 | j << 31;
      aint[3] = l >>> 1 | k << 31;
   }

   public static void spr_u2440__uFE3C_/* $VF was: spr⑀︼ */(byte[] abyte, long[] along) {
      sprpxe.spr_u2159__u222C_/* $VF was: spr⅙∬ */(abyte, 0, along, 0, 2);
   }

   public static byte[] spr_uFE3B__uFE3C_/* $VF was: spr︻︼ */(long[] along) {
      byte[] abyte1 = new byte[16];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprpxe.spr_u2046__u222D_/* $VF was: spr⁆∭ */(along, 0, 2, abyte, 0);
      return abyte1;
   }

   public static void spr_u2122__u06E9_/* $VF was: spr™۩ */(long[] along, long[] along1, long[] along2) {
      along2[0] = along[0] ^ along1[0];
      along2[1] = along[1] ^ along1[1];
   }

   public static long spr_u250D__u201D_/* $VF was: spr┍” */(long[] along, long[] along1) {
      long i = 0L;
      long j;
      return ((j = (i = 0L | along[0] ^ along1[0]) | along[1] ^ along1[1]) >>> 1 | j & 1L) - 1L >> 63;
   }

   public static void spr_u2531__u2447_/* $VF was: spr┱⑇ */(long[] along, long[] along1) {
      long i = along[0];
      long j;
      long k = (j = along[1]) << 57;
      along1[0] = i >>> 7 ^ k ^ k >>> 1 ^ k >>> 2 ^ k >>> 7;
      along1[1] = j >>> 7 | i << 57;
   }

   public static void spr_u25A7__u2327_/* $VF was: spr▧⌧ */(long[] along, long[] along1) {
      long[] along3 = new long[4];
      boolean flag = true;
      long[] along2 = along3;
      sprxlh.spr_uFE3B__u233B_/* $VF was: spr︻⌻ */(along[0], along2, 0);
      sprxlh.spr_uFE3B__u233B_/* $VF was: spr︻⌻ */(along[1], along2, 2);
      long i = along2[0];
      long j = along2[1];
      long k = along2[2];
      long l = along2[3];
      j ^= l ^ l >>> 1 ^ l >>> 2 ^ l >>> 7;
      k ^= l << 63 ^ l << 62 ^ l << 57;
      i ^= k ^ k >>> 1 ^ k >>> 2 ^ k >>> 7;
      j ^= k << 63 ^ k << 62 ^ k << 57;
      along1[0] = i;
      along1[1] = j;
   }

   public static void spr_u2018__u2449_/* $VF was: spr‘⑉ */(byte[] abyte, byte[] abyte1, int i) {
      int j = 0;

      do {
         int j1 = j;
         byte b3 = (byte)(abyte[j] ^ abyte1[i + j]);
         j++;
         abyte[j1] = b3;
         int i1 = j;
         byte b2 = (byte)(abyte[j] ^ abyte1[i + j]);
         j++;
         abyte[i1] = b2;
         int l = j;
         byte b1 = (byte)(abyte[j] ^ abyte1[i + j]);
         j++;
         abyte[l] = b1;
         int k = j;
         byte b0 = (byte)(abyte[j] ^ abyte1[i + j]);
         j++;
         abyte[k] = b0;
      } while (j < 16);
   }

   public static int[] spr_u2327__uFE3C_/* $VF was: spr⌧︼ */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = Integer.MIN_VALUE;
      return aint;
   }

   public static void spr_u258C__u2447_/* $VF was: spr▌⑇ */(long[] along, long[] along1) {
      long i = along[0];
      long j;
      long k = (j = along[1]) << 61;
      along1[0] = i >>> 3 ^ k ^ k >>> 1 ^ k >>> 2 ^ k >>> 7;
      along1[1] = j >>> 3 | i << 61;
   }

   public static void spr_u2243__u2447_/* $VF was: spr≃⑇ */(long[] along, long[] along1) {
      long i = along[0];
      long j;
      long k = (j = along[1]) << 56;
      along1[0] = i >>> 8 ^ k ^ k >>> 1 ^ k >>> 2 ^ k >>> 7;
      along1[1] = j >>> 8 | i << 56;
   }

   public static void spr_u25D1__u2046_/* $VF was: spr◑⁆ */(byte[] abyte, byte[] abyte1) {
      int i = 0;

      do {
         int i1 = i;
         byte b3 = (byte)(abyte[i] ^ abyte1[i]);
         i++;
         abyte[i1] = b3;
         int l = i;
         byte b2 = (byte)(abyte[i] ^ abyte1[i]);
         i++;
         abyte[l] = b2;
         int k = i;
         byte b1 = (byte)(abyte[i] ^ abyte1[i]);
         i++;
         abyte[k] = b1;
         int j = i;
         byte b0 = (byte)(abyte[i] ^ abyte1[i]);
         i++;
         abyte[j] = b0;
      } while (i < 16);
   }

   public static void spr_u257A__uFE3C_/* $VF was: spr╺︼ */(int[] aint, int[] aint1) {
      aint[0] ^= aint1[0];
      aint[1] ^= aint1[1];
      aint[2] ^= aint1[2];
      aint[3] ^= aint1[3];
   }

   public static void spr_u3020__u2446_/* $VF was: spr〠⑆ */(long[] along) {
      long i = along[0];
      long j;
      long k = (j = along[1]) << 56;
      along[0] = i >>> 8 ^ k ^ k >>> 1 ^ k >>> 2 ^ k >>> 7;
      along[1] = j >>> 8 | i << 56;
   }

   public static void spr_u3004__u2021_/* $VF was: spr〄‡ */(int[] aint, int[] aint1) {
      int i = aint1[0];
      int j = aint1[1];
      int k = aint1[2];
      int l = aint1[3];
      int i1 = 0;
      int j1 = 0;
      int k1 = 0;
      int l1 = 0;

      int i2;
      for (int j3 = i2 = 0; j3 < 4; j3 = ++i2) {
         int j2 = aint[i2];

         int k2;
         for (j3 = k2 = 0; j3 < 32; j3 = k2) {
            int l2 = j2 >> 31;
            j2 <<= 1;
            i1 ^= i & l2;
            j1 ^= j & l2;
            k1 ^= k & l2;
            l1 ^= l & l2;
            int i3 = l << 31 >> 8;
            l = l >>> 1 | k << 31;
            k = k >>> 1 | j << 31;
            j = j >>> 1 | i << 31;
            j3 = i >>> 1;
            k2++;
            i = j3 ^ i3 & -520093696;
         }
      }

      aint[0] = i1;
      aint[1] = j1;
      aint[2] = k1;
      aint[3] = l1;
   }

   public static void spr_u2555__u2447_/* $VF was: spr╕⑇ */(byte[] abyte, int i, byte[] abyte1, int j, byte[] abyte2, int k) {
      int l = 0;

      do {
         int l1 = k + l;
         byte b3 = (byte)(abyte[i + l] ^ abyte1[j + l]);
         l++;
         abyte2[l1] = b3;
         int k1 = k + l;
         byte b2 = (byte)(abyte[i + l] ^ abyte1[j + l]);
         l++;
         abyte2[k1] = b2;
         int j1 = k + l;
         byte b1 = (byte)(abyte[i + l] ^ abyte1[j + l]);
         l++;
         abyte2[j1] = b1;
         int i1 = k + l;
         byte b0 = (byte)(abyte[i + l] ^ abyte1[j + l]);
         l++;
         abyte2[i1] = b0;
      } while (l < 16);
   }

   public static void spr_u21AE__u2449_/* $VF was: spr↮⑉ */(byte[] abyte, long[] along) {
      long i = sprpxe.spr_u251B__u2021_/* $VF was: spr┛‡ */(abyte, 0);
      long j = sprpxe.spr_u251B__u2021_/* $VF was: spr┛‡ */(abyte, 8);
      long k = along[0];
      long l = along[1];
      long i1 = sprtwe.spr_u2444__u222D_/* $VF was: spr⑄∭ */(i);
      long j1 = sprtwe.spr_u2444__u222D_/* $VF was: spr⑄∭ */(j);
      long k1 = sprtwe.spr_u2444__u222D_/* $VF was: spr⑄∭ */(k);
      long l1 = sprtwe.spr_u2444__u222D_/* $VF was: spr⑄∭ */(l);
      long i2 = sprtwe.spr_u2444__u222D_/* $VF was: spr⑄∭ */(spr_u2157__u2446_/* $VF was: spr⅗⑆ */(i1, k1));
      long j2 = spr_u2157__u2446_/* $VF was: spr⅗⑆ */(i, k) << 1;
      long k2 = sprtwe.spr_u2444__u222D_/* $VF was: spr⑄∭ */(spr_u2157__u2446_/* $VF was: spr⅗⑆ */(j1, l1));
      long l2 = spr_u2157__u2446_/* $VF was: spr⅗⑆ */(j, l) << 1;
      long i3 = sprtwe.spr_u2444__u222D_/* $VF was: spr⑄∭ */(spr_u2157__u2446_/* $VF was: spr⅗⑆ */(i1 ^ j1, k1 ^ l1));
      long j3 = spr_u2157__u2446_/* $VF was: spr⅗⑆ */(i ^ j, k ^ l) << 1;
      long k3 = i2;
      long l3 = j2 ^ i2 ^ k2 ^ i3;
      long i4 = k2 ^ j2 ^ l2 ^ j3;
      long j4 = l2;
      l3 ^= j4 ^ j4 >>> 1 ^ j4 >>> 2 ^ j4 >>> 7;
      i4 ^= j4 << 62 ^ j4 << 57;
      k3 ^= i4 ^ i4 >>> 1 ^ i4 >>> 2 ^ i4 >>> 7;
      l3 ^= i4 << 63 ^ i4 << 62 ^ i4 << 57;
      sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(k3, abyte, 0);
      sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(l3, abyte, 8);
   }

   public static int[] spr_u2514__uFE3C_/* $VF was: spr└︼ */(byte[] abyte) {
      int[] aint1 = new int[4];
      boolean flag = true;
      int[] aint = aint1;
      sprpxe.spr_u257B__u222C_/* $VF was: spr╻∬ */(abyte, 0, aint, 0, 4);
      return aint;
   }

   public static void spr_u2242__u203B_/* $VF was: spr≂※ */(int[] aint, int[] aint1) {
      aint1[0] = aint[0];
      aint1[1] = aint[1];
      aint1[2] = aint[2];
      aint1[3] = aint[3];
   }

   public static void spr_u2102__uFE3C_/* $VF was: sprℂ︼ */(byte[] abyte, byte[] abyte1, byte[] abyte2) {
      int i = 0;

      do {
         byte b3 = abyte[i];
         int i1 = i;
         b3 = (byte)(b3 ^ abyte1[i]);
         i++;
         abyte2[i1] = b3;
         byte b2 = abyte[i];
         int l = i;
         b2 = (byte)(b2 ^ abyte1[i]);
         i++;
         abyte2[l] = b2;
         byte b1 = abyte[i];
         int k = i;
         b1 = (byte)(b1 ^ abyte1[i]);
         i++;
         abyte2[k] = b1;
         byte b0 = abyte[i];
         int j = i;
         b0 = (byte)(b0 ^ abyte1[i]);
         i++;
         abyte2[j] = b0;
      } while (i < 16);
   }

   public static void spr_u2046__u2326_/* $VF was: spr⁆⌦ */(long[] along, long[] along1) {
      along1[0] = along[0];
      along1[1] = along[1];
   }

   public static void spr_u2156__u2446_/* $VF was: spr⅖⑆ */(long[] along) {
      long i = along[0];
      long j;
      long k = (j = along[1]) << 63 >> 63;
      along[0] = i >>> 1 ^ k & -2233785415175766016L;
      along[1] = j >>> 1 | i << 63;
   }

   public static void spr_u2578__uFE3B_/* $VF was: spr╸︻ */(long[] along, long[] along1) {
      long i = along[0];
      long j = along[1];
      long k = along1[0];
      long l = along1[1];
      long i1 = sprtwe.spr_u2444__u222D_/* $VF was: spr⑄∭ */(i);
      long j1 = sprtwe.spr_u2444__u222D_/* $VF was: spr⑄∭ */(j);
      long k1 = sprtwe.spr_u2444__u222D_/* $VF was: spr⑄∭ */(k);
      long l1 = sprtwe.spr_u2444__u222D_/* $VF was: spr⑄∭ */(l);
      long i2 = sprtwe.spr_u2444__u222D_/* $VF was: spr⑄∭ */(spr_u2157__u2446_/* $VF was: spr⅗⑆ */(i1, k1));
      long j2 = spr_u2157__u2446_/* $VF was: spr⅗⑆ */(i, k) << 1;
      long k2 = sprtwe.spr_u2444__u222D_/* $VF was: spr⑄∭ */(spr_u2157__u2446_/* $VF was: spr⅗⑆ */(j1, l1));
      long l2 = spr_u2157__u2446_/* $VF was: spr⅗⑆ */(j, l) << 1;
      long i3 = sprtwe.spr_u2444__u222D_/* $VF was: spr⑄∭ */(spr_u2157__u2446_/* $VF was: spr⅗⑆ */(i1 ^ j1, k1 ^ l1));
      long j3 = spr_u2157__u2446_/* $VF was: spr⅗⑆ */(i ^ j, k ^ l) << 1;
      long k3 = i2;
      long l3 = j2 ^ i2 ^ k2 ^ i3;
      long i4 = k2 ^ j2 ^ l2 ^ j3;
      long j4 = l2;
      l3 ^= j4 ^ j4 >>> 1 ^ j4 >>> 2 ^ j4 >>> 7;
      i4 ^= j4 << 62 ^ j4 << 57;
      k3 ^= i4 ^ i4 >>> 1 ^ i4 >>> 2 ^ i4 >>> 7;
      l3 ^= i4 << 63 ^ i4 << 62 ^ i4 << 57;
      along[0] = k3;
      along[1] = l3;
   }

   private static long spr_u2157__u2446_(long arg0, long arg1) {
      long var4 = arg0 & 1229782938247303441L;
      long var6 = arg0 & 2459565876494606882L;
      long var8 = arg0 & 4919131752989213764L;
      long var10 = arg0 & -8608480567731124088L;
      long var12 = arg1 & 1229782938247303441L;
      long var14 = arg1 & 2459565876494606882L;
      long var16 = arg1 & 4919131752989213764L;
      long var18 = arg1 & -8608480567731124088L;
      long var20 = var4 * var12 ^ var6 * var18 ^ var8 * var16 ^ var10 * var14;
      long var22 = var4 * var14 ^ var6 * var12 ^ var8 * var18 ^ var10 * var16;
      long var24 = var4 * var16 ^ var6 * var14 ^ var8 * var12 ^ var10 * var18;
      long var26 = var4 * var18 ^ var6 * var16 ^ var8 * var14 ^ var10 * var12;
      var20 &= 1229782938247303441L;
      var22 &= 2459565876494606882L;
      var24 &= 4919131752989213764L;
      var26 &= -8608480567731124088L;
      return var20 | var22 | var24 | var26;
   }
}
