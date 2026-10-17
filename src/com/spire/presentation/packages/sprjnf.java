package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;

public class sprjnf extends KeyPairGenerator {
   private sprhbf spr_u2031_;

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      this.spr_u2031_ = new sprhbf();
      sprbgf sprbgf = new sprbgf(securerandom, new sprzwe());
      this.spr_u2031_.spr_u253A_/* $VF was: spr┺ */(sprbgf);
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec) throws InvalidAlgorithmParameterException {
      this.spr_u2031_ = new sprhbf();
      sprzef sprzef = (sprzef)algorithmparameterspec;
      sprbgf sprbgf = new sprbgf(
         sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */(),
         new sprzwe(sprzef.spr_u21AE__u2042_/* $VF was: spr↮⁂ */(), sprzef.spr_u2449__u2046_/* $VF was: spr⑉⁆ */(), sprzef.spr_u2525_/* $VF was: spr┥ */())
      );
      this.spr_u2031_.spr_u253A_/* $VF was: spr┺ */(sprbgf);
   }

   public sprjnf() {
      super(sprerz.spr_u2156__u201C_/* $VF was: spr⅖“ */("%q-~\u0001w\u000bwEQ+SZ"));
   }

   @Override
   public KeyPair generateKeyPair() {
      sprsil sprsil;
      sprwxe sprwxe = (sprwxe)(sprsil = this.spr_u2031_.spr_u2503_/* $VF was: spr┃ */()).spr_u252B_/* $VF was: spr┫ */();
      sprvef sprvef = (sprvef)sprsil.spr_u2155_/* $VF was: spr⅕ */();
      return new KeyPair(new sproof(sprvef), new sprsjf(sprwxe));
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      this.spr_u2031_ = new sprhbf();
      sprzef sprzef = (sprzef)algorithmparameterspec;
      sprbgf sprbgf = new sprbgf(
         securerandom, new sprzwe(sprzef.spr_u21AE__u2042_/* $VF was: spr↮⁂ */(), sprzef.spr_u2449__u2046_/* $VF was: spr⑉⁆ */(), sprzef.spr_u2525_/* $VF was: spr┥ */())
      );
      this.spr_u2031_.spr_u253A_/* $VF was: spr┺ */(sprbgf);
   }
}
