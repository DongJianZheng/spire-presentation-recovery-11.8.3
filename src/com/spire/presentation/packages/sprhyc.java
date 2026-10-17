package com.spire.presentation.packages;

public class sprhyc implements sprxn {
   private final int spr_u2020_;
   private final byte[] spr_u2026_;
   private final byte[] spr_u203C_;
   private final sprlc spr_u201D_;
   private final spratc[] spr_u2031_;

   @Override
   public spref spr_u06E9__uFEFF__u2014_/* $VF was: spr۩﻿— */(sprbe sprbe) {
      return new sprovc(this.spr_u2031_, this.spr_u201D_, this.spr_u2020_, sprbe, this.spr_u2026_, this.spr_u203C_);
   }

   public sprhyc(spratc[] aspratc, sprlc sprlc, byte[] abyte, byte[] abyte1, int i) {
      spratc[] aspratc1 = new spratc[aspratc.length];
      boolean flag = true;
      this.spr_u2031_ = aspratc1;
      System.arraycopy(aspratc, 0, this.spr_u2031_, 0, aspratc.length);
      this.spr_u201D_ = sprlc;
      this.spr_u203C_ = abyte;
      this.spr_u2026_ = abyte1;
      this.spr_u2020_ = i;
   }
}
