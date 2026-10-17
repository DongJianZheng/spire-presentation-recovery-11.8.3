package com.spire.presentation.packages;

public class sprgrfa extends sprshfa {
   @Override
   public void spr_u250B__u201C__uFEFF__u2014_/* $VF was: spr┋“﻿— */(byte[] abyte, int i, int j, int k, int l, byte[] abyte1, int i1, int j1) {
      int k1;
      for (int j3 = k1 = 0; j3 < l; j3 = ++k1) {
         int l1 = i + this.spr_u00A9_ * k1;
         int i2 = k1 * j1 + i1;

         int j2;
         for (int l2 = j2 = 0; l2 < k; l2 = j2) {
            int k2 = j2 + l1;
            byte b0;
            double d0 = ((b0 = abyte[k2]) & 0xFF) / 255.0;
            double d1 = (b0 & 0xFF) / 255.0;
            double d2 = (b0 & 0xFF) / 255.0;
            double d3;
            byte[] abyte2;
            if (sprrgga.spr_u215F__u252D_/* $VF was: spr⅟┭ */(
                  (d3 = sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(1.0, d1), d2), d0))
                     - 1.0
               )
               < 0.001) {
               d0 = 0.0;
               d2 = 0.0;
               d1 = 0.0;
               abyte2 = abyte1;
            } else {
               d1 = (d1 - d3) / (1.0 - d3);
               d2 = (d2 - d3) / (1.0 - d3);
               d0 = (d0 - d3) / (1.0 - d3);
               abyte2 = abyte1;
            }

            abyte2[i2++] = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, 255.0 * d1));
            abyte1[i2++] = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, 255.0 * d2));
            abyte1[i2++] = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, 255.0 * d0));
            int i3 = i2++;
            byte b1 = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, 255.0 * d3));
            j2++;
            abyte1[i3] = b1;
         }
      }
   }

      public sprgrfa(int arg0, int arg1, int arg2, com.spire.presentation.packages.sprkmfa arg3, com.spire.presentation.packages.sprcrfa arg4, com.spire.presentation.packages.sprkmfa arg5, int arg6) {
      com.spire.presentation.packages.sprcrfa recoveredValue0 = ((com.spire.presentation.packages.sprcrfa)(arg4)).spr_u215C__u2530_();
      super((int)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprkmfa)(arg3), (com.spire.presentation.packages.sprcrfa)(recoveredValue0), (com.spire.presentation.packages.sprkmfa)(arg5), (int)(arg6));
      return;
   }

}
