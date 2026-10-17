package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprzab extends sprqhb {
   private sprnld spr_u203C_;
   private SecureRandom spr_u201D_;
   private spryn spr_u2031_;

   public sprzab spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u201D_ = securerandom;
      return this;
   }

   public sprzab(sprije sprije, spryn spryn, sprnld sprnld) {
      super(sprije);
      this.spr_u2031_ = spryn;
      this.spr_u203C_ = sprnld;
   }

   @Override
   public spreya spr_u251C_/* $VF was: spr├ */(sprije sprije, byte[] abyte) throws sprmfb {
      this.spr_u2031_.spr_u2510_/* $VF was: spr┐ */(false, this.spr_u203C_);

      try {
         return new spreya(sprije, this.spr_u2031_.spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(abyte, 0, abyte.length));
      } catch (sprpjd sprpjd) {
         throw new sprmfb(
            new StringBuilder()
               .insert(0, sprkaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u0001x\ru\n9\u001bvOl\u0001n\u001dx\u001f9\u0004|\u0016#O"))
               .append(sprpjd.getMessage())
               .toString(),
            sprpjd
         );
      }
   }
}
