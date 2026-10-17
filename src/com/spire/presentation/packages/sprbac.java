package com.spire.presentation.packages;

import java.security.SecureRandom;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

public class sprbac extends sprgkb {
   public sprbac() {
      super("DES", 64, new sprded());
   }

   @Override
   public void engineInit(int i, SecureRandom securerandom) {
      super.engineInit(i, securerandom);
   }

   @Override
   public SecretKey engineGenerateKey() {
      if (this.spr_u201D_) {
         this.spr_u2026_.spr_u250D_/* $VF was: spr┍ */(new sprccb(new SecureRandom(), this.spr_u203C_));
         this.spr_u201D_ = false;
      }

      return new SecretKeySpec(this.spr_u2026_.spr_u258B__uFE3C_/* $VF was: spr▋︼ */(), this.spr_u2031_);
   }
}
