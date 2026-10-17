package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.DHParameterSpec;

public class sprlij extends KeyPairGenerator {
   public boolean spr_u2018_;
   public SecureRandom spr_u2020_;
   public sprhwk spr_u2026_ = new sprhwk();
   public int spr_u203C_ = 1024;
   public sprval spr_u201D_;
   public int spr_u2031_ = 20;

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u2018_) {
         DHParameterSpec dhparameterspec;
         sprlij sprlij;
         if ((dhparameterspec = sprsci.spr_u203B_.spr_u222F__uFEFF__u2014_/* $VF was: spr∯﻿— */(this.spr_u203C_)) != null) {
            sprlij = this;
            this.spr_u201D_ = new sprval(this.spr_u2020_, new sprcuk(dhparameterspec.getP(), dhparameterspec.getG(), dhparameterspec.getL()));
         } else {
            sprabl sprablx;
            sprabl sprablx__local28_20 = sprablx = new sprabl();
            sprlij = this;
            sprablx__local28_20.spr_u2532__uFE3C_/* $VF was: spr┲︼ */(this.spr_u203C_, this.spr_u2031_, this.spr_u2020_);
            this.spr_u201D_ = new sprval(this.spr_u2020_, sprablx__local28_20.spr_u2580__uFE3B_/* $VF was: spr▀︻ */());
         }

         sprlij.spr_u2026_.spr_u253A_/* $VF was: spr┺ */(this.spr_u201D_);
         this.spr_u2018_ = true;
      }

      sprsil sprsil;
      sprssk sprssk = (sprssk)(sprsil = this.spr_u2026_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprwrk sprwrk = (sprwrk)sprsil.spr_u252B_/* $VF was: spr┫ */();
      return new KeyPair(new sprxoj(sprssk), new spremj(sprwrk));
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      if (!(algorithmparameterspec instanceof sprlvh) && !(algorithmparameterspec instanceof DHParameterSpec)) {
         throw new InvalidAlgorithmParameterException(sprvrb.spr_u2156__u201C_/* $VF was: spr⅖“ */("obmbrfkfm#pauf|w?mpw?b?GWS~q~nzwzqLsz`?lm#~m?FsD~n~oObmbrfkfmPof|"));
      }

      sprlij sprlij;
      if (algorithmparameterspec instanceof sprlvh) {
         sprlvh sprlvh = (sprlvh)algorithmparameterspec;
         sprlij = this;
         this.spr_u201D_ = new sprval(securerandom, new sprcuk(sprlvh.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprlvh.spr_u2584__u2020_/* $VF was: spr▄† */()));
      } else {
         DHParameterSpec dhparameterspec = (DHParameterSpec)algorithmparameterspec;
         sprlij = this;
         this.spr_u201D_ = new sprval(securerandom, new sprcuk(dhparameterspec.getP(), dhparameterspec.getG(), dhparameterspec.getL()));
      }

      sprlij.spr_u2026_.spr_u253A_/* $VF was: spr┺ */(this.spr_u201D_);
      this.spr_u2018_ = true;
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      this.spr_u203C_ = i;
      this.spr_u2020_ = securerandom;
   }

   public sprlij() {
      super(sprbtaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("G$E)o)n"));
      this.spr_u2020_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      this.spr_u2018_ = false;
   }
}
