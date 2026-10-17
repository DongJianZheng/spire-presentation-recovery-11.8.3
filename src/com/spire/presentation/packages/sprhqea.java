package com.spire.presentation.packages;


import com.spire.presentation.packages.sprgffa;
import com.spire.presentation.packages.sprjpa;
import com.spire.presentation.packages.sprnafa;
public class sprhqea implements sprjpa {
   private final int spr_u201D_;
   private final sprgffa spr_u2031_;

   public sprhqea(sprgffa sprgffa, int i) {
      this.spr_u2031_ = sprgffa;
      this.spr_u201D_ = i;
   }

   @Override
   public void spr_u2242__u2019_/* $VF was: spr≂’ */(byte[][][] abyte) {
      int i = this.spr_u2031_.spr_u2018_ * sprnafa.spr_u201C_ * 2;
      int j = this.spr_u2031_.spr_u3181__u00B6__uFEFF__u2014_/* $VF was: sprㆁ¶﻿— */() * sprnafa.spr_u201C_ * 2;
      byte[] abyte4 = new byte[i * j];
      boolean flag = true;
      byte[] abyte1 = abyte4;
      int k = 0;
      int l = 0;
      byte[][] abyte3 = new byte[1][];
      flag = true;
      abyte3[0] = abyte1;
      byte[][] abyte2 = abyte3;
      this.spr_u2586__u00A7__uFEFF__u2014_/* $VF was: spr▆§﻿— */(abyte[0], k, k, i, abyte2, l);
      k++;
      abyte1 = abyte3[0];
      l += 2;

      for (int i1 = l; i1 < j; i1 = l) {
         abyte2[0] = abyte1;
         this.spr_u2586__u00A7__uFEFF__u2014_/* $VF was: spr▆§﻿— */(abyte[0], k, k - 1, i, abyte2, l);
         l += 2;
         abyte1 = abyte2[0];
         k++;
      }

      abyte[0][this.spr_u201D_] = abyte1;
   }

   private /* synthetic */ void spr_u2586__u00A7__uFEFF__u2014_(byte[][] arg0, int arg1, int arg2, int arg3, byte[][] arg4, int arg5) {
        int n;
        int n2 = n = 0;
        while (n2 < 2) {
            int n3;
            int n4 = 0;
            int n5 = 0;
            int n6 = 3 * (arg0[this.spr_u201D_][arg1 * arg3 + n5] & 0xFF) + (arg0[this.spr_u201D_][arg2 * arg3 + n5] & 0xFF);
            int n7 = 3 * (arg0[this.spr_u201D_][arg1 * arg3 + n5] & 0xFF);
            byte by = arg0[this.spr_u201D_][arg2 * arg3 + n5];
            ++n5;
            int n8 = n7 + (by & 0xFF);
            int n9 = arg3 * arg5 + n4;
            arg4[0][n9] = (byte)(n6 * 4 + 8 >> 4);
            int n10 = arg3 * arg5 + ++n4;
            ++n4;
            arg4[0][n10] = (byte)(n6 * 3 + n8 + 7 >> 4);
            int n11 = n6;
            n6 = n8;
            int n12 = n3 = 1;
            while (n12 < this.spr_u2031_.spr_u2018_ * sprnafa.spr_u201C_ - 1) {
                int n13 = 3 * (arg0[this.spr_u201D_][arg1 * arg3 + n5] & 0xFF);
                byte by2 = arg0[this.spr_u201D_][arg2 * arg3 + n5];
                ++n5;
                n8 = n13 + (by2 & 0xFF);
                int n14 = arg3 * arg5 + n4;
                arg4[0][n14] = (byte)(n6 * 3 + n11 + 8 >> 4);
                int n15 = arg3 * arg5 + ++n4;
                ++n4;
                arg4[0][n15] = (byte)(n6 * 3 + n8 + 7 >> 4);
                n11 = n6;
                n6 = n8;
                n12 = ++n3;
            }
            int n16 = arg3 * arg5 + n4;
            arg4[0][n16] = (byte)(n6 * 3 + n11 + 8 >> 4);
            int n17 = arg3 * arg5 + ++n4;
            ++arg5;
            arg4[0][n17] = (byte)(n6 * 4 + 7 >> 4);
            n2 = ++n;
        }
    }
}
