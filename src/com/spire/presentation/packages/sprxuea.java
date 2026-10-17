package com.spire.presentation.packages;

public class sprxuea extends spryoea {
   public sprxuea(sprwfa sprwfa) {
      super(sprwfa);
   }

   @Override
   public byte[] spr_u252E__u00B6__uFEFF__u2014_/* $VF was: spr┮¶﻿— */(int[] aint) {
      byte[] abyte1 = new byte[aint.length];
      byte b0 = 1;
      byte[] abyte = abyte1;

      int i;
      for (int j1 = i = 0; j1 < aint.length; j1 = i) {
         int j;
         int k = (j = aint[i]) >> 16 & 0xFF;
         int l = j >> 8 & 0xFF;
         int i1 = j & 0xFF;
         int k1 = i;
         b0 = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, 0.21 * k + 0.71 * l + 0.07 * i1));
         i++;
         abyte[k1] = b0;
      }

      return abyte;
   }
}
