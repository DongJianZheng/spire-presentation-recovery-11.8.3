package com.spire.presentation.packages;

public class sprdpea extends sprxrea {
   private int spr_u2031_;

   public void spr_u253F__u00AE__uFEFF__u2014_/* $VF was: spr┿®﻿— */(int i) {
      this.spr_u2031_ = i;
   }

   public int spr_u253B__u2026_/* $VF was: spr┻… */() {
      return this.spr_u2031_;
   }

   @Override
   public byte[] spr_u2543__u00A7__uFEFF__u2014_/* $VF was: spr╃§﻿— */() {
      byte[] abyte1 = new byte[10];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprwofa.spr_u21C7__u2021__uFEFF__u2014_/* $VF was: spr⇇‡﻿— */(1649100612L, abyte, 0);
      int i;
      int j = spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */((i = this.spr_u253B__u2026_/* $VF was: spr┻… */()) >> 16 & 0xFF, 9);
      int k = spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(i >> 8 & 0xFF, 9);
      int l = spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(i & 0xFF, 9);
      abyte[5] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(j, 8);
      abyte[7] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(k, 8);
      abyte[9] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(l, 8);
      return abyte;
   }
}
