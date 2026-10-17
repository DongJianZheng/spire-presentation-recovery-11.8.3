package com.spire.presentation.packages;

public class spruifa extends sprjhea {
   private static final int spr_u2021_ = 1536;
   private static final int spr_u2022_ = 1280;
   private static final int spr_u00AE_ = 256;
   private static final int spr_u00A9_ = 2048;
   private static final int spr_u2019_ = 768;
   private static final int spr_u00B6_ = 32768;
   private static final int spr_u201C_ = 8388608;
   private static final int spr_u2018_ = 1792;
   private static final int spr_u2020_ = 1024;
   private static final int spr_u2026_ = 16;
   private final int[] spr_u203C_;
   private static final int spr_static_spr_u201D_ = 0;
   private static final int spr_static_spr_u2031_ = 512;

   public spruifa(sprwfa sprwfa) {
      super();
      int k = 0;
      this.spr_u2031_ = sprwfa;
      this.spr_u201D_ = sprkmfa.spr_u222F__u201C__uFEFF__u2014_/* $VF was: spr∯“﻿— */();
      int[] aint1 = new int[2048];
      boolean flag = true;
      this.spr_u203C_ = aint1;

      for (int i = 0; k <= 255; k = i) {
         this.spr_u203C_[i + 0] = spr_u253A__u00B6__uFEFF__u2014_/* $VF was: spr┺¶﻿— */(0.299) * i;
         this.spr_u203C_[i + 256] = spr_u253A__u00B6__uFEFF__u2014_/* $VF was: spr┺¶﻿— */(0.587) * i;
         this.spr_u203C_[i + 512] = spr_u253A__u00B6__uFEFF__u2014_/* $VF was: spr┺¶﻿— */(0.114) * i + 32768;
         this.spr_u203C_[i + 768] = -spr_u253A__u00B6__uFEFF__u2014_/* $VF was: spr┺¶﻿— */(0.16874) * i;
         this.spr_u203C_[i + 1024] = -spr_u253A__u00B6__uFEFF__u2014_/* $VF was: spr┺¶﻿— */(0.33126) * i;
         this.spr_u203C_[i + 1280] = spr_u253A__u00B6__uFEFF__u2014_/* $VF was: spr┺¶﻿— */(0.5) * i + 8388608 + 32768 - 1;
         this.spr_u203C_[i + 1536] = -spr_u253A__u00B6__uFEFF__u2014_/* $VF was: spr┺¶﻿— */(0.41869) * i;
         int[] aint = this.spr_u203C_;
         int l = i + 1792;
         int j = -spr_u253A__u00B6__uFEFF__u2014_/* $VF was: spr┺¶﻿— */(0.08131) * i;
         i++;
         aint[l] = j;
      }
   }

   @Override
   public void spr_u224B__u00A9__uFEFF__u2014_/* $VF was: spr≋©﻿— */(int[] aint, byte[] abyte) {
      int i = 0;

      int j;
      for (int l = j = 0; l < aint.length; l = j) {
         int k;
         byte b0 = (byte)((k = aint[j]) >> 16 & 0xFF);
         byte b1 = (byte)(k >> 8 & 0xFF);
         byte b2 = (byte)(k & 0xFF);
         int i1 = i++;
         byte b3 = (byte)(this.spr_u203C_[(b0 & 255) + 0] + this.spr_u203C_[(b1 & 255) + 256] + this.spr_u203C_[(b2 & 255) + 512] >> 16);
         j++;
         abyte[i1] = b3;
      }
   }

   
       private static /* synthetic */ int spr_u253A__u00B6__uFEFF__u2014_(double arg0) {
           return (int)(arg0 * 65536.0 + 0.5);
       }
}
