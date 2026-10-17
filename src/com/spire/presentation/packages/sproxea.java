package com.spire.presentation.packages;

public class sproxea extends sprloea {
   private final sprkoa spr_u201D_;
   private final double spr_u2031_;

   @Override
   public void spr_u2556__u00B6__uFEFF__u2014_/* $VF was: spr╖¶﻿— */() {
      this.spr_u201D_.spr_u222D_/* $VF was: spr∭ */();
   }

   public sproxea(int i, int j, int k, sprcrfa sprcrfa, sprkoa sprkoa) {
      super(i, j, k, sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      this.spr_u201D_ = sprkoa;
      this.spr_u2031_ = (1 << (sprkoa.spr_u2511__u2019_/* $VF was: spr┑’ */()[3] & 65535)) - 1;
   }

   @Override
   public void spr_u25A0__u00A7__uFEFF__u2014_/* $VF was: spr■§﻿— */(byte[] abyte, int i, int j, int k) {
      this.spr_u201D_.spr_u2522__u2018_/* $VF was: spr┢‘ */(abyte, i, j, k);
   }

   @Override
   public void spr_u00B6__u00B6__uFEFF__u2014_/* $VF was: spr¶¶﻿— */(int[] aint, int[] aint1, byte[] abyte, int i, int j, int k) {
      int l;
      for (int l1 = l = 0; l1 < k; l1 = ++l) {
         int[] aint3 = new int[1];
         boolean flag = true;
         aint3[0] = i;
         int[] aint2 = aint3;
         byte[] abyte1;
         byte[] abyte2 = abyte1 = this.spr_u201D_.spr_u2013__u2019_/* $VF was: spr–’ */(abyte, aint2);
         i = aint2[0];
         byte b0;
         if ((b0 = abyte2[3]) == 0) {
            aint[aint1[0]++] = 0;
         } else {
            double d0 = this.spr_u2031_ / (b0 & 0xFF);
            int i1 = (int)((abyte1[0] & 0xFF) * d0 + 0.5);
            int j1 = (int)((abyte1[1] & 0xFF) * d0 + 0.5);
            int k1 = (int)((abyte1[2] & 0xFF) * d0 + 0.5);
            if (i1 > 255) {
               i1 = 255;
            }

            if (j1 > 255) {
               j1 = 255;
            }

            if (k1 > 255) {
               k1 = 255;
            }

            if ((b0 & 255) > 255) {
               b0 = -1;
            }

            aint[aint1[0]++] = (b0 & 255) << 24 | i1 << 16 | j1 << 8 | k1;
         }
      }
   }
}
