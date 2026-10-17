package com.spire.presentation.packages;

public class sprwnea implements sprjpa {
   private final int spr_u2026_;
   private final sprgffa spr_u203C_;
   private final int spr_u201D_;
   private final int spr_u2031_;

   public sprwnea(sprgffa sprgffa, int i, int j, int k) {
      this.spr_u203C_ = sprgffa;
      this.spr_u201D_ = i;
      this.spr_u2026_ = j;
      this.spr_u2031_ = k;
   }

   @Override
   public void spr_u2242__u2019_/* $VF was: spr≂’ */(byte[][][] abyte) {
      int i = this.spr_u2026_ / (this.spr_u203C_.spr_u2507__u2046_/* $VF was: spr┇⁆ */() & 255);
      int j = this.spr_u2031_ / (this.spr_u203C_.spr_u2154__u06E9_/* $VF was: spr⅔۩ */() & 255);
      int k = this.spr_u203C_.spr_u2018_;
      int l = this.spr_u203C_.spr_u2018_ * i * sprnafa.spr_u201C_;
      int i1 = this.spr_u203C_.spr_u3181__u00B6__uFEFF__u2014_/* $VF was: sprㆁ¶﻿— */();
      byte[] abyte2 = new byte[k * i1 * i * j * sprnafa.spr_u2031_];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      int j1 = 0;

      int k1;
      for (int k2 = k1 = 0; k2 < i1 * j * sprnafa.spr_u201C_; k2 = ++k1) {
         int l1 = 0;

         int i2;
         for (int l2 = i2 = 0; l2 < k * sprnafa.spr_u201C_; l2 = ++i2) {
            byte b0 = abyte[0][this.spr_u201D_][j1 * l + i2];

            int j2;
            for (int i3 = j2 = this.spr_u203C_.spr_u2507__u2046_/* $VF was: spr┇⁆ */() & 255; i3 > 0; i3 = --j2) {
               int l3 = k1 * l + l1;
               l1++;
               abyte1[l3] = b0;
            }
         }

         if (j > 1) {
            for (int j3 = i2 = 1; j3 < this.spr_u2031_; j3 = ++i2) {
               int k3 = k1 * l;
               int i4 = (k1 + 1) * l;
               int j4 = k * sprnafa.spr_u201C_;
               byte b1 = this.spr_u203C_.spr_u2507__u2046_/* $VF was: spr┇⁆ */();
               k1++;
               sprfdfa.spr_u201C__u2026__uFEFF__u2014_/* $VF was: spr“…﻿— */(abyte1, k3, abyte1, i4, j4 * (b1 & 255));
            }
         }

         j1++;
      }

      abyte[0][this.spr_u201D_] = abyte1;
   }
}
