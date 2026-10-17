package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprukk {
   private SecureRandom spr_u203C_;
   private sprgo spr_u201D_;
   private byte[] spr_u2031_;

   public sprukk(SecureRandom securerandom, boolean i) {
      this.spr_u203C_ = securerandom;
      this.spr_u201D_ = new sprjfk(this.spr_u203C_, (boolean)i);
   }

   public sprukk spr_u2018__u2446_/* $VF was: spr‘⑆ */(byte[] abyte) {
      this.spr_u2031_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      return this;
   }

   public sprukk(sprgo sprgo) {
      this.spr_u203C_ = null;
      this.spr_u201D_ = sprgo;
   }

   public sprxik spr_u201C__u2446_/* $VF was: spr“⑆ */(sprmr sprmr, sprtpk sprtpk, boolean i) {
      if (this.spr_u2031_ == null) {
         byte[] abyte = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
         boolean flag = true;
         this.spr_u2031_ = abyte;
         sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(System.currentTimeMillis(), this.spr_u2031_, 0);
      }

      sprmr.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprtpk);
      return new sprxik(this.spr_u203C_, new sprrgk(sprmr, this.spr_u2031_, this.spr_u201D_.spr_u2534_/* $VF was: spr┴ */(sprmr.spr_u257C_/* $VF was: spr╼ */() * 8)), (boolean)i);
   }

   public sprukk() {
      this(sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */(), false);
   }
}
