package com.spire.presentation.packages;

public class sprutk implements sprfs {
   private long[] spr_u2031_;

   @Override
   public void spr_u2013__uFEFF__u2014_/* $VF was: spr–﻿— */(long i, byte[] abyte) {
      long[] along = sprrzk.spr_u25A7__uFE3C_/* $VF was: spr▧︼ */();
      if (i > 0L) {
         long[] along2 = new long[2];
         boolean flag = true;
         long[] along1 = along2;
         sprrzk.spr_u2046__u2326_/* $VF was: spr⁆⌦ */(this.spr_u2031_, along1);

         do {
            if ((i & 1L) != 0L) {
               sprrzk.spr_u2578__uFE3B_/* $VF was: spr╸︻ */(along, along1);
            }

            sprrzk.spr_u25A7__u2327_/* $VF was: spr▧⌧ */(along1, along1);
         } while ((i >>>= 1) > 0L);
      }

      sprrzk.spr_u254B__uFE3C_/* $VF was: spr╋︼ */(along, abyte);
   }

   @Override
   public void spr_u252F__uFEFF__u2014_/* $VF was: spr┯﻿— */(byte[] abyte) {
      this.spr_u2031_ = sprrzk.spr_u2553__uFE3B_/* $VF was: spr╓︻ */(abyte);
   }
}
