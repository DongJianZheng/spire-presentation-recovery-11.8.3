package com.spire.presentation.packages;

public class sprdgfa extends sprjhea {
   @Override
   public void spr_u224B__u00A9__uFEFF__u2014_/* $VF was: spr≋©﻿— */(int[] aint, byte[] abyte) {
      int i = 0;

      int j;
      for (int l = j = 0; l < aint.length; l = j) {
         int k;
         byte b0 = (byte)((k = aint[j]) >> 16 & 0xFF);
         byte b1 = (byte)(k >> 8 & 0xFF);
         byte b2 = (byte)(k & 0xFF);
         abyte[i++] = b0;
         abyte[i++] = b1;
         int i1 = i++;
         j++;
         abyte[i1] = b2;
      }
   }

   public sprdgfa(sprwfa sprwfa) {
      this.spr_u2031_ = sprwfa;
      this.spr_u201D_ = sprkmfa.spr_u2539__u2019__uFEFF__u2014_/* $VF was: spr┹’﻿— */();
   }
}
