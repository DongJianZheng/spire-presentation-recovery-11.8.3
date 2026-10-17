package com.spire.presentation.packages;

public class spryvca implements sprdka {
   private byte[][] spr_u2031_;

   @Override
   public void spr_u252F__uFEFF__u2014_/* $VF was: spr┯﻿— */(byte[] abyte) {
      int j = 2;
      byte[] abyte3 = new byte[16];
      boolean flag = true;
      this.spr_u2031_[0] = abyte3;
      this.spr_u2031_[0][0] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(128, 9);
      this.spr_u2031_[1] = sprbvca.spr_u2535__u2158_/* $VF was: spr┵⅘ */(abyte);

      for (int i = 2; j != 64; j = i) {
         byte[] abyte1;
         byte[] abyte2 = abyte1 = sprbvca.spr_u2535__u2158_/* $VF was: spr┵⅘ */(this.spr_u2031_[i - 1]);
         sprudda.spr_u25A0__uFE3B_/* $VF was: spr■︻ */(abyte2, abyte2);
         this.spr_u2031_[i++] = abyte1;
      }
   }

   public spryvca() {
      byte[][] abyte = new byte[64][];
      boolean flag = true;
      this.spr_u2031_ = abyte;
   }

   @Override
   public void spr_u2013__uFEFF__u2014_/* $VF was: spr–﻿— */(long i, byte[] abyte) {
      byte[] abyte1 = sprudda.spr_u2122__uFE3C_/* $VF was: spr™︼ */();
      int j = 1;

      for (long k = i; k > 0L; k = i >>= 1) {
         if ((i & 1L) != 0L) {
            sprudda.spr_u25A0__uFE3B_/* $VF was: spr■︻ */(abyte1, this.spr_u2031_[j]);
         }

         j++;
      }

      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, 16);
   }
}
