package com.spire.presentation.packages;

public class sprhrk implements sprau {
   private byte[] spr_u201D_;
   private long[][] spr_u2031_;

   @Override
   public void spr_u2020__uFEFF__u2014_/* $VF was: spr†﻿— */(byte[] abyte) {
      long[] along;
      long[] along1 = along = this.spr_u2031_[abyte[15] & 0xFF];
      long i = along1[0];
      long j = along1[1];

      int k;
      for (int i1 = k = 14; i1 >= 0; i1 = k) {
         along = this.spr_u2031_[abyte[k] & 0xFF];
         long l = j << 56;
         j = along[1] ^ (j >>> 8 | i << 56);
         long j1 = along[0] ^ i >>> 8 ^ l ^ l >>> 1 ^ l >>> 2;
         k--;
         i = j1 ^ l >>> 7;
      }

      sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(i, abyte, 0);
      sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(j, abyte, 8);
   }

   @Override
   public void spr_u252F__uFEFF__u2014_/* $VF was: spr┯﻿— */(byte[] abyte) {
      sprhrk sprhrk;
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = new long[256][2];
         sprhrk = this;
      } else {
         if (0 != sprrzk.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u201D_, abyte)) {
            return;
         }

         sprhrk = this;
      }

      byte[] abyte1 = new byte[16];
      int i = 1;
      sprhrk.spr_u201D_ = abyte1;
      byte b1 = 2;
      sprrzk.spr_u215D__u2447_/* $VF was: spr⅝⑇ */(abyte, this.spr_u201D_);
      sprrzk.spr_u2440__uFE3C_/* $VF was: spr⑀︼ */(this.spr_u201D_, this.spr_u2031_[1]);
      sprrzk.spr_u2531__u2447_/* $VF was: spr┱⑇ */(this.spr_u2031_[1], this.spr_u2031_[1]);

      for (byte b0 = 2; b1 < 256; b1 = b0) {
         sprrzk.spr_u2525__u2447_/* $VF was: spr┥⑇ */(this.spr_u2031_[b0 >> 1], this.spr_u2031_[b0]);
         long[] along = this.spr_u2031_[b0];
         long[] along1 = this.spr_u2031_[1];
         i = b0 + 1;
         b0 += 2;
         sprrzk.spr_u2122__u06E9_/* $VF was: spr™۩ */(along, along1, this.spr_u2031_[i]);
      }
   }
}
