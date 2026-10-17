package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprmfg implements sprpd {
   private int spr_u2020_;
   private sprddm spr_u2026_;
   private SecureRandom spr_u203C_;
   private sprpl spr_u201D_;
   private int spr_u2031_ = 1024;

   public sprmfg spr_u2517__u2042_/* $VF was: spr┗⁂ */(int i) {
      this.spr_u2031_ = i;
      return this;
   }

   public sprmfg() {
      this(new sprwil(), new sprddm(sprgt.spr_u2020_, sprpen.spr_u2031_));
   }

   @Override
   public sprsf spr_u2513_/* $VF was: spr┓ */(char[] achar) {
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = new SecureRandom();
      }

      byte[] abyte1 = new byte[this.spr_u2020_];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u203C_.nextBytes(abyte);
      return sprbhg.spr_u2022__u2326_/* $VF was: spr•⌦ */(this.spr_u2026_.spr_u250F_/* $VF was: spr┏ */(), this.spr_u201D_, new sprqrm(abyte, this.spr_u2031_), achar);
   }

   @Override
   public sprddm spr_u251F_/* $VF was: spr┟ */() {
      return this.spr_u2026_;
   }

   public sprmfg(sprpl sprpl, sprddm sprddm) {
      this.spr_u201D_ = sprpl;
      this.spr_u2026_ = sprddm;
      this.spr_u2020_ = sprpl.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
   }
}
