package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprpbb implements sprca {
   private SecureRandom spr_u2020_;
   private int spr_u2026_ = 1024;
   private sprije spr_u203C_;
   private sprko spr_u201D_;
   private int spr_u2031_;

   public sprpbb(sprko sprko, sprije sprije) {
      this.spr_u201D_ = sprko;
      this.spr_u203C_ = sprije;
      this.spr_u2031_ = sprko.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
   }

   @Override
   public sprije spr_u251F_/* $VF was: spr┟ */() {
      return this.spr_u203C_;
   }

   public sprpbb() {
      this(new sprlid(), new sprije(sprdh.spr_u00A9_, sprume.spr_u201D_));
   }

   @Override
   public sprha spr_u2513_/* $VF was: spr┓ */(char[] achar) {
      if (this.spr_u2020_ == null) {
         this.spr_u2020_ = new SecureRandom();
      }

      byte[] abyte1 = new byte[this.spr_u2031_];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u2020_.nextBytes(abyte);
      return sprfhb.spr_u25A1__u2042_/* $VF was: spr□⁂ */(this.spr_u203C_.spr_u250F_/* $VF was: spr┏ */(), this.spr_u201D_, new sprfbe(abyte, this.spr_u2026_), achar);
   }
}
