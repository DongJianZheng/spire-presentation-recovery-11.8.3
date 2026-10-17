package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;

public class sprjsf extends KeyPairGenerator {
   public sprowf spr_u203C_ = new sprowf();
   public boolean spr_u201D_;
   public SecureRandom spr_u2031_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u201D_) {
         this.spr_u203C_.spr_u253A_/* $VF was: spr┺ */(new sprgye(this.spr_u2031_, 1024));
         this.spr_u201D_ = true;
      }

      sprsil sprsil;
      spryvf spryvf = (spryvf)(sprsil = this.spr_u203C_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprwzf sprwzf = (sprwzf)sprsil.spr_u252B_/* $VF was: spr┫ */();
      return new KeyPair(new sprqif(spryvf), new sprssf(sprwzf));
   }

   public sprjsf() {
      super(sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("va"));
      this.spr_u201D_ = false;
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      throw new InvalidAlgorithmParameterException(spronq.spr_u2156__u201C_/* $VF was: spr⅖“ */("EzGzX~A~G;Zy_~Vo\u0015uZo\u0015iPxZ|[rF~Q"));
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      if (i != 1024) {
         throw new IllegalArgumentException(sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("K]JLVNLA\u0018DMZL\tZL\u0018\u0018\b\u001b\f\tZ@LZ"));
      }

      this.spr_u203C_.spr_u253A_/* $VF was: spr┺ */(new sprgye(securerandom, 1024));
      this.spr_u201D_ = true;
   }
}
