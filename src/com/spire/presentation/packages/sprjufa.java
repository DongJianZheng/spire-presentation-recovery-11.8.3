package com.spire.presentation.packages;

public class sprjufa extends sprshfa {
      public sprjufa(int arg0, int arg1, int arg2, com.spire.presentation.packages.sprkmfa arg3, com.spire.presentation.packages.sprcrfa arg4, com.spire.presentation.packages.sprkmfa arg5, int arg6) {
      com.spire.presentation.packages.sprcrfa recoveredValue0 = ((com.spire.presentation.packages.sprcrfa)(arg4)).spr_u215C__u2530_();
      super((int)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprkmfa)(arg3), (com.spire.presentation.packages.sprcrfa)(recoveredValue0), (com.spire.presentation.packages.sprkmfa)(arg5), (int)(arg6));
      return;
   }


   @Override
   public void spr_u250B__u201C__uFEFF__u2014_/* $VF was: spr┋“﻿— */(byte[] abyte, int i, int j, int k, int l, byte[] abyte1, int i1, int j1) {
      byte b0 = 0;

      byte b1;
      for (byte b2 = b1 = 0; b2 < abyte.length; b2 = b1) {
         abyte1[b0] = abyte[b1];
         abyte1[b0 + 1] = -128;
         int k1 = b0 + 2;
         b0 += 3;
         abyte1[k1] = -128;
         b1 += 2;
      }
   }
}
