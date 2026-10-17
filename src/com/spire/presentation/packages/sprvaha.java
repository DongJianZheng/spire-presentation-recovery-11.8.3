package com.spire.presentation.packages;

public class sprvaha extends sprnxga {
   private sprwvn spr_u2031_;

   @Override
   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   @Override
   public sprkgr spr_uFE3B__uFE3C__uFEFF__u2014_/* $VF was: spr︻︼﻿— */(int i) {
      return i >= 0 && this.spr_u2031_.size() > i ? (sprkgr)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i) : null;
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }

   public sprvaha(sprwvn sprwvn) {
      this.spr_u2031_ = sprwvn;
   }
}
