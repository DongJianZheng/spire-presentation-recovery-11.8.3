package com.spire.presentation.packages;

public class sprxgg extends sprphg {
   public void spr_u2553__u2327_/* $VF was: spr╓⌧ */(byte[] abyte, byte[] abyte1, int i) {
      byte b0 = 0;
      int l = 0;
      long[] along4 = new long[128];
      boolean flag = true;
      long[] along = along4;
      along4 = new long[128];
      flag = true;
      long[] along1 = along4;
      along4 = new long[64];
      flag = true;
      long[] along2 = along4;
      along4 = new long[64];
      flag = true;
      long[] along3 = along4;
      short short1;
      if (i == 0) {
         l = this.spr_u203C_ * 2 + 40;
         short1 = 0;
      } else {
         l = this.spr_u203C_ * 2 + 40 + 12288;
         short1 = -1024;
      }

      int j;
      for (int i1 = j = 0; i1 < 64; i1 = j) {
         along[j + 0] = sprbfg.spr_u2545__u2328_/* $VF was: spr╅⌨ */(abyte, b0 + j * 16 + 0);
         int i5 = j + 64;
         long l3 = sprbfg.spr_u2545__u2328_/* $VF was: spr╅⌨ */(abyte, b0 + j * 16 + 8);
         j++;
         along[i5] = l3;
      }

      spr_u244A__u2327_/* $VF was: spr⑊⌧ */(along1, along, 0);
      spr_u244A__u2327_/* $VF was: spr⑊⌧ */(along1, along, 64);

      int k;
      for (int j1 = k = 0; j1 <= 6; j1 = k) {
         for (int k1 = j = 0; k1 < 64; k1 = ++j) {
            long i4 = sprbfg.spr_u2545__u2328_/* $VF was: spr╅⌨ */(abyte1, l);
            l += 8;
            along2[j] = i4;
         }

         l += short1;
         spr_u2595__u2327_/* $VF was: spr▕⌧ */(along3, along2);
         spr_u2501__u2327_/* $VF was: spr━⌧ */(along1, along3, k++);
      }

      spr_u244A__u2327_/* $VF was: spr⑊⌧ */(along, along1, 0);
      spr_u244A__u2327_/* $VF was: spr⑊⌧ */(along, along1, 64);

      for (int l1 = k = 0; l1 <= 5; l1 = k) {
         for (int i2 = j = 0; i2 < 64; i2 = ++j) {
            long j4 = sprbfg.spr_u2545__u2328_/* $VF was: spr╅⌨ */(abyte1, l);
            l += 8;
            along2[j] = j4;
         }

         l += short1;
         spr_u21C7__u2327_/* $VF was: spr⇇⌧ */(along, along2, k++);
      }

      for (int j2 = k = 4; j2 >= 0; j2 = k) {
         for (int k2 = j = 0; k2 < 64; k2 = ++j) {
            long k4 = sprbfg.spr_u2545__u2328_/* $VF was: spr╅⌨ */(abyte1, l);
            l += 8;
            along2[j] = k4;
         }

         l += short1;
         spr_u21C7__u2327_/* $VF was: spr⇇⌧ */(along, along2, k--);
      }

      spr_u244A__u2327_/* $VF was: spr⑊⌧ */(along1, along, 0);
      spr_u244A__u2327_/* $VF was: spr⑊⌧ */(along1, along, 64);

      for (int l2 = k = 6; l2 >= 0; l2 = k) {
         for (int i3 = j = 0; i3 < 64; i3 = ++j) {
            long l4 = sprbfg.spr_u2545__u2328_/* $VF was: spr╅⌨ */(abyte1, l);
            l += 8;
            along2[j] = l4;
         }

         l += short1;
         spr_u2595__u2327_/* $VF was: spr▕⌧ */(along3, along2);
         spr_u2501__u2327_/* $VF was: spr━⌧ */(along1, along3, k--);
      }

      spr_u244A__u2327_/* $VF was: spr⑊⌧ */(along, along1, 0);
      spr_u244A__u2327_/* $VF was: spr⑊⌧ */(along, along1, 64);

      for (int j3 = j = 0; j3 < 64; j3 = j) {
         sprbfg.spr_u2120__u2247_/* $VF was: spr℠≇ */(abyte, b0 + j * 16 + 0, along[0 + j]);
         int k3 = b0 + j * 16 + 8;
         int j5 = 64 + j;
         j++;
         sprbfg.spr_u2120__u2247_/* $VF was: spr℠≇ */(abyte, k3, along[j5]);
      }
   }

   public static void spr_u2501__u2327_/* $VF was: spr━⌧ */(long[] along, long[] along1, int i) {
      int i1 = 0;
      int l = 1 << i;

      int j;
      int k;
      for (int l1 = j = 0; l1 < 128; l1 = j += l * 2) {
         for (int k1 = k = j; k1 < j + l; k1 = k) {
            long j1 = (along[k + 0] ^ along[k + l]) & along1[i1];
            i1++;
            along[k + 0] = along[k + 0] ^ j1;
            int i2 = k + l;
            long j2 = along[k + l] ^ j1;
            k++;
            along[i2] = j2;
         }
      }
   }

   public static void spr_u21C7__u2327_/* $VF was: spr⇇⌧ */(long[] along, long[] along1, int i) {
      int i1 = 0;
      int l = 1 << i;

      int j;
      int k;
      for (int l1 = j = 0; l1 < 64; l1 = j += l * 2) {
         for (int k1 = k = j; k1 < j + l; k1 = k) {
            long j1 = (along[k + 0] ^ along[k + l]) & along1[i1];
            i1++;
            along[k + 0] = along[k + 0] ^ j1;
            along[k + l] = along[k + l] ^ j1;
            j1 = (along[64 + k + 0] ^ along[64 + k + l]) & along1[i1];
            i1++;
            along[64 + k + 0] = along[64 + k + 0] ^ j1;
            int i2 = 64 + k + l;
            long j2 = along[64 + k + l] ^ j1;
            k++;
            along[i2] = j2;
         }
      }
   }

   @Override
   public void spr_u251B__u2327_/* $VF was: spr┛⌧ */(short[] ashort, byte[] abyte) {
      byte[][] abyte1 = new byte[this.spr_u2031_][(1 << this.spr_u2031_) / 8];

      int i;
      int j;
      for (int j2 = i = 0; j2 < this.spr_u2031_; j2 = ++i) {
         for (int k = j = 0; k < (1 << this.spr_u2031_) / 8; k = j) {
            abyte1[i][j++] = 0;
         }
      }

      for (int l = i = 0; l < 1 << this.spr_u2031_; l = ++i) {
         short short1 = sprbfg.spr_u224C__u2328_/* $VF was: spr≌⌨ */((short)i, this.spr_u2031_);

         for (int i1 = j = 0; i1 < this.spr_u2031_; i1 = j) {
            byte[] abyte2 = abyte1[j];
            int i2 = i / 8;
            byte b0 = (byte)(abyte2[i / 8] | (short1 >> j & 1) << i % 8);
            j++;
            abyte2[i2] = b0;
         }
      }

      for (int j1 = j = 0; j1 < this.spr_u2031_; j1 = j) {
         byte[] abyte3 = abyte1[j];
         j++;
         this.spr_u2553__u2327_/* $VF was: spr╓⌧ */(abyte3, abyte, 0);
      }

      for (int k1 = i = 0; k1 < this.spr_u2026_; k1 = ++i) {
         ashort[i] = 0;

         for (int l1 = j = this.spr_u2031_ - 1; l1 >= 0; l1 = j) {
            ashort[i] = (short)(ashort[i] << 1);
            short short2 = (short)(ashort[i] | abyte1[j][i / 8] >> i % 8 & 1);
            j--;
            ashort[i] = short2;
         }
      }
   }

   public sprxgg(int i, int j, int k) {
      super(i, j, k);
   }
}
