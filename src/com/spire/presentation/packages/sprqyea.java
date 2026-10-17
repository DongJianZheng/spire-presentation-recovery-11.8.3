package com.spire.presentation.packages;

public class sprqyea extends sprhrea {
   private byte[] spr_u2031_;

   public byte[] spr_u00A7__u00AC_/* $VF was: spr§¬ */() {
      return this.spr_u2031_;
   }

   @Override
   public byte[] spr_u2543__u00A7__uFEFF__u2014_/* $VF was: spr╃§﻿— */() {
      byte[] abyte1 = new byte[4 + this.spr_u2031_.length];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprwofa.spr_u21C7__u2021__uFEFF__u2014_/* $VF was: spr⇇‡﻿— */(1951551059L, abyte, 0);
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 4, this.spr_u2031_.length);
      return abyte;
   }

   public void spr_u2587__u00A7__uFEFF__u2014_/* $VF was: spr▇§﻿— */(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }
}
