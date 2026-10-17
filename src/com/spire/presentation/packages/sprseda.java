package com.spire.presentation.packages;

public class sprseda implements sprdka {
   private byte[] spr_u2031_;

   @Override
   public void spr_u252F__uFEFF__u2014_/* $VF was: spr┯﻿— */(byte[] abyte) {
      this.spr_u2031_ = sprbvca.spr_u2535__u2158_/* $VF was: spr┵⅘ */(abyte);
   }

   @Override
   public void spr_u2013__uFEFF__u2014_/* $VF was: spr–﻿— */(long i, byte[] abyte) {
      byte[] abyte1 = sprudda.spr_u2122__uFE3C_/* $VF was: spr™︼ */();
      if (i > 0L) {
         byte[] abyte2 = sprbvca.spr_u2535__u2158_/* $VF was: spr┵⅘ */(this.spr_u2031_);

         do {
            if ((i & 1L) != 0L) {
               sprudda.spr_u25A0__uFE3B_/* $VF was: spr■︻ */(abyte1, abyte2);
            }

            sprudda.spr_u25A0__uFE3B_/* $VF was: spr■︻ */(abyte2, abyte2);
         } while ((i >>= 1) > 0L);
      }

      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, 16);
   }
}
