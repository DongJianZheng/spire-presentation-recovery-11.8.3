package com.spire.presentation.packages;

public class sprkyea extends sprznea {
   private final byte[] spr_u2031_;

   @Override
   public void spr_u222D_/* $VF was: spr∭ */() {
      int i;
      for (int j = i = 0; j < this.spr_u2031_.length; j = i) {
         this.spr_u2031_[i++] = 0;
      }

      super.spr_u222D_/* $VF was: spr∭ */();
   }

   @Override
   public void spr_u2522__u2018_/* $VF was: spr┢‘ */(byte[] abyte, int i, int j, int k) {
      int[] aint1 = new int[1];
      boolean flag = true;
      aint1[0] = i;
      int[] aint = aint1;
      this.spr_u25A5__u00A7__uFEFF__u2014_/* $VF was: spr▥§﻿— */(null, abyte, aint, j, k);
      i = aint1[0];
   }

   @Override
   public void spr_u2122__u00B6__uFEFF__u2014_/* $VF was: spr™¶﻿— */(int i, byte j) {
      this.spr_u2031_[i] = (byte)j;
   }

   public sprkyea(int[] aint, double[] adouble) {
      super(aint, adouble);
      byte[] abyte = new byte[aint.length];
      boolean flag = true;
      this.spr_u2031_ = abyte;
   }

   @Override
   public int spr_u258E__u00A7__uFEFF__u2014_/* $VF was: spr▎§﻿— */(int i) {
      return this.spr_u2031_[i] & 0xFF;
   }
}
