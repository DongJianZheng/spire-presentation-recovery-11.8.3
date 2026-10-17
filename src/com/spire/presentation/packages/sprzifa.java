package com.spire.presentation.packages;

public class sprzifa extends sprjhea {
   public sprzifa(sprwfa sprwfa) {
      this.spr_u2031_ = sprwfa;
      this.spr_u201D_ = sprkmfa.spr_u253D__u201C__uFEFF__u2014_/* $VF was: spr┽“﻿— */();
   }

   @Override
   public void spr_u224B__u00A9__uFEFF__u2014_/* $VF was: spr≋©﻿— */(int[] aint, byte[] abyte) {
      int i = 0;

      int j;
      for (int i1 = j = 0; i1 < aint.length; i1 = j) {
         int k;
         byte b0 = (byte)((k = aint[j]) >> 16 & 0xFF);
         byte b1 = (byte)(k >> 8 & 0xFF);
         byte b2 = (byte)(k & 0xFF);
         double d0 = 1.0 - (b0 & 0xFF) / 255.0;
         double d1 = 1.0 - (b1 & 0xFF) / 255.0;
         double d2 = 1.0 - (b2 & 0xFF) / 255.0;
         double d3;
         byte[] abyte1;
         if (sprrgga.spr_u215F__u252D_/* $VF was: spr⅟┭ */(
               (d3 = sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(1.0, d0), d1), d2))
                  - 1.0
            )
            < 0.001) {
            d2 = 0.0;
            d1 = 0.0;
            d0 = 0.0;
            abyte1 = abyte;
         } else {
            d0 = (d0 - d3) / (1.0 - d3);
            d1 = (d1 - d3) / (1.0 - d3);
            d2 = (d2 - d3) / (1.0 - d3);
            abyte1 = abyte;
         }

         abyte1[i++] = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, 255.0 * (1.0 - d0) * (1.0 - d3)));
         abyte[i++] = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, 255.0 * (1.0 - d1) * (1.0 - d3)));
         abyte[i++] = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, 255.0 * (1.0 - d2) * (1.0 - d3)));
         int l = i++;
         byte b3 = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, 255.0 * (1.0 - d3)));
         j++;
         abyte[l] = b3;
      }
   }
}
