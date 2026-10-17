package com.spire.presentation.packages;

public class sprqsc implements sprxn {
   private final int spr_u2020_;
   private final sprff spr_u2026_;
   private final byte[] spr_u203C_;
   private final int spr_u201D_;
   private final byte[] spr_u2031_;

   public sprqsc(sprff sprff, int i, byte[] abyte, byte[] abyte1, int j) {
      this.spr_u2026_ = sprff;
      this.spr_u2020_ = i;
      this.spr_u2031_ = abyte;
      this.spr_u203C_ = abyte1;
      this.spr_u201D_ = j;
   }

   @Override
   public spref spr_u06E9__uFEFF__u2014_/* $VF was: spr۩﻿— */(sprbe sprbe) {
      return new sprswc(this.spr_u2026_, this.spr_u2020_, this.spr_u201D_, sprbe, this.spr_u203C_, this.spr_u2031_);
   }
}
