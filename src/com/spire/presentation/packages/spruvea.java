package com.spire.presentation.packages;

public class spruvea extends sprloea {
   private int spr_u201D_;
   private final int[] spr_u2031_;

   @Override
   public void spr_u2556__u00B6__uFEFF__u2014_/* $VF was: spr╖¶﻿— */() {
      this.spr_u201D_ = 0;
   }

   @Override
   public void spr_u25A0__u00A7__uFEFF__u2014_/* $VF was: spr■§﻿— */(byte[] abyte, int i, int j, int k) {
      int l;
      for (int i1 = l = 0; i1 < k; i1 = ++l) {
         int j1 = this.spr_u201D_ & 65535;
         int k1 = abyte[i] & 255;
         int l1 = (abyte[i + 1] & 255) << 8;
         i += 2;
         this.spr_u201D_ = j1 + (k1 | l1);
      }
   }

   public spruvea(int i, int j, int k, int[] aint, sprcrfa sprcrfa) {
      super(i, j, k, sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      this.spr_u2031_ = aint;
   }

   @Override
   public void spr_u00B6__u00B6__uFEFF__u2014_/* $VF was: spr¶¶﻿— */(int[] aint, int[] aint1, byte[] abyte, int i, int j, int k) {
      int l;
      for (int i1 = l = 0; i1 < k; i1 = ++l) {
         this.spr_u201D_ = (this.spr_u201D_ & 65535) + (abyte[i] & 255 | (abyte[i + 1] & 255) << 8);
         int object = aint1[0]++;
         int j1 = this.spr_u2031_[this.spr_u201D_ & 65535];
         i += 2;
         aint[object] = j1;
      }
   }
}
