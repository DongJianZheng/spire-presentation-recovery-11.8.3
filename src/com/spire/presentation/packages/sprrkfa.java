package com.spire.presentation.packages;

public class sprrkfa extends sprshfa {
   @Override
   public void spr_u250B__u201C__uFEFF__u2014_/* $VF was: spr┋“﻿— */(byte[] abyte, int i, int j, int k, int l, byte[] abyte1, int i1, int j1) {
      int k1;
      for (int i3 = k1 = 0; i3 < l; i3 = ++k1) {
         int l1 = i + this.spr_u00A9_ * k1;
         int i2 = k1 * j1 + i1;
         int j2 = l1;

         int k2;
         for (int l2 = k2 = 0; l2 < k; l2 = k2) {
            int j3 = abyte[j2] & 255;
            j2++;
            double d0 = 1.0 - j3 / 255.0;
            j3 = abyte[j2] & 255;
            j2++;
            double d1 = 1.0 - j3 / 255.0;
            j3 = abyte[j2] & 255;
            j2++;
            double d2 = 1.0 - j3 / 255.0;
            j3 = abyte[j2] & 255;
            j2++;
            double d3 = 1.0 - j3 / 255.0;
            double d4 = sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, 255.0 * (1.0 - d0) * (1.0 - d3)));
            double d5 = sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, 255.0 * (1.0 - d1) * (1.0 - d3)));
            double d6 = sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, 255.0 * (1.0 - d2) * (1.0 - d3)));
            int k3 = i2;
            double d7 = 0.2126 * d4;
            i2++;
            abyte1[k3] = (byte)(d7 + 0.7152 * d5 + 0.0722 * d6);
            j3 = i2++;
            k2++;
            abyte1[j3] = -1;
         }
      }
   }

      public sprrkfa(int arg0, int arg1, int arg2, com.spire.presentation.packages.sprkmfa arg3, com.spire.presentation.packages.sprcrfa arg4, com.spire.presentation.packages.sprkmfa arg5, int arg6) {
      com.spire.presentation.packages.sprcrfa recoveredValue0 = ((com.spire.presentation.packages.sprcrfa)(arg4)).spr_u215C__u2530_();
      super((int)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprkmfa)(arg3), (com.spire.presentation.packages.sprcrfa)(recoveredValue0), (com.spire.presentation.packages.sprkmfa)(arg5), (int)(arg6));
      return;
   }

}
