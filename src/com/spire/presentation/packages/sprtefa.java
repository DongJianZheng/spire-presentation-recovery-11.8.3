package com.spire.presentation.packages;

public class sprtefa extends sprshfa {
   private static final int spr_u201D_ = 4;

   @Override
   public void spr_u250B__u201C__uFEFF__u2014_/* $VF was: spr┋“﻿— */(byte[] abyte, int i, int j, int k, int l, byte[] abyte1, int i1, int j1) {
      int k1;
      for (int j3 = k1 = 0; j3 < l; j3 = ++k1) {
         int l1 = i + this.spr_u00A9_ * k1;
         int i2 = k1 * j1 + i1;
         int j2 = l1;

         int k2;
         for (int l2 = k2 = 0; l2 < k; l2 = k2) {
            byte b0 = abyte[j2];
            byte b1 = abyte[++j2];
            byte b2 = abyte[++j2];
            j2++;
            j2++;
            double d0 = 1.0 - (b2 & 0xFF) / 255.0;
            double d1 = 1.0 - (b1 & 0xFF) / 255.0;
            double d2 = 1.0 - (b0 & 0xFF) / 255.0;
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

            abyte2[i2++] = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, 255.0 * d0));
            abyte1[i2++] = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, 255.0 * d1));
            abyte1[i2++] = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, 255.0 * d2));
            int i3 = i2++;
            byte b3 = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, 255.0 * d3));
            k2++;
            abyte1[i3] = b3;
         }
      }
   }

      public sprtefa(int arg0, int arg1, int arg2, com.spire.presentation.packages.sprkmfa arg3, com.spire.presentation.packages.sprcrfa arg4, com.spire.presentation.packages.sprkmfa arg5, int arg6) {
      com.spire.presentation.packages.sprcrfa recoveredValue0 = ((com.spire.presentation.packages.sprcrfa)(arg4)).spr_u215C__u2530_();
      super((int)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprkmfa)(arg3), (com.spire.presentation.packages.sprcrfa)(recoveredValue0), (com.spire.presentation.packages.sprkmfa)(arg5), (int)(arg6));
      return;
   }

}
