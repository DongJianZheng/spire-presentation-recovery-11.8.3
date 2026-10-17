package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprujg extends sprjlg {
   private spryy spr_u203C_;
   private SecureRandom spr_u201D_;
   private sprtpk spr_u2031_;

   public sprujg spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u201D_ = securerandom;
      return this;
   }

   public sprujg(sprddm sprddm, spryy spryy, sprtpk sprtpk) {
      super(sprddm);
      this.spr_u203C_ = spryy;
      this.spr_u2031_ = sprtpk;
   }

   @Override
   public sprnfg spr_u2326__u2013_/* $VF was: spr⌦– */(sprddm sprddm, byte[] abyte) throws spryhg {
      this.spr_u203C_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, this.spr_u2031_);

      try {
         return new sprnfg(sprddm, this.spr_u203C_.spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(abyte, 0, abyte.length));
      } catch (sprull sprull) {
         throw new spryhg(
            new StringBuilder()
               .insert(0, sprboo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b6\u000f:\u0002=N,\u0001x\u001b6\u0019*\u000f(N3\u000b!Tx"))
               .append(sprull.getMessage())
               .toString(),
            sprull
         );
      }
   }
}
