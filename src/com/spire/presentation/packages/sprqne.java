package com.spire.presentation.packages;

public class sprqne {
   private static final byte spr_u2023_ = 2;
   private static final byte spr_u2013_ = 1;
   private static final byte spr_uFEFF__u2014_ = 48;
   private static final byte spr_u00AC_ = 9;
   private static final byte[] spr_uFE3B_;
   private static final byte spr_u203B_ = 64;
   private static final byte spr_u00A7_ = 4;
   private static final byte spr_u2046_ = 3;
   private static final byte spr_u2122_ = 8;
   private static final byte spr_u2021_ = -2;
   private static final byte spr_u2022_ = 32;
   private static final byte spr_u00AE_ = 16;
   private static final byte spr_u00A9_ = 0;
   private static final byte spr_u2019_ = 10;
   private static final short[] spr_u00B6_;
   private static final byte spr_u201C_ = 7;
   private static final byte spr_u2018_ = 6;
   private static final byte spr_u2020_ = 80;
   private static final byte spr_u2026_ = -1;
   private static final byte spr_u203C_ = 0;
   private static final byte spr_u201D_ = 96;
   private static final byte spr_u2031_ = 5;

   static {
      short[] ashort = new short[128];
      short short1 = 1;
      spr_u00B6_ = ashort;
      byte[] abyte3 = new byte[112];
      short1 = 1;
      spr_uFE3B_ = abyte3;
      abyte3 = new byte[128];
      short1 = 1;
      byte[] abyte = abyte3;
      spr_u2557__u222C_/* $VF was: spr╗∬ */(abyte, 0, 15, (byte)1);
      spr_u2557__u222C_/* $VF was: spr╗∬ */(abyte, 16, 31, (byte)2);
      spr_u2557__u222C_/* $VF was: spr╗∬ */(abyte, 32, 63, (byte)3);
      spr_u2557__u222C_/* $VF was: spr╗∬ */(abyte, 64, 65, (byte)0);
      spr_u2557__u222C_/* $VF was: spr╗∬ */(abyte, 66, 95, (byte)4);
      spr_u2557__u222C_/* $VF was: spr╗∬ */(abyte, 96, 96, (byte)5);
      spr_u2557__u222C_/* $VF was: spr╗∬ */(abyte, 97, 108, (byte)6);
      spr_u2557__u222C_/* $VF was: spr╗∬ */(abyte, 109, 109, (byte)7);
      spr_u2557__u222C_/* $VF was: spr╗∬ */(abyte, 110, 111, (byte)6);
      spr_u2557__u222C_/* $VF was: spr╗∬ */(abyte, 112, 112, (byte)8);
      spr_u2557__u222C_/* $VF was: spr╗∬ */(abyte, 113, 115, (byte)9);
      spr_u2557__u222C_/* $VF was: spr╗∬ */(abyte, 116, 116, (byte)10);
      spr_u2557__u222C_/* $VF was: spr╗∬ */(abyte, 117, 127, (byte)0);
      spr_u2557__u222C_/* $VF was: spr╗∬ */(spr_uFE3B_, 0, spr_uFE3B_.length - 1, (byte)-2);
      spr_u2557__u222C_/* $VF was: spr╗∬ */(spr_uFE3B_, 8, 11, (byte)-1);
      spr_u2557__u222C_/* $VF was: spr╗∬ */(spr_uFE3B_, 24, 27, (byte)0);
      spr_u2557__u222C_/* $VF was: spr╗∬ */(spr_uFE3B_, 40, 43, (byte)16);
      spr_u2557__u222C_/* $VF was: spr╗∬ */(spr_uFE3B_, 58, 59, (byte)0);
      spr_u2557__u222C_/* $VF was: spr╗∬ */(spr_uFE3B_, 72, 73, (byte)0);
      spr_u2557__u222C_/* $VF was: spr╗∬ */(spr_uFE3B_, 89, 91, (byte)16);
      spr_u2557__u222C_/* $VF was: spr╗∬ */(spr_uFE3B_, 104, 104, (byte)16);
      abyte3 = new byte[11];
      short1 = 1;
      abyte3[0] = 0;
      abyte3[1] = 0;
      abyte3[2] = 0;
      abyte3[3] = 0;
      abyte3[4] = 31;
      abyte3[5] = 15;
      abyte3[6] = 15;
      abyte3[7] = 15;
      abyte3[8] = 7;
      abyte3[9] = 7;
      abyte3[10] = 7;
      byte[] abyte1 = abyte3;
      abyte3 = new byte[11];
      short1 = 1;
      abyte3[0] = -2;
      abyte3[1] = -2;
      abyte3[2] = -2;
      abyte3[3] = -2;
      abyte3[4] = 0;
      abyte3[5] = 48;
      abyte3[6] = 16;
      abyte3[7] = 64;
      abyte3[8] = 80;
      abyte3[9] = 32;
      abyte3[10] = 96;
      byte[] abyte2 = abyte3;

      int i;
      for (int k = i = 0; k < 128; k = i) {
         byte b0 = abyte[i];
         int j = i & abyte1[b0];
         byte b1 = abyte2[b0];
         int l = i;
         short1 = (short)(j << 8 | b1);
         i++;
         spr_u00B6_[l] = short1;
      }
   }

   public static int spr_u2510__u222D_/* $VF was: spr┐∭ */(byte[] abyte, char[] achar) {
      return spr_u2583__u222C_/* $VF was: spr▃∬ */(abyte, 0, abyte.length, achar);
   }

   public static int spr_u2583__u222C_/* $VF was: spr▃∬ */(byte[] abyte, int i, int j, char[] achar) {
      int k = i;
      int l = 0;
      int i1 = i + j;

      label53:
      while (true) {
         for (int l1 = k; l1 < i1; l1 = k) {
            byte b0;
            byte b2 = b0 = abyte[k];
            k++;
            if (b2 < 0) {
               short short1;
               int j1 = (short1 = spr_u00B6_[b0 & 127]) >>> 8;
               byte b1;
               b2 = b1 = (byte)short1;

               while (b2 >= 0) {
                  if (k >= i1) {
                     return -1;
                  }

                  b0 = abyte[k];
                  k++;
                  j1 = j1 << 6 | b0 & 63;
                  b2 = b1 = spr_uFE3B_[b1 + ((b0 & 255) >>> 4)];
               }

               if (b1 == -2) {
                  return -1;
               }

               if (j1 <= 65535) {
                  if (l >= achar.length) {
                     return -1;
                  }

                  int k1 = l;
                  char c0 = (char)j1;
                  l++;
                  achar[k1] = c0;
               } else {
                  if (l >= achar.length - 1) {
                     return -1;
                  }

                  achar[l++] = (char)(55232 + (j1 >>> 10));
                  achar[l++] = (char)(56320 | j1 & 1023);
               }
               continue label53;
            }

            if (l >= achar.length) {
               return -1;
            }

            int i2 = l;
            char c1 = (char)b0;
            l++;
            achar[i2] = c1;
         }

         return l;
      }
   }

   private static void spr_u2557__u222C_(byte[] arg0, int arg1, int arg2, byte arg3) {
      int var4;
      for(int var10000 = var4 = arg1; var10000 <= arg2; var10000 = var4) {
         arg0[var4++] = (byte)arg3;
      }

   }
}
