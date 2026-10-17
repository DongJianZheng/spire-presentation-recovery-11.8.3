package com.spire.presentation.packages;

public class sprhwea extends spryoea {
   private final sprvna spr_u201D_;
   private final sproqfa spr_u2031_;

   @Override
   public byte[] spr_u252E__u00B6__uFEFF__u2014_/* $VF was: spr┮¶﻿— */(int[] aint) {
      byte[] abyte1 = new byte[aint.length];
      byte b0 = 1;
      byte[] abyte = abyte1;

      int i;
      for (int j = i = 0; j < aint.length; j = i) {
         int k = i;
         b0 = (byte)this.spr_u2031_.spr_u00A9__u2019_/* $VF was: spr©’ */(aint[i]);
         i++;
         abyte[k] = b0;
      }

      return abyte;
   }

   public sprhwea(sprwfa sprwfa, sprvna sprvna) {
      super(sprwfa);
      this.spr_u201D_ = sprvna;
      this.spr_u2031_ = new sproqfa(sprvna);
   }
}
