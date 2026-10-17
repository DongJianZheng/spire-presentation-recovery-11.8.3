package com.spire.presentation.packages;

public class sprcrea extends spryoea {
   public sprcrea(sprwfa sprwfa) {
      super(sprwfa);
   }

   @Override
   public byte[] spr_u252E__u00B6__uFEFF__u2014_/* $VF was: spr┮¶﻿— */(int[] aint) {
      byte[] abyte1 = new byte[aint.length * 4];
      byte b1 = 1;
      byte[] abyte = abyte1;
      byte b0 = 0;

      int i;
      for (int k = i = 0; k < aint.length; k = ++i) {
         int j = aint[i];
         abyte[b0 + 3] = (byte)(j >> 24 & 0xFF);
         abyte[b0] = (byte)(j >> 16 & 0xFF);
         abyte[b0 + 1] = (byte)(j >> 8 & 0xFF);
         int l = b0 + 2;
         b1 = (byte)(j & 0xFF);
         b0 += 4;
         abyte[l] = b1;
      }

      return abyte;
   }
}
