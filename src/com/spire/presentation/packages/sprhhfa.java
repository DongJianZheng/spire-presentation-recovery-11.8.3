package com.spire.presentation.packages;

public class sprhhfa extends sprshfa {
      public sprhhfa(int arg0, int arg1, int arg2, com.spire.presentation.packages.sprkmfa arg3, com.spire.presentation.packages.sprcrfa arg4, com.spire.presentation.packages.sprkmfa arg5, int arg6) {
      com.spire.presentation.packages.sprcrfa recoveredValue0 = ((com.spire.presentation.packages.sprcrfa)(arg4)).spr_u215C__u2530_();
      super((int)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprkmfa)(arg3), (com.spire.presentation.packages.sprcrfa)(recoveredValue0), (com.spire.presentation.packages.sprkmfa)(arg5), (int)(arg6));
      return;
   }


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
            byte b0 = abyte[k2];
            byte b1 = abyte[++k2];
            byte b2 = abyte[++k2];
            byte b3 = abyte[++k2];
            k2++;
            double d0 = 255.0 - ((b0 & 0xFF) + (b2 & 0xFF) * 1.402 - 179.456);
            double d1 = 255.0 - ((b0 & 0xFF) - 0.34414 * (b1 & 0xFF) - 0.71414 * (b2 & 0xFF) + 135.45984);
            double d2 = 255.0 - ((b0 & 0xFF) + 1.7718 * (b1 & 0xFF) - 226.816);
            abyte1[j2++] = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, d0));
            abyte1[j2++] = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, d1));
            abyte1[j2++] = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, d2));
            int k3 = j2++;
            l2++;
            abyte1[k3] = b3;
         }
      }
   }
}
