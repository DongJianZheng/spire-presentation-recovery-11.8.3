package com.spire.presentation.packages;

import java.security.SecureRandom;

public abstract class sprmhg extends sprymg {
   private spryye spr_u201D_;
   private SecureRandom spr_u2031_;

   @Override
   public byte[] spr_u258E__u2013_/* $VF was: spr▎– */(sprnfg sprnfg) throws spryhg {
      sprwn sprwn = this.spr_u253F__u2326_/* $VF was: spr┿⌦ */(this.spr_u250C_/* $VF was: spr┌ */().spr_u250F_/* $VF was: spr┏ */());
      sprbj sprbj = this.spr_u201D_;
      if (this.spr_u2031_ != null) {
         sprbj = new sprbgk(sprbj, this.spr_u2031_);
      }

      try {
         byte[] abyte;
         byte[] abyte1 = abyte = sprqkg.spr_u250F__u232B_/* $VF was: spr┏⌫ */(sprnfg);
         sprwn.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbj);
         return sprwn.spr_u250A_/* $VF was: spr┊ */(abyte1, 0, abyte.length);
      } catch (sprull sprull) {
         throw new spryhg(sprato.spr_u2156__u201C_/* $VF was: spr⅖“ */("o.{\"v%:4u`\u007f.y2c0n`y/t4\u007f.n3:+\u007f9"), sprull);
      }
   }

   public sprmhg spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u2031_ = securerandom;
      return this;
   }

   public abstract sprwn spr_u253F__u2326_/* $VF was: spr┿⌦ */(sprlem sprlem);

   public sprmhg(sprddm sprddm, spryye spryye) {
      super(sprddm);
      this.spr_u201D_ = spryye;
   }
}
