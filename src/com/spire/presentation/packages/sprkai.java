package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.KeyGeneratorSpi;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

public class sprkai extends KeyGeneratorSpi {
   public boolean spr_u2020_ = true;
   public sprjyk spr_u2026_;
   public int spr_u203C_;
   public int spr_u201D_;
   public String spr_u2031_;

   @Override
   public void engineInit(SecureRandom securerandom) {
      if (securerandom != null) {
         this.spr_u2026_.spr_u253A_/* $VF was: spr┺ */(new sprgye(securerandom, this.spr_u203C_));
         this.spr_u2020_ = false;
      }
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      throw new InvalidAlgorithmParameterException(sprtkh.spr_u2156__u201C_/* $VF was: spr⅖“ */("'T\u001d\u001b V\u0019W\fV\fU\u001d^\r"));
   }

   public sprkai(String s, int i, sprjyk sprjyk) {
      this.spr_u2031_ = s;
      this.spr_u201D_ = this.spr_u203C_ = i;
      this.spr_u2026_ = sprjyk;
   }

   @Override
   public SecretKey engineGenerateKey() {
      if (this.spr_u2020_) {
         this.spr_u2026_.spr_u253A_/* $VF was: spr┺ */(new sprgye(sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */(), this.spr_u203C_));
         this.spr_u2020_ = false;
      }

      return new SecretKeySpec(this.spr_u2026_.spr_u258B__uFE3C_/* $VF was: spr▋︼ */(), this.spr_u2031_);
   }

   @Override
   public void engineInit(int i, SecureRandom securerandom) {
      try {
         if (securerandom == null) {
            securerandom = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
         }

         this.spr_u2026_.spr_u253A_/* $VF was: spr┺ */(new sprgye(securerandom, i));
         this.spr_u2020_ = false;
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new InvalidParameterException(illegalargumentexception.getMessage());
      }
   }
}
