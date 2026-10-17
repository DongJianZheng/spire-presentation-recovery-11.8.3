package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;

public class sprbof extends KeyPairGenerator {
   public sprvaf spr_u2031_;

   public sprbof() {
      super(sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u000b\b\u0004$\r.\r"));
   }

   @Override
   public KeyPair generateKeyPair() {
      sprsil sprsil;
      sprhff sprhff = (sprhff)(sprsil = this.spr_u2031_.spr_u2503_/* $VF was: spr┃ */()).spr_u252B_/* $VF was: spr┫ */();
      sprxxe sprxxe = (sprxxe)sprsil.spr_u2155_/* $VF was: spr⅕ */();
      return new KeyPair(new sprjif(sprxxe), new spralf(sprhff));
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      this.spr_u2031_ = new sprvaf();
      sprmxe sprmxe = (sprmxe)algorithmparameterspec;
      sprgff sprgff = new sprgff(securerandom, new sprxhf(sprmxe.spr_u21AE__u2042_/* $VF was: spr↮⁂ */(), sprmxe.spr_u2449__u2046_/* $VF was: spr⑉⁆ */()));
      this.spr_u2031_.spr_u253A_/* $VF was: spr┺ */(sprgff);
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      sprmxe sprmxe = new sprmxe();

      try {
         this.initialize(sprmxe, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
      }
   }
}
