package com.spire.presentation.packages;

public class sprcbg {
   public static void spr_u253D__u224B_/* $VF was: spr┽≋ */(short[] ashort) {
      spriuf.spr_u257B__u224B_/* $VF was: spr╻≋ */(ashort);
      spriuf.spr_u3028__u2243_/* $VF was: spr〨≃ */(ashort, sprfwf.spr_u203C_);
      spriuf.spr_u2541__u224B_/* $VF was: spr╁≋ */(ashort, sprfwf.spr_u2031_);
   }

   public static void spr_u222C__u224B_/* $VF was: spr∬≋ */(byte[] abyte, short[] ashort) {
      int i;
      for (int l = i = 0; l < 256; l = i) {
         int j = 4 * i;
         short short1 = spr_u2507__u224B_/* $VF was: spr┇≋ */(ashort[j + 0]);
         short short2 = spr_u2507__u224B_/* $VF was: spr┇≋ */(ashort[j + 1]);
         short short3 = spr_u2507__u224B_/* $VF was: spr┇≋ */(ashort[j + 2]);
         short short4 = spr_u2507__u224B_/* $VF was: spr┇≋ */(ashort[j + 3]);
         int k;
         int i1 = k = 7 * i;
         abyte[k + 0] = (byte)short1;
         abyte[k + 1] = (byte)(short1 >> 8 | short2 << 6);
         abyte[k + 2] = (byte)(short2 >> 2);
         abyte[k + 3] = (byte)(short2 >> 10 | short3 << 4);
         abyte[k + 4] = (byte)(short3 >> 4);
         abyte[k + 5] = (byte)(short3 >> 12 | short4 << 2);
         i1 += 6;
         byte b0 = (byte)(short4 >> 6);
         i++;
         abyte[i1] = b0;
      }
   }

   public static void spr_u2516__u224B_/* $VF was: spr┖≋ */(short[] ashort, byte[] abyte) {
      sprnil sprnil;
      (sprnil = new sprnil(128)).spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      int i = 0;

      while (true) {
         byte[] abyte2 = new byte[256];
         short short1 = 1;
         byte[] abyte1 = abyte2;
         sprnil.spr_u2511__u2013_/* $VF was: spr┑– */(abyte1, 0, abyte1.length);
         byte b0 = 0;

         for (byte b1 = b0; b1 < abyte1.length; b1 = b0) {
            int j;
            if ((j = abyte1[b0] & 255 | (abyte1[b0 + 1] & 255) << 8) < 61445) {
               int k = i;
               short1 = (short)j;
               i++;
               ashort[k] = short1;
               if (i == 1024) {
                  return;
               }
            }

            b0 += 2;
         }
      }
   }

   public static void spr_u2528__u224B_/* $VF was: spr┨≋ */(short[] ashort, short[] ashort1, short[] ashort2) {
      int i;
      for (int j = i = 0; j < 1024; j = i) {
         short short1 = ashort[i];
         int k = i;
         short1 = sprbwf.spr_u2013__u224B_/* $VF was: spr–≋ */((short)(short1 + ashort1[i]));
         i++;
         ashort2[k] = short1;
      }
   }

   public static void spr_u215A__u2243_/* $VF was: spr⅚≃ */(short[] ashort, byte[] abyte, byte i) {
      byte[] abyte3 = new byte[8];
      short short1 = 1;
      byte[] abyte1 = abyte3;
      abyte1[0] = (byte)i;
      abyte3 = new byte[4096];
      short1 = 1;
      byte[] abyte2 = abyte3;
      sprazf.spr_u25A1__u224B_/* $VF was: spr□≋ */(abyte, abyte1, abyte2, 0, abyte2.length);

      int j;
      for (int k1 = j = 0; k1 < 1024; k1 = j) {
         int k = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte2, j * 4);
         int l = 0;

         int i1;
         for (int l1 = i1 = 0; l1 < 8; l1 = i1) {
            int j2 = k >> i1;
            i1++;
            l += j2 & 16843009;
         }

         i1 = (l >>> 24) + (l >>> 0) & 0xFF;
         int j1 = (l >>> 16) + (l >>> 8) & 0xFF;
         int i2 = j;
         short1 = (short)(i1 + 12289 - j1);
         j++;
         ashort[i2] = short1;
      }
   }

   public static void spr_u2588__u2243_/* $VF was: spr█≃ */(short[] ashort, byte[] abyte) {
      int i;
      for (int k2 = i = 0; k2 < 256; k2 = i) {
         int j = 7 * i;
         int k = abyte[j + 0] & 255;
         int l = abyte[j + 1] & 255;
         int i1 = abyte[j + 2] & 255;
         int j1 = abyte[j + 3] & 255;
         int k1 = abyte[j + 4] & 255;
         int l1 = abyte[j + 5] & 255;
         int i2 = abyte[j + 6] & 255;
         int j2;
         int l2 = j2 = 4 * i;
         ashort[j2 + 0] = (short)(k | (l & 63) << 8);
         ashort[j2 + 1] = (short)(l >>> 6 | i1 << 2 | (j1 & 15) << 10);
         ashort[j2 + 2] = (short)(j1 >>> 4 | k1 << 4 | (l1 & 3) << 12);
         l2 += 3;
         short short1 = (short)(l1 >>> 2 | i2 << 6);
         i++;
         ashort[l2] = short1;
      }
   }

   public static void spr_u252E__u224B_/* $VF was: spr┮≋ */(short[] ashort, short[] ashort1, short[] ashort2) {
      int i;
      for (int l = i = 0; l < 1024; l = i) {
         int j = ashort[i] & '\uffff';
         int k = ashort1[i] & '\uffff';
         short short1 = sprbwf.spr_u2508__u224B_/* $VF was: spr┈≋ */(3186 * k);
         int i1 = i;
         short short2 = sprbwf.spr_u2508__u224B_/* $VF was: spr┈≋ */(j * (short1 & '\uffff'));
         i++;
         ashort2[i1] = short2;
      }
   }

   public static void spr_u215F__u2243_/* $VF was: spr⅟≃ */(short[] ashort) {
      spriuf.spr_u2541__u224B_/* $VF was: spr╁≋ */(ashort, sprfwf.spr_u2026_);
      spriuf.spr_u3028__u2243_/* $VF was: spr〨≃ */(ashort, sprfwf.spr_u201D_);
   }

   private static short spr_u2507__u224B_(short arg0) {
      short var1;
      int var2;
      int var3 = (var2 = (var1 = sprbwf.spr_u2013__u224B_((short)arg0)) - 12289) >> 31;
      return (short)(var2 ^ (var1 ^ var2) & var3);
   }
}
