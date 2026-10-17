package com.spire.presentation.packages;

public class sprrzea extends spreffa {
   private byte spr_u201D_;
   private byte[] spr_u2031_;

   public byte spr_u2579__u00B6__uFEFF__u2014_/* $VF was: spr╹¶﻿— */() {
      return this.spr_u201D_;
   }

   public void spr_u2550__u00B6__uFEFF__u2014_/* $VF was: spr═¶﻿— */(byte[] abyte) {
      if (this.spr_u2031_ != abyte) {
         this.spr_u2031_ = abyte;
         this.spr_u2102__u2026__uFEFF__u2014_/* $VF was: sprℂ…﻿— */(true);
      }
   }

   @Override
   public void spr_uFE34__u00AC_/* $VF was: spr︴¬ */(spreen spreen) {
      if (spreen == null) {
         throw new sprkyja("stream");
      }

      spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)33);
      spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(this.spr_u201D_);
      if (this.spr_u2031_ != null) {
         sprbifa.spr_u322F__u20E0__u2026__uFEFF__u2014_/* $VF was: spr㈯⃠…﻿— */(this.spr_u2031_, spreen);
      } else {
         spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)0);
      }
   }

   public byte[] spr_u253B__u2589_/* $VF was: spr┻▉ */() {
      return this.spr_u2031_;
   }

   public sprrzea(byte i, byte[] abyte) {
      this.spr_u201D_ = (byte)i;
      this.spr_u2031_ = abyte;
   }

   public void spr_u2504__u2026__uFEFF__u2014_/* $VF was: spr┄…﻿— */(byte i) {
      if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u201D_, 6) != spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(Byte.valueOf((byte)i), 6)) {
         this.spr_u201D_ = (byte)i;
         this.spr_u2102__u2026__uFEFF__u2014_/* $VF was: sprℂ…﻿— */(true);
      }
   }

   public sprrzea() {
   }
}
