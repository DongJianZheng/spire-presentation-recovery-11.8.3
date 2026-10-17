package com.spire.presentation.packages;

public class sprzkfa extends sprshfa {
   private static final int spr_u00B6_ = 31;
   private static final int spr_u201D_ = 4;

   @Override
   public void spr_u250B__u201C__uFEFF__u2014_/* $VF was: spr┋“﻿— */(byte[] abyte, int i, int j, int k, int l, byte[] abyte1, int i1, int j1) {
      int k1;
      for (int j3 = k1 = 0; j3 < l; j3 = ++k1) {
         int l1 = i + this.spr_u00A9_ * k1;
         int i2 = k1 * j1 + i1;

         int j2;
         for (int i3 = j2 = 0; i3 < k; i3 = j2) {
            int k2 = j2 * 4 + l1;
            int k3 = abyte[k2] & 255;
            k2++;
            double d0 = 1.0 - k3 / 255.0;
            k3 = abyte[k2] & 255;
            k2++;
            double d1 = 1.0 - k3 / 255.0;
            k3 = abyte[k2] & 255;
            k2++;
            double d2 = 1.0 - k3 / 255.0;
            double d3 = 1.0 - (abyte[k2] & 0xFF) / 255.0;
            byte b0 = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, 255.0 * (1.0 - d0) * (1.0 - d3)));
            byte b1 = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, 255.0 * (1.0 - d1) * (1.0 - d3)));
            byte b2 = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, 255.0 * (1.0 - d2) * (1.0 - d3)));
            int l2 = 31 & (int)((b2 & 0xFF) / 8.225806451612904 + 0.5)
               | (31 & (int)((b1 & 0xFF) / 8.225806451612904 + 0.5)) << 5
               | (31 & (int)((b0 & 0xFF) / 8.225806451612904 + 0.5)) << 10;
            int l3 = i2;
            int i4 = l2 & 0xFF;
            i2++;
            abyte1[l3] = (byte)i4;
            k3 = i2;
            l3 = l2 & 0xFF00;
            i2++;
            byte b3 = (byte)(l3 >> 8);
            j2++;
            abyte1[k3] = b3;
         }
      }
   }

      public sprzkfa(int arg0, int arg1, int arg2, com.spire.presentation.packages.sprkmfa arg3, com.spire.presentation.packages.sprcrfa arg4, com.spire.presentation.packages.sprkmfa arg5, int arg6) {
      com.spire.presentation.packages.sprcrfa recoveredValue0 = ((com.spire.presentation.packages.sprcrfa)(arg4)).spr_u215C__u2530_();
      super((int)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprkmfa)(arg3), (com.spire.presentation.packages.sprcrfa)(recoveredValue0), (com.spire.presentation.packages.sprkmfa)(arg5), (int)(arg6));
      return;
   }

}
