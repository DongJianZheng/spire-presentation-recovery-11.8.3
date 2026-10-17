package com.spire.presentation.packages;

public class sprozc implements sprbe {
   public final int spr_u201D_;
   public final sprrvc spr_u2031_;

   @Override
   public int spr_u2243__uFEFF__u2014_/* $VF was: spr≃﻿— */() {
      return this.spr_u201D_;
   }

   public sprozc(sprrvc sprrvc, int i) {
      this.spr_u2031_ = sprrvc;
      this.spr_u201D_ = i;
   }

   @Override
   public boolean spr_u258A_/* $VF was: spr▊ */() {
      return sprrvc.spr_u2518__uFE3B_/* $VF was: spr┘︻ */(this.spr_u2031_);
   }

   @Override
   public byte[] spr_u2557_/* $VF was: spr╗ */() {
      return sprrvc.spr_u2553__uFE34_/* $VF was: spr╓︴ */(this.spr_u2031_).generateSeed((this.spr_u201D_ + 7) / 8);
   }
}
