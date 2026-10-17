package com.spire.presentation.packages;

public class sprakea extends sprjhea {
   @Override
   public void spr_u224B__u00A9__uFEFF__u2014_/* $VF was: spr≋©﻿— */(int[] aint, byte[] abyte) {
      int i = 0;

      int j;
      for (int l = j = 0; l < aint.length; l = j) {
         int k;
         byte b0 = (byte)((k = aint[j]) >> 24 & 0xFF);
         byte b1 = (byte)(k >> 16 & 0xFF);
         byte b2 = (byte)(k >> 8 & 0xFF);
         byte b3 = (byte)(k & 0xFF);
         abyte[i++] = b0;
         abyte[i++] = b1;
         abyte[i++] = b2;
         int i1 = i++;
         j++;
         abyte[i1] = b3;
      }
   }

   public sprakea(sprwfa sprwfa, sprkmfa sprkmfa) {
      this.spr_u2031_ = sprwfa;
      this.spr_u201D_ = sprkmfa;
   }
}
