package com.spire.presentation.packages;

public class sprrnea implements sprjpa {
   private final sprgffa spr_u201D_;
   private final int spr_u2031_;

   public sprrnea(sprgffa sprgffa, int i) {
      this.spr_u201D_ = sprgffa;
      this.spr_u2031_ = i;
   }

   @Override
   public void spr_u2242__u2019_/* $VF was: spr≂’ */(byte[][][] abyte) {
      int i = this.spr_u201D_.spr_u2018_ * sprnafa.spr_u201C_ * 2;
      int j = this.spr_u201D_.spr_u3181__u00B6__uFEFF__u2014_/* $VF was: sprㆁ¶﻿— */() * sprnafa.spr_u201C_;
      byte[] abyte2 = new byte[i * j];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      int k = 0;

      int l;
      for (int j1 = l = 0; j1 < j; k++) {
         byte b0 = 0;

         int i1;
         for (int k1 = i1 = 0; k1 < this.spr_u201D_.spr_u2018_ * sprnafa.spr_u201C_; k1 = ++i1) {
            byte b1 = abyte[0][this.spr_u2031_][i * k + i1];
            abyte1[i * l + b0] = b1;
            int l1 = i * l + b0 + 1;
            b0 += 2;
            abyte1[l1] = b1;
         }

         j1 = ++l;
      }

      abyte[0][this.spr_u2031_] = abyte1;
   }
}
