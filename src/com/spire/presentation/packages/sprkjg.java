package com.spire.presentation.packages;

public class sprkjg {
   public static void spr_u3180__u2328_/* $VF was: sprㆀ⌨ */(byte[] abyte, int i, int j, sprud sprud) {
      byte[] abyte2 = new byte[4];
      boolean flag = true;
      byte[] abyte1 = abyte2;

      int l;
      for (int i1 = l = j - 1; i1 >= 0; i1 = l) {
         sprud.spr_u2511__u2013_/* $VF was: spr┑– */(abyte1, 0, 4);
         int k = (int)((sprpxe.spr_u2503__u201D_/* $VF was: spr┃” */(abyte1, 0) & 4294967295L) * (i - l) >> 32) + l;
         if (spr_u233B__u2327_/* $VF was: spr⌻⌧ */(abyte, k) != 0) {
            k = l;
         }

         l--;
         spr_u25A6__u2328_/* $VF was: spr▦⌨ */(abyte, k);
      }
   }

   public static void spr_u25A6__u2328_/* $VF was: spr▦⌨ */(byte[] abyte, int i) {
      int j = i / 8;
      int k = i % 8;
      abyte[j] = (byte)(abyte[j] | 1L << (int)k);
   }

   public static int spr_u233B__u2327_/* $VF was: spr⌻⌧ */(byte[] abyte, int i) {
      int j = i / 8;
      int k = i % 8;
      return abyte[j] >>> k & 1;
   }

   public static void spr_u3181__u2328_/* $VF was: sprㆁ⌨ */(byte[] abyte, byte[] abyte1, int i) {
      int j;
      for (int k = j = 0; k < i; k = j) {
         int l = j;
         byte b0 = (byte)(abyte1[j] ^ abyte[j]);
         j++;
         abyte1[l] = b0;
      }
   }

   public static int spr_u246B__u2327_/* $VF was: spr⑫⌧ */(byte[] abyte) {
      byte b0 = 0;

      int i;
      for (int j = i = 0; j < abyte.length; j = i) {
         b0 += abyte[i++];
      }

      return b0;
   }

   public static void spr_u2555__u2327_/* $VF was: spr╕⌧ */(byte[] abyte, byte[] abyte1, int i, int j) {
      byte b0 = 0;
      int k = 0;
      long l = j;

      for (byte b1 = b0; b1 < l; k++) {
         if (b0 + 8 >= j) {
            int k1 = abyte1[i + b0];

            int l1;
            for (int j2 = l1 = j - b0 - 1; j2 >= 1; j2 = l1) {
               k1 |= abyte1[i + b0 + l1] << l1--;
            }

            abyte[k] = (byte)k1;
         } else {
            int i1 = abyte1[i + b0];

            int j1;
            for (int i2 = j1 = 7; i2 >= 1; i2 = j1) {
               i1 |= abyte1[i + b0 + j1] << j1--;
            }

            abyte[k] = (byte)i1;
         }

         b0 += 8;
         b1 = b0;
      }
   }
}
