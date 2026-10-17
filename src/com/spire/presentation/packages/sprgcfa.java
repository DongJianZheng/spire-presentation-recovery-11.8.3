package com.spire.presentation.packages;

public class sprgcfa extends sprshfa {
   private static final int spr_u2019_ = 32768;
   private static final int spr_u00B6_ = 16;
   private int[] spr_u2020_;
   private final sprfkfa spr_u2026_ ;
   private int[] spr_u203C_;
   private int[] spr_u201D_;
   private int[] spr_u2031_;

   public static byte spr_u2046__u201C__uFEFF__u2014_/* $VF was: spr⁆“﻿— */(byte i, byte j, byte k) {
      float f = (i & 0xFF) + 1.772F * ((j & 0xFF) - 128);
      return (byte)(0xFF & (f < 0.0F ? 0 : (f > 255.0F ? 255 : (int)(f + 0.5F))));
   }

      public sprgcfa(int arg0, int arg1, int arg2, com.spire.presentation.packages.sprkmfa arg3, com.spire.presentation.packages.sprcrfa arg4, com.spire.presentation.packages.sprkmfa arg5, int arg6) {
      com.spire.presentation.packages.sprcrfa recoveredValue0 = ((com.spire.presentation.packages.sprcrfa)(arg4)).spr_u215C__u2530_();
      super((int)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprkmfa)(arg3), (com.spire.presentation.packages.sprcrfa)(recoveredValue0), (com.spire.presentation.packages.sprkmfa)(arg5), (int)(arg6));
      com.spire.presentation.packages.sprfkfa recoveredValue1 = com.spire.presentation.packages.spriifa.spr_u2520__u00B6__uFEFF__u2014_();
      this.spr_u2026_ = recoveredValue1;
      this.spr_u2533__u2019__uFEFF__u2014_();
      return;
   }


   @Override
   public void spr_u250B__u201C__uFEFF__u2014_/* $VF was: spr┋“﻿— */(byte[] abyte, int i, int j, int k, int l, byte[] abyte1, int i1, int j1) {
      int k1 = this.spr_u2026_.spr_u258F__u00B6__uFEFF__u2014_/* $VF was: spr▏¶﻿— */();
      byte[] abyte2 = this.spr_u2026_.spr_u3004__u2557_/* $VF was: spr〄╗ */();
      int l1 = 0;

      byte b0;
      for (byte b4 = b0 = 0; b4 < abyte.length; b4 = b0) {
         byte b1 = abyte[b0];
         byte b2 = abyte[b0 + 1];
         byte b3 = abyte[b0 + 2];
         abyte1[l1++] = spr_u25CF__u2019__uFEFF__u2014_/* $VF was: spr●’﻿— */(b1, b2, b3);
         abyte1[l1++] = spr_u25A1__u2019__uFEFF__u2014_/* $VF was: spr□’﻿— */(b1, b2, b3);
         abyte1[l1++] = spr_u2046__u201C__uFEFF__u2014_/* $VF was: spr⁆“﻿— */(b1, b2, b3);
         int i2 = l1++;
         b0 += 3;
         abyte1[i2] = -1;
      }
   }

   public static byte spr_u25A1__u2019__uFEFF__u2014_/* $VF was: spr□’﻿— */(byte i, byte j, byte k) {
      float f = (i & 0xFF) - 0.34414F * ((j & 0xFF) - 128) - 0.71414F * ((k & 0xFF) - 128);
      return (byte)(0xFF & (f < 0.0F ? 0 : (f > 255.0F ? 255 : (int)(f + 0.5F))));
   }

   public static byte spr_u25CF__u2019__uFEFF__u2014_/* $VF was: spr●’﻿— */(byte i, byte j, byte k) {
      float f = (i & 0xFF) + 1.402F * ((k & 0xFF) - 128);
      return (byte)(0xFF & (f < 0.0F ? 0 : (f > 255.0F ? 255 : (int)(f + 0.5F))));
   }


   private /* synthetic */ void spr_u2533__u2019__uFEFF__u2014_() {
        sprgcfa sprgcfa2 = this;
        sprgcfa sprgcfa3 = this;
        sprgcfa3.spr_u203C_ = new int[256];
        sprgcfa3.spr_u2031_ = new int[256];
        sprgcfa2.spr_u201D_ = new int[256];
        sprgcfa2.spr_u2020_ = new int[256];
        int n = 0;
        int n2 = -128;
        int n3 = n;
        while (n3 < 255) {
            sprgcfa sprgcfa4 = this;
            sprgcfa4.spr_u203C_[n] = sprogfa.spr_u201D__u00B6__uFEFF__u2014_(sprgcfa.spr_u253A__u00B6__uFEFF__u2014_(1.402) * n2 + 32768, 16);
            sprgcfa4.spr_u2031_[n] = sprogfa.spr_u201D__u00B6__uFEFF__u2014_(sprgcfa.spr_u253A__u00B6__uFEFF__u2014_(1.772) * n2 + 32768, 16);
            sprgcfa4.spr_u201D_[n] = -sprgcfa.spr_u253A__u00B6__uFEFF__u2014_(0.71414) * n2;
            sprgcfa4.spr_u2020_[n++] = -sprgcfa.spr_u253A__u00B6__uFEFF__u2014_(0.34414) * n2 + 32768;
            ++n2;
            n3 = n;
        }
    }


   private static /* synthetic */ int spr_u253A__u00B6__uFEFF__u2014_(double value) {
      return (int)(value * 65536.0 + 0.5);
   }
}
