package com.spire.presentation.packages;

public class sproid implements sprfi {
   private int[] spr_u2031_;

   @Override
   public void spr_u2013__uFEFF__u2014_/* $VF was: spr–﻿— */(long i, byte[] abyte) {
      int[] aint = sprdnd.spr_u2327__uFE3C_/* $VF was: spr⌧︼ */();
      if (i > 0L) {
         int[] aint1 = sprzra.spr_u2247__u2021_/* $VF was: spr≇‡ */(this.spr_u2031_);

         do {
            if ((i & 1L) != 0L) {
               sprdnd.spr_u3004__u2021_/* $VF was: spr〄‡ */(aint, aint1);
            }

            sprdnd.spr_u3004__u2021_/* $VF was: spr〄‡ */(aint1, aint1);
         } while ((i >>>= 1) > 0L);
      }

      sprdnd.spr_u2589__uFE3B_/* $VF was: spr▉︻ */(aint, abyte);
   }

   @Override
   public void spr_u252F__uFEFF__u2014_/* $VF was: spr┯﻿— */(byte[] abyte) {
      this.spr_u2031_ = sprdnd.spr_u2514__uFE3C_/* $VF was: spr└︼ */(abyte);
   }
}
