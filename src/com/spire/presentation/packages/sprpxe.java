package com.spire.presentation.packages;

public abstract class sprpxe {
   public static byte[] spr_u2551__u201D_/* $VF was: spr║” */(int[] aint) {
      byte[] abyte1 = new byte[4 * aint.length];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u2440__u201D_/* $VF was: spr⑀” */(aint, abyte, 0);
      return abyte;
   }

   public static void spr_u2503__u2021_/* $VF was: spr┃‡ */(int i, byte[] abyte, int j) {
      int i1 = j;
      byte b2 = (byte)(i >>> 24);
      j++;
      abyte[i1] = b2;
      int l = j;
      byte b1 = (byte)(i >>> 16);
      j++;
      abyte[l] = b1;
      int k = j;
      byte b0 = (byte)(i >>> 8);
      j++;
      abyte[k] = b0;
      abyte[j] = (byte)i;
   }

   public static void spr_u257B__u222C_/* $VF was: spr╻∬ */(byte[] abyte, int i, int[] aint, int j, int k) {
      int l;
      for (int i1 = l = 0; i1 < k; i1 = ++l) {
         int j1 = j + l;
         int k1 = spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, i);
         i += 4;
         aint[j1] = k1;
      }
   }

   public static byte[] spr_u201C__u2021_/* $VF was: spr“‡ */(long i) {
      byte[] abyte1 = new byte[8];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u232B__u201D_/* $VF was: spr⌫” */(i, abyte, 0);
      return abyte;
   }

   public static byte[] spr_u2155__u201D_/* $VF was: spr⅕” */(long i) {
      byte[] abyte1 = new byte[8];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u233E__u2021_/* $VF was: spr⌾‡ */(i, abyte, 0);
      return abyte;
   }

   public static void spr_u2476__u222C_/* $VF was: spr⑶∬ */(long i, byte[] abyte, int j, int k) {
      byte b0 = 56;
      int i1 = 1;
      abyte[j] = (byte)(i >>> b0);

      for (int l = 1; i1 < k; i1 = l) {
         b0 -= 8;
         int j1 = j + l;
         byte b1 = (byte)(i >>> b0);
         l++;
         abyte[j1] = b1;
      }
   }

   public static int[] spr_u2327__u222C_/* $VF was: spr⌧∬ */(byte[] abyte, int i, int j) {
      int[] aint1 = new int[j];
      int i1 = 1;
      int[] aint = aint1;

      int k;
      for (int l = k = 0; l < aint.length; l = ++k) {
         i1 = spr_u2503__u201D_/* $VF was: spr┃” */(abyte, i);
         i += 4;
         aint[k] = i1;
      }

      return aint;
   }

   public static void spr_uFE34__u2021_/* $VF was: spr︴‡ */(byte[] abyte, int i, int[] aint) {
      int j;
      for (int k = j = 0; k < aint.length; k = ++j) {
         int l = spr_u2503__u201D_/* $VF was: spr┃” */(abyte, i);
         i += 4;
         aint[j] = l;
      }
   }

   public static int spr_u2579__u222C_/* $VF was: spr╹∬ */(byte[] abyte, int i, int j) {
      int k = abyte[i] & 255;
      byte b0 = 0;

      int l;
      for (int i1 = l = 1; i1 < j; i1 = l) {
         b0 += 8;
         int j1 = abyte[i + l] & 255;
         l++;
         k |= j1 << b0;
      }

      return k;
   }

   public static byte[] spr_u2501__u201D_/* $VF was: spr━” */(long[] along) {
      byte[] abyte1 = new byte[8 * along.length];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u2156__u201D_/* $VF was: spr⅖” */(along, abyte, 0);
      return abyte;
   }

   public static byte[] spr_u2023__u222D_/* $VF was: spr‣∭ */(short i) {
      byte[] abyte1 = new byte[2];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u2514__u222C_/* $VF was: spr└∬ */((short)i, abyte, 0);
      return abyte;
   }

   public static long spr_u253E__u201D_/* $VF was: spr┾” */(byte[] abyte, int i) {
      int j = spr_u2503__u201D_/* $VF was: spr┃” */(abyte, i);
      return (spr_u2503__u201D_/* $VF was: spr┃” */(abyte, i + 4) & 4294967295L) << 32 | j & 4294967295L;
   }

   public static void spr_u2592__u222C_/* $VF was: spr▒∬ */(int[] aint, int i, int j, byte[] abyte, int k) {
      int l;
      int i1 = l = 0;

      while (i1 < j) {
         spr_u2503__u2021_/* $VF was: spr┃‡ */(aint[i + l], abyte, k);
         i1 = ++l;
         k += 4;
      }
   }

   public static byte[] spr_u2046__u2021_/* $VF was: spr⁆‡ */(int i) {
      byte[] abyte1 = new byte[4];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u2503__u2021_/* $VF was: spr┃‡ */(i, abyte, 0);
      return abyte;
   }

   public static void spr_u2046__u222D_/* $VF was: spr⁆∭ */(long[] along, int i, int j, byte[] abyte, int k) {
      int l;
      int i1 = l = 0;

      while (i1 < j) {
         spr_u232B__u201D_/* $VF was: spr⌫” */(along[i + l], abyte, k);
         i1 = ++l;
         k += 8;
      }
   }

   public static void spr_u232B__u201D_/* $VF was: spr⌫” */(long i, byte[] abyte, int j) {
      spr_u2503__u2021_/* $VF was: spr┃‡ */((int)(i >>> 32), abyte, j);
      spr_u2503__u2021_/* $VF was: spr┃‡ */((int)(i & 4294967295L), abyte, j + 4);
   }

   public static void spr_u222F__u2021_/* $VF was: spr∯‡ */(long[] along, byte[] abyte, int i) {
      int j;
      int k = j = 0;

      while (k < along.length) {
         spr_u233E__u2021_/* $VF was: spr⌾‡ */(along[j], abyte, i);
         k = ++j;
         i += 8;
      }
   }

   public static void spr_u258C__u222C_/* $VF was: spr▌∬ */(int[] aint, int i, int j, byte[] abyte, int k) {
      int l;
      int i1 = l = 0;

      while (i1 < j) {
         spr_u2581__u201D_/* $VF was: spr▁” */(aint[i + l], abyte, k);
         i1 = ++l;
         k += 4;
      }
   }

   public static short spr_u222E__u222D_/* $VF was: spr∮∭ */(byte[] abyte, int i) {
      return (short)((abyte[i] & 255) << 8 | abyte[++i] & 0xFF);
   }

   public static void spr_u2581__u201D_/* $VF was: spr▁” */(int i, byte[] abyte, int j) {
      int i1 = j;
      byte b2 = (byte)i;
      j++;
      abyte[i1] = b2;
      int l = j;
      byte b1 = (byte)(i >>> 8);
      j++;
      abyte[l] = b1;
      int k = j;
      byte b0 = (byte)(i >>> 16);
      j++;
      abyte[k] = b0;
      abyte[j] = (byte)(i >>> 24);
   }

   public static void spr_u2156__u201D_/* $VF was: spr⅖” */(long[] along, byte[] abyte, int i) {
      int j;
      int k = j = 0;

      while (k < along.length) {
         spr_u232B__u201D_/* $VF was: spr⌫” */(along[j], abyte, i);
         k = ++j;
         i += 8;
      }
   }

   public static void spr_u2543__u222C_/* $VF was: spr╃∬ */(byte[] abyte, int i, long[] along, int j, int k) {
      int l;
      for (int i1 = l = 0; i1 < k; i1 = ++l) {
         int j1 = j + l;
         long k1 = spr_u253E__u201D_/* $VF was: spr┾” */(abyte, i);
         i += 8;
         along[j1] = k1;
      }
   }

   public static void spr_u3020__u201D_/* $VF was: spr〠” */(int[] aint, byte[] abyte, int i) {
      int j;
      int k = j = 0;

      while (k < aint.length) {
         spr_u2503__u2021_/* $VF was: spr┃‡ */(aint[j], abyte, i);
         k = ++j;
         i += 4;
      }
   }

   public static void spr_u2514__u222C_/* $VF was: spr└∬ */(short i, byte[] abyte, int j) {
      int k = j;
      byte b0 = (byte)i;
      j++;
      abyte[k] = b0;
      abyte[j] = (byte)(i >>> 8);
   }

   public static int spr_u201D__u222D_/* $VF was: spr”∭ */(byte[] abyte, int i, int j) {
      return spr_u2579__u222C_/* $VF was: spr╹∬ */(abyte, i, j) << (4 - j << 3);
   }

   public static void spr_u2159__u222C_/* $VF was: spr⅙∬ */(byte[] abyte, int i, long[] along, int j, int k) {
      int l;
      for (int i1 = l = 0; i1 < k; i1 = ++l) {
         int j1 = j + l;
         long k1 = spr_u251B__u2021_/* $VF was: spr┛‡ */(abyte, i);
         i += 8;
         along[j1] = k1;
      }
   }

   public static void spr_u322D__u20DF__u201D_/* $VF was: spr㈭⃟” */(byte[] abyte, int i, int[] aint, int j, int k) {
      int l;
      for (int i1 = l = 0; i1 < k; i1 = ++l) {
         int j1 = j + l;
         int k1 = spr_u2503__u201D_/* $VF was: spr┃” */(abyte, i);
         i += 4;
         aint[j1] = k1;
      }
   }

   public static void spr_u21A0__u201D_/* $VF was: spr↠” */(byte[] abyte, int i, long[] along) {
      int j;
      for (int k = j = 0; k < along.length; k = ++j) {
         long l = spr_u251B__u2021_/* $VF was: spr┛‡ */(abyte, i);
         i += 8;
         along[j] = l;
      }
   }

   public static long spr_u25CF__u222C_/* $VF was: spr●∬ */(byte[] abyte, int i, int j) {
      return spr_u2022__u222C_/* $VF was: spr•∬ */(abyte, i, j) << (8 - j << 3);
   }

   public static int spr_u2503__u201D_/* $VF was: spr┃” */(byte[] abyte, int i) {
      return abyte[i] & 0xFF | (abyte[++i] & 0xFF) << 8 | (abyte[++i] & 0xFF) << 16 | abyte[++i] << 24;
   }

   public static byte[] spr_u215A__u222C_/* $VF was: spr⅚∬ */(short i) {
      byte[] abyte1 = new byte[2];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u2030__u222D_/* $VF was: spr‰∭ */((short)i, abyte, 0);
      return abyte;
   }

   public static byte[] spr_u2512__u201D_/* $VF was: spr┒” */(long[] along) {
      byte[] abyte1 = new byte[8 * along.length];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u222F__u2021_/* $VF was: spr∯‡ */(along, abyte, 0);
      return abyte;
   }

   public static short spr_u253B__u222C_/* $VF was: spr┻∬ */(byte[] abyte, int i) {
      return (short)(abyte[i] & 0xFF | (abyte[++i] & 255) << 8);
   }

   public static byte[] spr_u258B__u201D_/* $VF was: spr▋” */(int[] aint) {
      byte[] abyte1 = new byte[4 * aint.length];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u3020__u201D_/* $VF was: spr〠” */(aint, abyte, 0);
      return abyte;
   }

   public static long spr_u251B__u2021_/* $VF was: spr┛‡ */(byte[] abyte, int i) {
      int j = spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, i);
      int k = spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, i + 4);
      return (j & 4294967295L) << 32 | k & 4294967295L;
   }

   public static void spr_u224B__u222D_/* $VF was: spr≋∭ */(long[] along, int i, int j, byte[] abyte, int k) {
      int l;
      int i1 = l = 0;

      while (i1 < j) {
         spr_u233E__u2021_/* $VF was: spr⌾‡ */(along[i + l], abyte, k);
         i1 = ++l;
         k += 8;
      }
   }

   public static byte[] spr_u2512__u2021_/* $VF was: spr┒‡ */(int i) {
      byte[] abyte1 = new byte[4];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u2581__u201D_/* $VF was: spr▁” */(i, abyte, 0);
      return abyte;
   }

   public static void spr_u2243__u2021_/* $VF was: spr≃‡ */(byte[] abyte, int i, long[] along) {
      int j;
      for (int k = j = 0; k < along.length; k = ++j) {
         long l = spr_u253E__u201D_/* $VF was: spr┾” */(abyte, i);
         i += 8;
         along[j] = l;
      }
   }

   public static long spr_u2022__u222C_/* $VF was: spr•∬ */(byte[] abyte, int i, int j) {
      long k = abyte[i] & 0xFF;

      int l;
      for (int k1 = l = 1; k1 < j; k1 = l) {
         long i1;
         long j1 = i1 = k << 8;
         int l1 = abyte[i + l] & 255;
         l++;
         k = j1 | l1;
      }

      return k;
   }

   public static int spr_u246B__u201D_/* $VF was: spr⑫” */(byte[] abyte, int i) {
      return abyte[i] << 24 | (abyte[++i] & 0xFF) << 16 | (abyte[++i] & 0xFF) << 8 | abyte[++i] & 0xFF;
   }

   /** @deprecated */
   public static void spr_u2476__u06E9_/* $VF was: spr⑶۩ */(long i, byte[] abyte, int j, int k) {
      int l;
      for (int i1 = l = k - 1; i1 >= 0; i1 = l) {
         abyte[l + j] = (byte)(i & 255L);
         l--;
         i >>>= 8;
      }
   }

   public static void spr_u233E__u2021_/* $VF was: spr⌾‡ */(long i, byte[] abyte, int j) {
      spr_u2581__u201D_/* $VF was: spr▁” */((int)(i & 4294967295L), abyte, j);
      spr_u2581__u201D_/* $VF was: spr▁” */((int)(i >>> 32), abyte, j + 4);
   }

   public static void spr_u2030__u222D_/* $VF was: spr‰∭ */(short i, byte[] abyte, int j) {
      int k = j;
      byte b0 = (byte)(i >>> 8);
      j++;
      abyte[k] = b0;
      abyte[j] = (byte)i;
   }

   public static void spr_u2531__u201D_/* $VF was: spr┱” */(byte[] abyte, int i, int[] aint) {
      int j;
      for (int k = j = 0; k < aint.length; k = ++j) {
         int l = spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, i);
         i += 4;
         aint[j] = l;
      }
   }

   public static void spr_u2440__u201D_/* $VF was: spr⑀” */(int[] aint, byte[] abyte, int i) {
      int j;
      int k = j = 0;

      while (k < aint.length) {
         spr_u2581__u201D_/* $VF was: spr▁” */(aint[j], abyte, i);
         k = ++j;
         i += 4;
      }
   }
}
