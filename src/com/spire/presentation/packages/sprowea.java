package com.spire.presentation.packages;

public class sprowea extends sprhrea {
   private int[] spr_u2031_;

   public int[] spr_u21AE__u00B6__uFEFF__u2014_/* $VF was: spr↮¶﻿— */() {
      return this.spr_u2031_;
   }

   public void spr_u3027__u00A7__uFEFF__u2014_/* $VF was: spr〧§﻿— */(int[] aint) {
      this.spr_u2031_ = aint;
   }

   @Override
   public byte[] spr_u2543__u00A7__uFEFF__u2014_/* $VF was: spr╃§﻿— */() {
      byte[] abyte1 = new byte[4 + this.spr_u2031_.length * 2];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprwofa.spr_u21C7__u2021__uFEFF__u2014_/* $VF was: spr⇇‡﻿— */(1749635924L, abyte, 0);
      byte b0 = 4;

      int i;
      for (int j = i = 0; j < this.spr_u2031_.length; b0 += 2) {
         sprwofa.spr_u253F__u201D__uFEFF__u2014_/* $VF was: spr┿”﻿— */(this.spr_u2031_[i], abyte, b0);
         j = ++i;
      }

      return abyte;
   }
}
