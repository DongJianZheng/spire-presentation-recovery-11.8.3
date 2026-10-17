package com.spire.presentation.packages;

public class sprwne implements sprwj {
   public final spryse spr_u201D_;
   public final int spr_u2031_;

   @Override
   public int spr_u2243__uFEFF__u2014_/* $VF was: spr≃﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public byte[] spr_u2557_/* $VF was: spr╗ */() {
      byte[] abyte1 = new byte[(this.spr_u2031_ + 7) / 8];
      boolean flag = true;
      byte[] abyte = abyte1;
      spryse.spr_u2540__u222C_/* $VF was: spr╀∬ */(this.spr_u201D_).nextBytes(abyte);
      return abyte;
   }

   public sprwne(spryse spryse, int i) {
      this.spr_u201D_ = spryse;
      this.spr_u2031_ = i;
   }

   @Override
   public boolean spr_u258A_/* $VF was: spr▊ */() {
      return spryse.spr_u2590__u222C_/* $VF was: spr▐∬ */(this.spr_u201D_);
   }
}
