package com.spire.presentation.packages;

public class spruxf {
   public static int spr_u258A__u2243_/* $VF was: spr▊≃ */(int i) {
      return i & 0xFF;
   }

   public static void spr_u224C__u224B_/* $VF was: spr≌≋ */(long[] along, int[] aint) {
      byte b0;
      for (byte b1 = b0 = 0; b1 != aint.length; b1 = b0) {
         along[b0 / 2] = aint[b0] & 4294967295L;
         int i = b0 / 2;
         long j = along[b0 / 2] | (long)aint[b0 + 1] << 32;
         b0 += 2;
         along[i] = j;
      }
   }

   public static void spr_u252A__u224B_/* $VF was: spr┪≋ */(int[] aint, int i, int[] aint1, int j, int k) {
      System.arraycopy(aint, i, aint1, j, k / 2);
   }

   public static void spr_u2524__u224B_/* $VF was: spr┤≋ */(long[] along, int i, long[] along1, int j, int k, int l) {
      long i1 = Long.MAX_VALUE;
      int j1 = 0;
      if (i < j) {
         if (i % 64 != 0) {
            j1 = 64 - i % 64;
         }

         System.arraycopy(along1, 0, along, 0, k);

         int k1;
         for (int l1 = k1 = 0; l1 < j1; l1 = k1) {
            int i2 = l - 1;
            long j2 = along[l - 1] & i1 >> k1;
            k1++;
            along[i2] = j2;
         }
      } else {
         System.arraycopy(along1, 0, along, 0, (j + 7) / 8);
      }
   }

   public static void spr_u21A0__u224B_/* $VF was: spr↠≋ */(int[] aint, long[] along) {
      int i;
      for (int j = i = 0; j != along.length; j = i) {
         aint[2 * i] = (int)along[i];
         int k = 2 * i + 1;
         int l = (int)(along[i] >> 32);
         i++;
         aint[k] = l;
      }
   }

   public static void spr_u257C__u224B_/* $VF was: spr╼≋ */(byte[] abyte, long[] along) {
      int i = abyte.length / 8;

      int j;
      for (int j1 = j = 0; j1 != i; j1 = j) {
         sprpxe.spr_u233E__u2021_/* $VF was: spr⌾‡ */(along[j], abyte, j++ * 8);
      }

      if (abyte.length % 8 != 0) {
         j = i * 8;
         int k = 0;

         for (int l = j; l < abyte.length; l = j) {
            int k1 = j++;
            long i1 = along[i] >>> k * 8;
            k++;
            abyte[k1] = (byte)i1;
         }
      }
   }

   public static int spr_u2155__u2243_/* $VF was: spr⅕≃ */(int i) {
      return i & 65535;
   }

   public static void spr_uFE3B__u224B_/* $VF was: spr︻≋ */(long[] along, int[] aint) {
      byte b0;
      for (byte b1 = b0 = 0; b1 != aint.length; b1 = b0) {
         along[b0 / 4] = aint[b0] & 65535L;
         along[b0 / 4] = along[b0 / 4] | (long)aint[b0 + 1] << 16;
         along[b0 / 4] = along[b0 / 4] | (long)aint[b0 + 2] << 32;
         int i = b0 / 4;
         long j = along[b0 / 4] | (long)aint[b0 + 3] << 48;
         b0 += 4;
         along[i] = j;
      }
   }

   public static void spr_u2589__u2243_/* $VF was: spr▉≃ */(int[] aint, long i, int j) {
      aint[j + 0] = aint[j + 0] ^ (int)i & 65535;
      aint[j + 1] = aint[j + 1] ^ (int)(i >>> 16) & 65535;
      aint[j + 2] = aint[j + 2] ^ (int)(i >>> 32) & 65535;
      aint[j + 3] = aint[j + 3] ^ (int)(i >>> 48) & 65535;
   }

   public static long spr_u2046__u224B_/* $VF was: spr⁆≋ */(long i, long j) {
      return (1L << (int)(i % j)) - 1L;
   }

   public static void spr_u25D1__u224B_/* $VF was: spr◑≋ */(long[] along, byte[] abyte) {
      byte[] abyte1 = abyte;
      if (abyte.length % 8 != 0) {
         byte[] abyte2 = new byte[(abyte.length + 7) / 8 * 8];
         boolean flag = true;
         abyte1 = abyte2;
         System.arraycopy(abyte, 0, abyte1, 0, abyte.length);
      }

      byte b0 = 0;

      int i;
      for (int j = i = 0; j < along.length; j = ++i) {
         long k = sprpxe.spr_u253E__u201D_/* $VF was: spr┾” */(abyte1, b0);
         b0 += 8;
         along[i] = k;
      }
   }

   public static void spr_u253A__u224B_/* $VF was: spr┺≋ */(int[] aint, byte[] abyte) {
      byte[] abyte1 = abyte;
      if (abyte.length % 2 != 0) {
         byte[] abyte2 = new byte[(abyte.length + 1) / 2 * 2];
         boolean flag = true;
         abyte1 = abyte2;
         System.arraycopy(abyte, 0, abyte1, 0, abyte.length);
      }

      byte b0 = 0;

      int i;
      for (int j = i = 0; j < aint.length; j = ++i) {
         int k = sprpxe.spr_u253B__u222C_/* $VF was: spr┻∬ */(abyte1, b0) & '\uffff';
         b0 += 2;
         aint[i] = k;
      }
   }

   public static int spr_u2591__u224B_/* $VF was: spr░≋ */(int i) {
      return (i + 63) / 64;
   }

   public static int spr_u251C__u224B_/* $VF was: spr├≋ */(int i) {
      return (i + 7) / 8;
   }
}
