package com.spire.presentation.packages;

public class sprtffa extends sprojfa {
   private int[] spr_uFE3C_;
   private byte spr_u2023_;
   private static final int spr_u2013_ = 32768;
   private int[] spr_uFEFF__u2014_;
   private int[] spr_u00AC_;
   private static final int spr_uFE3B_ = 16;
   private final sprfkfa spr_u201D_ ;
   private int[] spr_u2031_;

   @Override
   public void spr_u2535__u201C__uFEFF__u2014_/* $VF was: spr┵“﻿— */(byte[] abyte, int i, int j, int k, int l, byte[] abyte1, int i1, int j1, int k1) {
      int l1;
      for (int i5 = l1 = 0; i5 < l; i5 = ++l1) {
         int i2 = i + this.spr_u00A9_ * l1;
         int j2 = l1 * j1 + i1;
         int k2 = k1;
         int l2 = this.spr_u201D_.spr_u258F__u00B6__uFEFF__u2014_/* $VF was: spr▏¶﻿— */();
         byte[] abyte2 = this.spr_u201D_.spr_u3004__u2557_/* $VF was: spr〄╗ */();
         int i3 = i2;

         int j3;
         for (int l4 = j3 = 0; l4 < k; l4 = ++j3) {
            byte b0 = abyte[i3];
            byte b1 = abyte[++i3];
            byte b2 = abyte[++i3];
            i3++;
            int k3 = sprgcfa.spr_u25CF__u2019__uFEFF__u2014_/* $VF was: spr●’﻿— */(b0, b1, b2) & 255;
            int l3 = sprgcfa.spr_u25A1__u2019__uFEFF__u2014_/* $VF was: spr□’﻿— */(b0, b1, b2) & 255;
            int i4 = sprgcfa.spr_u2046__u201C__uFEFF__u2014_/* $VF was: spr⁆“﻿— */(b0, b1, b2) & 255;
            int j4 = 0xFF000000 | k3 << 16 | l3 << 8 | i4;
            int k4;
            if ((k4 = this.spr_u203C_.spr_u00A9__u2019_/* $VF was: spr©’ */(j4)) > this.spr_u00B6_) {
               k4 = this.spr_u2046_;
            }

            byte b3 = (byte)(k4 << k2);
            this.spr_u2023_ = (byte)(this.spr_u2023_ & 0xFF | b3 & 0xFF);
            if ((k2 -= this.spr_u2020_) < 0 || j3 + 1 == k) {
               k2 = this.spr_u203B_;
               abyte1[j2++] = this.spr_u2023_;
               this.spr_u2023_ = 0;
            }
         }
      }
   }

      public sprtffa(int arg0, int arg1, int arg2, com.spire.presentation.packages.sprkmfa arg3, com.spire.presentation.packages.sprcrfa arg4, com.spire.presentation.packages.sprkmfa arg5, int arg6, com.spire.presentation.packages.sprvna arg7, int arg8) {
      com.spire.presentation.packages.sprcrfa recoveredValue0 = ((com.spire.presentation.packages.sprcrfa)(arg4)).spr_u215C__u2530_();
      super((int)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprkmfa)(arg3), (com.spire.presentation.packages.sprcrfa)(recoveredValue0), (com.spire.presentation.packages.sprkmfa)(arg5), (int)(arg6), (com.spire.presentation.packages.sprvna)(arg7), (int)(arg8));
      com.spire.presentation.packages.sprfkfa recoveredValue1 = com.spire.presentation.packages.spriifa.spr_u2520__u00B6__uFEFF__u2014_();
      this.spr_u201D_ = recoveredValue1;
      this.spr_u2533__u2019__uFEFF__u2014_();
      return;
   }



   private /* synthetic */ void spr_u2533__u2019__uFEFF__u2014_() {
        sprtffa sprtffa2 = this;
        sprtffa sprtffa3 = this;
        sprtffa3.spr_u00AC_ = new int[256];
        sprtffa3.spr_uFE3C_ = new int[256];
        sprtffa2.spr_uFEFF__u2014_ = new int[256];
        sprtffa2.spr_u2031_ = new int[256];
        int n = 0;
        int n2 = -128;
        int n3 = n;
        while (n3 < 255) {
            sprtffa sprtffa4 = this;
            sprtffa4.spr_u00AC_[n] = sprogfa.spr_u201D__u00B6__uFEFF__u2014_(sprtffa.spr_u3180__u2019__uFEFF__u2014_(1.402) * n2 + 32768, 16);
            sprtffa4.spr_uFE3C_[n] = sprogfa.spr_u201D__u00B6__uFEFF__u2014_(sprtffa.spr_u3180__u2019__uFEFF__u2014_(1.772) * n2 + 32768, 16);
            sprtffa4.spr_uFEFF__u2014_[n] = -sprtffa.spr_u3180__u2019__uFEFF__u2014_(0.71414) * n2;
            sprtffa4.spr_u2031_[n++] = -sprtffa.spr_u3180__u2019__uFEFF__u2014_(0.34414) * n2 + 32768;
            ++n2;
            n3 = n;
        }
    }


   private static /* synthetic */ int spr_u3180__u2019__uFEFF__u2014_(double value) {
      return (int)(value * 65536.0 + 0.5);
   }
}
