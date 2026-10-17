package com.spire.presentation.packages;

/** @deprecated */
public abstract class sprchk {
   public static byte[] spr_u2046__u2021_/* $VF was: spr⁆‡ */(int i) {
      byte[] abyte1 = new byte[4];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u2503__u2021_/* $VF was: spr┃‡ */(i, abyte, 0);
      return abyte;
   }

   public static int spr_u2503__u201D_/* $VF was: spr┃” */(byte[] abyte, int i) {
      return abyte[i] & 0xFF | (abyte[++i] & 0xFF) << 8 | (abyte[++i] & 0xFF) << 16 | abyte[++i] << 24;
   }

   public static long spr_u253E__u201D_/* $VF was: spr┾” */(byte[] abyte, int i) {
      int j = spr_u2503__u201D_/* $VF was: spr┃” */(abyte, i);
      return (spr_u2503__u201D_/* $VF was: spr┃” */(abyte, i + 4) & 4294967295L) << 32 | j & 4294967295L;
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

   public static void spr_u2531__u201D_/* $VF was: spr┱” */(byte[] abyte, int i, int[] aint) {
      int j;
      for (int k = j = 0; k < aint.length; k = ++j) {
         int l = spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, i);
         i += 4;
         aint[j] = l;
      }
   }

   public static byte[] spr_u2512__u201D_/* $VF was: spr┒” */(long[] along) {
      byte[] abyte1 = new byte[8 * along.length];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u222F__u2021_/* $VF was: spr∯‡ */(along, abyte, 0);
      return abyte;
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

   public static byte[] spr_u2512__u2021_/* $VF was: spr┒‡ */(int i) {
      byte[] abyte1 = new byte[4];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u2581__u201D_/* $VF was: spr▁” */(i, abyte, 0);
      return abyte;
   }

   public static void spr_u233E__u2021_/* $VF was: spr⌾‡ */(long i, byte[] abyte, int j) {
      spr_u2581__u201D_/* $VF was: spr▁” */((int)(i & 4294967295L), abyte, j);
      spr_u2581__u201D_/* $VF was: spr▁” */((int)(i >>> 32), abyte, j + 4);
   }

   public static int spr_u246B__u201D_/* $VF was: spr⑫” */(byte[] abyte, int i) {
      return abyte[i] << 24 | (abyte[++i] & 0xFF) << 16 | (abyte[++i] & 0xFF) << 8 | abyte[++i] & 0xFF;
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

   public static byte[] spr_u201C__u2021_/* $VF was: spr“‡ */(long i) {
      byte[] abyte1 = new byte[8];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u232B__u201D_/* $VF was: spr⌫” */(i, abyte, 0);
      return abyte;
   }

   public static byte[] spr_u2501__u201D_/* $VF was: spr━” */(long[] along) {
      byte[] abyte1 = new byte[8 * along.length];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u2156__u201D_/* $VF was: spr⅖” */(along, abyte, 0);
      return abyte;
   }

   public static long spr_u251B__u2021_/* $VF was: spr┛‡ */(byte[] abyte, int i) {
      int j = spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, i);
      int k = spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, i + 4);
      return (j & 4294967295L) << 32 | k & 4294967295L;
   }

   public static void spr_u21A0__u201D_/* $VF was: spr↠” */(byte[] abyte, int i, long[] along) {
      int j;
      for (int k = j = 0; k < along.length; k = ++j) {
         long l = spr_u251B__u2021_/* $VF was: spr┛‡ */(abyte, i);
         i += 8;
         along[j] = l;
      }
   }

   public static byte[] spr_u258B__u201D_/* $VF was: spr▋” */(int[] aint) {
      byte[] abyte1 = new byte[4 * aint.length];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u3020__u201D_/* $VF was: spr〠” */(aint, abyte, 0);
      return abyte;
   }

   public static byte[] spr_u2155__u201D_/* $VF was: spr⅕” */(long i) {
      byte[] abyte1 = new byte[8];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u233E__u2021_/* $VF was: spr⌾‡ */(i, abyte, 0);
      return abyte;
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

   public static void spr_uFE34__u2021_/* $VF was: spr︴‡ */(byte[] abyte, int i, int[] aint) {
      int j;
      for (int k = j = 0; k < aint.length; k = ++j) {
         int l = spr_u2503__u201D_/* $VF was: spr┃” */(abyte, i);
         i += 4;
         aint[j] = l;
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

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 << 3 ^ 4;
      int l1 = (3 ^ 5) << 4;
      int i2 = (3 ^ 5) << 4 ^ 3 << 1;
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

   public static void spr_u232B__u201D_/* $VF was: spr⌫” */(long i, byte[] abyte, int j) {
      spr_u2503__u2021_/* $VF was: spr┃‡ */((int)(i >>> 32), abyte, j);
      spr_u2503__u2021_/* $VF was: spr┃‡ */((int)(i & 4294967295L), abyte, j + 4);
   }

   public static byte[] spr_u2551__u201D_/* $VF was: spr║” */(int[] aint) {
      byte[] abyte1 = new byte[4 * aint.length];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u2440__u201D_/* $VF was: spr⑀” */(aint, abyte, 0);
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
}
