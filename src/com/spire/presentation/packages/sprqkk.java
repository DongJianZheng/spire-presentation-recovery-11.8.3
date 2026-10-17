package com.spire.presentation.packages;

public class sprqkk implements sprwj {
   public final sprjfk spr_u201D_;
   public final int spr_u2031_;

   public sprqkk(sprjfk sprjfk, int i) {
      this.spr_u201D_ = sprjfk;
      this.spr_u2031_ = i;
   }

   @Override
   public boolean spr_u258A_/* $VF was: spr▊ */() {
      return sprjfk.spr_u251D__u2446_/* $VF was: spr┝⑆ */(this.spr_u201D_);
   }

   @Override
   public byte[] spr_u2557_/* $VF was: spr╗ */() {
      if (!(sprjfk.spr_u2545__u2446_/* $VF was: spr╅⑆ */(this.spr_u201D_) instanceof sprlhk) && !(sprjfk.spr_u2545__u2446_/* $VF was: spr╅⑆ */(this.spr_u201D_) instanceof sprxik)) {
         return sprjfk.spr_u2545__u2446_/* $VF was: spr╅⑆ */(this.spr_u201D_).generateSeed((this.spr_u2031_ + 7) / 8);
      }

      byte[] abyte1 = new byte[(this.spr_u2031_ + 7) / 8];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprjfk.spr_u2545__u2446_/* $VF was: spr╅⑆ */(this.spr_u201D_).nextBytes(abyte);
      return abyte;
   }

   @Override
   public int spr_u2243__uFEFF__u2014_/* $VF was: spr≃﻿— */() {
      return this.spr_u2031_;
   }
}
