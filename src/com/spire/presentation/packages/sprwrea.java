package com.spire.presentation.packages;

public class sprwrea extends sprhrea {
   private sprvna spr_u2031_;

   public sprwrea(sprvna sprvna) {
      this.spr_u2031_ = sprvna;
   }

   public void spr_u00A7__u00AE__uFEFF__u2014_/* $VF was: spr§®﻿— */(sprvna sprvna) {
      this.spr_u2031_ = sprvna;
   }

   @Override
   public byte[] spr_u2543__u00A7__uFEFF__u2014_/* $VF was: spr╃§﻿— */() {
      byte[] abyte1 = new byte[4 + this.spr_u2031_.spr_u322F__u20E0__u2018_/* $VF was: spr㈯⃠‘ */() * 3];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprwofa.spr_u21C7__u2021__uFEFF__u2014_/* $VF was: spr⇇‡﻿— */(1347179589L, abyte, 0);
      int i = 4;

      int j;
      for (int l = j = 0; l < this.spr_u2031_.spr_u322F__u20E0__u2018_/* $VF was: spr㈯⃠‘ */(); l = j) {
         int k;
         byte b0 = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */((k = this.spr_u2031_.spr_u2557__u2019_/* $VF was: spr╗’ */()[j]) >> 16 & 0xFF, 9);
         byte b1 = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(k >> 8 & 0xFF, 9);
         byte b2 = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(k & 0xFF, 9);
         abyte[i++] = b0;
         abyte[i++] = b1;
         int i1 = i++;
         j++;
         abyte[i1] = b2;
      }

      return abyte;
   }

   public sprvna spr_u2579__u2512_/* $VF was: spr╹┒ */() {
      return this.spr_u2031_;
   }
}
