package com.spire.presentation.packages;

public class sprzvea extends sprlyea {
   private byte spr_u2026_;
   private byte spr_u203C_;
   private byte spr_u201D_;
   private byte spr_u2031_;

   public sprzvea(int i, int j, int k, sprcrfa sprcrfa) {
      super(i, j, k, sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
   }

   @Override
   public void spr_u25A0__u00A7__uFEFF__u2014_/* $VF was: spr■§﻿— */(byte[] abyte, int i, int j, int k) {
      int l;
      for (int i1 = l = 0; i1 < k; i1 = l) {
         this.spr_u2026_ = (byte)((abyte[i] & 255) + (this.spr_u2026_ & 255));
         this.spr_u2031_ = (byte)((abyte[i + 1] & 255) + (this.spr_u2031_ & 255));
         this.spr_u201D_ = (byte)((abyte[i + 2] & 255) + (this.spr_u201D_ & 255));
         this.spr_u203C_ = (byte)((abyte[i + 3] & 255) + (this.spr_u203C_ & 255));
         l++;
         i += this.spr_u2031_;
      }
   }

   @Override
   public void spr_u2556__u00B6__uFEFF__u2014_/* $VF was: spr╖¶﻿— */() {
      this.spr_u2026_ = 0;
      this.spr_u2031_ = 0;
      this.spr_u201D_ = 0;
      this.spr_u203C_ = 0;
   }

   @Override
   public void spr_u00B6__u00B6__uFEFF__u2014_/* $VF was: spr¶¶﻿— */(int[] aint, int[] aint1, byte[] abyte, int i, int j, int k) {
      int l;
      for (int i1 = l = 0; i1 < k; i1 = l) {
         this.spr_u2026_ = (byte)((abyte[i] & 255) + (this.spr_u2026_ & 255));
         this.spr_u2031_ = (byte)((abyte[i + 1] & 255) + (this.spr_u2031_ & 255));
         this.spr_u201D_ = (byte)((abyte[i + 2] & 255) + (this.spr_u201D_ & 255));
         this.spr_u203C_ = (byte)((abyte[i + 3] & 255) + (this.spr_u203C_ & 255));
         byte b0 = (byte)(255.0 * (1.0 - (this.spr_u2026_ & 0xFF) / 255.0) * (1.0 - (this.spr_u203C_ & 0xFF) / 255.0));
         byte b1 = (byte)(255.0 * (1.0 - (this.spr_u2031_ & 0xFF) / 255.0) * (1.0 - (this.spr_u203C_ & 0xFF) / 255.0));
         byte b2 = (byte)(255.0 * (1.0 - (this.spr_u201D_ & 0xFF) / 255.0) * (1.0 - (this.spr_u203C_ & 0xFF) / 255.0));
         aint[aint1[0]++] = 0xFF000000 | (b0 & 255) << 16 | (b1 & 255) << 8 | b2 & 255;
         l++;
         i += this.spr_u2031_;
      }
   }
}
