package com.spire.presentation.packages;

public class sprhbfa extends sprshfa {
   @Override
   public void spr_u250B__u201C__uFEFF__u2014_/* $VF was: spr┋“﻿— */(byte[] abyte, int i, int j, int k, int l, byte[] abyte1, int i1, int j1) {
      int k1 = this.spr_u2019_.spr_u2588__u00A7__uFEFF__u2014_/* $VF was: spr█§﻿— */();

      int l1;
      for (int j3 = l1 = 0; j3 < l; j3 = ++l1) {
         int i2 = i + this.spr_u00A9_ * l1;
         int j2 = l1 * j1 + i1;
         int k2 = i2;

         int l2;
         for (int i3 = l2 = 0; i3 < k; i3 = l2) {
            int k3 = abyte[k2] & 255;
            k2++;
            double d0 = 1.0 - k3 / 255.0;
            k3 = abyte[k2] & 255;
            k2++;
            double d1 = 1.0 - k3 / 255.0;
            k3 = abyte[k2] & 255;
            k2++;
            double d2 = 1.0 - k3 / 255.0;
            double d3;
            byte[] abyte2;
            if (sprrgga.spr_u215F__u252D_/* $VF was: spr⅟┭ */(
                  (d3 = sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(1.0, d0), d1), d2))
                     - 1.0
               )
               < 0.001) {
               d2 = 0.0;
               d1 = 0.0;
               d0 = 0.0;
               abyte2 = abyte1;
            } else {
               d0 = (d0 - d3) / (1.0 - d3);
               d1 = (d1 - d3) / (1.0 - d3);
               d2 = (d2 - d3) / (1.0 - d3);
               abyte2 = abyte1;
            }

            abyte2[j2++] = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, 255.0 * d0));
            abyte1[j2++] = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, 255.0 * d1));
            abyte1[j2++] = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, 255.0 * d2));
            k3 = j2++;
            byte b0 = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, 255.0 * d3));
            l2++;
            abyte1[k3] = b0;
         }
      }
   }

      public sprhbfa(int arg0, int arg1, int arg2, com.spire.presentation.packages.sprkmfa arg3, com.spire.presentation.packages.sprcrfa arg4, com.spire.presentation.packages.sprkmfa arg5, int arg6) {
      com.spire.presentation.packages.sprcrfa recoveredValue0 = ((com.spire.presentation.packages.sprcrfa)(arg4)).spr_u215C__u2530_();
      super((int)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprkmfa)(arg3), (com.spire.presentation.packages.sprcrfa)(recoveredValue0), (com.spire.presentation.packages.sprkmfa)(arg5), (int)(arg6));
      return;
   }

}
