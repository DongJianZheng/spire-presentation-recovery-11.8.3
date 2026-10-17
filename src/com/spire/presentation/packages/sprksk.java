package com.spire.presentation.packages;

public class sprksk implements sprau {
   private long[][][] spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public void spr_u252F__uFEFF__u2014_/* $VF was: spr┯﻿— */(byte[] abyte) {
      sprksk sprksk;
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = new long[2][256][2];
         sprksk = this;
      } else {
         if (0 != sprrzk.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, abyte)) {
            return;
         }

         sprksk = this;
      }

      byte[] abyte1 = new byte[16];
      int k = 1;
      sprksk.spr_u2031_ = abyte1;
      int j = 0;
      sprrzk.spr_u215D__u2447_/* $VF was: spr⅝⑇ */(abyte, this.spr_u2031_);

      for (int i = 0; j < 2; j = ++i) {
         long[][] along = this.spr_u201D_[i];
         if (i == 0) {
            sprrzk.spr_u2440__uFE3C_/* $VF was: spr⑀︼ */(this.spr_u2031_, along[1]);
            sprrzk.spr_u2531__u2447_/* $VF was: spr┱⑇ */(along[1], along[1]);
         } else {
            sprrzk.spr_u2243__u2447_/* $VF was: spr≃⑇ */(this.spr_u201D_[i - 1][1], along[1]);
         }

         byte b0;
         for (byte b1 = b0 = 2; b1 < 256; b1 = b0) {
            sprrzk.spr_u2525__u2447_/* $VF was: spr┥⑇ */(along[b0 >> 1], along[b0]);
            long[] along1 = along[b0];
            long[] along2 = along[1];
            k = b0 + 1;
            b0 += 2;
            sprrzk.spr_u2122__u06E9_/* $VF was: spr™۩ */(along1, along2, along[k]);
         }
      }
   }

   @Override
   public void spr_u2020__uFEFF__u2014_/* $VF was: spr†﻿— */(byte[] abyte) {
      long[][] along = this.spr_u201D_[0];
      long[][] along1 = this.spr_u201D_[1];
      long[] along2 = along[abyte[14] & 0xFF];
      long[] along3 = along1[abyte[15] & 0xFF];
      long i = along2[0] ^ along3[0];
      long j = along2[1] ^ along3[1];

      byte b0;
      for (byte b1 = b0 = 12; b1 >= 0; b1 = b0) {
         along2 = along[abyte[b0] & 0xFF];
         along3 = along1[abyte[b0 + 1] & 0xFF];
         long k = j << 48;
         j = along2[1] ^ along3[1] ^ (j >>> 16 | i << 48);
         long l = along2[0] ^ along3[0] ^ i >>> 16 ^ k ^ k >>> 1 ^ k >>> 2;
         b0 -= 2;
         i = l ^ k >>> 7;
      }

      sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(i, abyte, 0);
      sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(j, abyte, 8);
   }
}
