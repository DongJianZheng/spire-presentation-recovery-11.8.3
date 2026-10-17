package com.spire.presentation.packages;

public class spruuk implements sprau {
   private long[][][] spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public void spr_u2020__uFEFF__u2014_/* $VF was: spr†﻿— */(byte[] abyte) {
      long[] along = this.spr_u201D_[0][abyte[0] & 0xFF];
      long[] along1 = this.spr_u201D_[1][abyte[1] & 0xFF];
      long[] along2 = this.spr_u201D_[2][abyte[2] & 0xFF];
      long[] along3 = this.spr_u201D_[3][abyte[3] & 0xFF];
      long[] along4 = this.spr_u201D_[4][abyte[4] & 0xFF];
      long[] along5 = this.spr_u201D_[5][abyte[5] & 0xFF];
      long[] along6 = this.spr_u201D_[6][abyte[6] & 0xFF];
      long[] along7 = this.spr_u201D_[7][abyte[7] & 0xFF];
      long[] along8 = this.spr_u201D_[8][abyte[8] & 0xFF];
      long[] along9 = this.spr_u201D_[9][abyte[9] & 0xFF];
      long[] along10 = this.spr_u201D_[10][abyte[10] & 0xFF];
      long[] along11 = this.spr_u201D_[11][abyte[11] & 0xFF];
      long[] along12 = this.spr_u201D_[12][abyte[12] & 0xFF];
      long[] along13 = this.spr_u201D_[13][abyte[13] & 0xFF];
      long[] along14 = this.spr_u201D_[14][abyte[14] & 0xFF];
      long[] along15 = this.spr_u201D_[15][abyte[15] & 0xFF];
      long i = along[0]
         ^ along1[0]
         ^ along2[0]
         ^ along3[0]
         ^ along4[0]
         ^ along5[0]
         ^ along6[0]
         ^ along7[0]
         ^ along8[0]
         ^ along9[0]
         ^ along10[0]
         ^ along11[0]
         ^ along12[0]
         ^ along13[0]
         ^ along14[0]
         ^ along15[0];
      long j = along[1]
         ^ along1[1]
         ^ along2[1]
         ^ along3[1]
         ^ along4[1]
         ^ along5[1]
         ^ along6[1]
         ^ along7[1]
         ^ along8[1]
         ^ along9[1]
         ^ along10[1]
         ^ along11[1]
         ^ along12[1]
         ^ along13[1]
         ^ along14[1]
         ^ along15[1];
      sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(i, abyte, 0);
      sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(j, abyte, 8);
   }

   @Override
   public void spr_u252F__uFEFF__u2014_/* $VF was: spr┯﻿— */(byte[] abyte) {
      spruuk spruuk;
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = new long[16][256][2];
         spruuk = this;
      } else {
         if (0 != sprrzk.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, abyte)) {
            return;
         }

         spruuk = this;
      }

      byte[] abyte1 = new byte[16];
      int k = 1;
      spruuk.spr_u2031_ = abyte1;
      int j = 0;
      sprrzk.spr_u215D__u2447_/* $VF was: spr⅝⑇ */(abyte, this.spr_u2031_);

      for (int i = 0; j < 16; j = ++i) {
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
}
