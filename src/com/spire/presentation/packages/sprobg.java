package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprobg implements sprii {
   private sprovf spr_u201D_;
   private SecureRandom spr_u2031_;

   @Override
   public void spr_u253A_/* $VF was: spr┺ */(sprgye sprgye) {
      this.spr_u2031_ = sprgye.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
      this.spr_u201D_ = ((spryxf)sprgye).spr_u25D1_/* $VF was: spr◑ */();
   }

   @Override
   public sprsil spr_u2503_/* $VF was: spr┃ */() {
      sprncg sprncgx;
      byte[] abyte;
      sprawf sprawf;
      sprncg sprncgx__local20_14;
      if ((sprncgx__local20_14 = this.spr_u201D_.spr_u2541__u201C_/* $VF was: spr╁“ */()) instanceof sprfuf) {
         byte[] abyte1 = this.spr_u250E__u2243_/* $VF was: spr┎≃ */(sprncgx__local20_14.spr_u00B6_ * 3);
         sprncgx__local20_14 = sprncgx__local20_14;
         byte[] abyte6 = new byte[sprncgx__local20_14.spr_u00B6_];
         boolean flag2 = true;
         byte[] abyte2 = abyte6;
         byte[] abyte5 = new byte[sprncgx__local20_14.spr_u00B6_];
         boolean flag1 = true;
         byte[] abyte3 = abyte5;
         byte[] abyte4 = new byte[sprncgx__local20_14.spr_u00B6_];
         boolean flag = true;
         abyte = abyte4;
         System.arraycopy(abyte1, 0, abyte2, 0, sprncgx__local20_14.spr_u00B6_);
         System.arraycopy(abyte1, sprncgx__local20_14.spr_u00B6_, abyte3, 0, sprncgx__local20_14.spr_u00B6_);
         System.arraycopy(abyte1, sprncgx__local20_14.spr_u00B6_ << 1, abyte, 0, sprncgx__local20_14.spr_u00B6_);
         sprawf = new sprawf(abyte2, abyte3);
      } else {
         sprawf = new sprawf(this.spr_u250E__u2243_/* $VF was: spr┎≃ */(sprncgx__local20_14.spr_u00B6_), this.spr_u250E__u2243_/* $VF was: spr┎≃ */(sprncgx__local20_14.spr_u00B6_));
         abyte = this.spr_u250E__u2243_/* $VF was: spr┎≃ */(sprncgx__local20_14.spr_u00B6_);
         sprncgx__local20_14 = sprncgx__local20_14;
      }

      sprncgx__local20_14.spr_u252F__uFEFF__u2014_/* $VF was: spr┯﻿— */(abyte);
      sprjdg sprjdg = new sprjdg(abyte, (new sprjxf(sprncgx__local20_14, sprawf.spr_u2031_, abyte)).spr_u2031_);
      return new sprsil(new sprjzf(this.spr_u201D_, sprjdg), new sprcvf(this.spr_u201D_, sprawf, sprjdg));
   }

   private byte[] spr_u250E__u2243_(int arg0) {
      byte[] var10000 = new byte[arg0];
      boolean var10002 = true;
      byte[] var2 = var10000;
      this.spr_u2031_.nextBytes(var2);
      return var2;
   }
}
