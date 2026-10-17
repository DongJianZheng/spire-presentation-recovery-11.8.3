package com.spire.presentation.packages;

public class sprwffa extends sprshfa {
   private int[] spr_u00A7_;
   private static final int spr_u2046_ = 32768;
   private int[] spr_u2019_;
   private static final int spr_u00B6_ = 16;
   private int[] spr_u203C_;
   private int[] spr_u201D_;
   private final sprfkfa spr_u2031_ ;

   @Override
   public void spr_u250B__u201C__uFEFF__u2014_/* $VF was: spr┋“﻿— */(byte[] abyte, int i, int j, int k, int l, byte[] abyte1, int i1, int j1) {
      int k1 = this.spr_u2031_.spr_u258F__u00B6__uFEFF__u2014_/* $VF was: spr▏¶﻿— */();
      byte[] abyte2 = this.spr_u2031_.spr_u3004__u2557_/* $VF was: spr〄╗ */();
      int l1 = 0;

      byte b0;
      for (byte b5 = b0 = 0; b5 < abyte.length; b5 = b0) {
         byte b1 = abyte[b0];
         byte b2 = abyte[b0 + 1];
         byte b3 = abyte[b0 + 2];
         abyte1[l1++] = sprgcfa.spr_u25CF__u2019__uFEFF__u2014_/* $VF was: spr●’﻿— */(b1, b2, b3);
         abyte1[l1++] = sprgcfa.spr_u25A1__u2019__uFEFF__u2014_/* $VF was: spr□’﻿— */(b1, b2, b3);
         int i2 = l1++;
         byte b4 = sprgcfa.spr_u2046__u201C__uFEFF__u2014_/* $VF was: spr⁆“﻿— */(b1, b2, b3);
         b0 += 3;
         abyte1[i2] = b4;
      }
   }

      public sprwffa(int arg0, int arg1, int arg2, com.spire.presentation.packages.sprkmfa arg3, com.spire.presentation.packages.sprcrfa arg4, com.spire.presentation.packages.sprkmfa arg5, int arg6) {
      com.spire.presentation.packages.sprcrfa recoveredValue0 = ((com.spire.presentation.packages.sprcrfa)(arg4)).spr_u215C__u2530_();
      super((int)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprkmfa)(arg3), (com.spire.presentation.packages.sprcrfa)(recoveredValue0), (com.spire.presentation.packages.sprkmfa)(arg5), (int)(arg6));
      com.spire.presentation.packages.sprfkfa recoveredValue1 = com.spire.presentation.packages.spriifa.spr_u2520__u00B6__uFEFF__u2014_();
      this.spr_u2031_ = recoveredValue1;
      this.spr_u2533__u2019__uFEFF__u2014_();
      return;
   }



   private /* synthetic */ void spr_u2533__u2019__uFEFF__u2014_() {
        sprwffa sprwffa2 = this;
        sprwffa sprwffa3 = this;
        sprwffa3.spr_u201D_ = new int[256];
        sprwffa3.spr_u2019_ = new int[256];
        sprwffa2.spr_u203C_ = new int[256];
        sprwffa2.spr_u00A7_ = new int[256];
        int n = 0;
        int n2 = -128;
        int n3 = n;
        while (n3 < 255) {
            sprwffa sprwffa4 = this;
            sprwffa4.spr_u201D_[n] = sprogfa.spr_u201D__u00B6__uFEFF__u2014_(sprwffa.spr_u253A__u00B6__uFEFF__u2014_(1.402) * n2 + 32768, 16);
            sprwffa4.spr_u2019_[n] = sprogfa.spr_u201D__u00B6__uFEFF__u2014_(sprwffa.spr_u253A__u00B6__uFEFF__u2014_(1.772) * n2 + 32768, 16);
            sprwffa4.spr_u203C_[n] = -sprwffa.spr_u253A__u00B6__uFEFF__u2014_(0.71414) * n2;
            sprwffa4.spr_u00A7_[n++] = -sprwffa.spr_u253A__u00B6__uFEFF__u2014_(0.34414) * n2 + 32768;
            ++n2;
            n3 = n;
        }
    }


   private static /* synthetic */ int spr_u253A__u00B6__uFEFF__u2014_(double value) {
      return (int)(value * 65536.0 + 0.5);
   }
}
