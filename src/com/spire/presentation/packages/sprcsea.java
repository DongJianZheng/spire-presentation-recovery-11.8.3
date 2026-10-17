package com.spire.presentation.packages;

public class sprcsea extends spryoea {
   @Override
   public byte[] spr_u252E__u00B6__uFEFF__u2014_/* $VF was: spr┮¶﻿— */(int[] aint) {
      byte[] abyte1 = new byte[aint.length * 2];
      byte b1 = 1;
      byte[] abyte = abyte1;
      byte b0 = 0;

      int i;
      for (int k1 = i = 0; k1 < aint.length; k1 = ++i) {
         int j;
         int k = (j = aint[i]) >> 24 & 0xFF;
         int l = j >> 16 & 0xFF;
         int i1 = j >> 8 & 0xFF;
         int j1 = j & 0xFF;
         abyte[b0] = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, 0.21 * l + 0.71 * i1 + 0.07 * j1));
         int l1 = b0 + 1;
         b1 = (byte)k;
         b0 += 2;
         abyte[l1] = b1;
      }

      return abyte;
   }

   public sprcsea(sprwfa sprwfa) {
      super(sprwfa);
   }
}
