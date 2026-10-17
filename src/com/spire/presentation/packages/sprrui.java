package com.spire.presentation.packages;

import java.security.SecureRandom;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

public class sprrui extends sprkai {
   @Override
   public SecretKey engineGenerateKey() {
      if (this.spr_u2020_) {
         this.spr_u2026_.spr_u253A_/* $VF was: spr┺ */(new sprgye(sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */(), this.spr_u203C_));
         this.spr_u2020_ = false;
      }

      return new SecretKeySpec(this.spr_u2026_.spr_u258B__uFE3C_/* $VF was: spr▋︼ */(), this.spr_u2031_);
   }

   public sprrui() {
      super("DES", 64, new sprixk());
   }

   @Override
   public void engineInit(int i, SecureRandom securerandom) {
      super.engineInit(i, securerandom);
   }
}
