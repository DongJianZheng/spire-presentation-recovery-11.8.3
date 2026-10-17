package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;

public class sprrbf extends KeyPairGenerator {
   public sprauf spr_u2020_;
   public boolean spr_u2026_;
   public SecureRandom spr_u203C_;
   public sprlem spr_u201D_ = sprwr.spr_u222B_;
   public sproyf spr_u2031_;

   public sprrbf() {
      super(sprinh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\n\t\u0013\u000f\u0019\u0012htl"));
      this.spr_u2020_ = new sprauf();
      this.spr_u203C_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      this.spr_u2026_ = false;
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      if (!(algorithmparameterspec instanceof spryhf)) {
         throw new InvalidAlgorithmParameterException(
            sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("!~#~<z%z#?>};z2kqq>kq~qL\u0001W\u0018Q\u0012Lc*gT4f\u0016z?O0m0r4k4m\u0002o4|")
         );
      }

      spryhf spryhf;
      sprrbf sprrbf;
      if ((spryhf = (spryhf)algorithmparameterspec).spr_u2579__uFEFF__u2014_/* $VF was: spr╹﻿— */().equals("SHA512-256")) {
         this.spr_u201D_ = sprwr.spr_u222B_;
         sprrbf = this;
         this.spr_u2031_ = new sproyf(securerandom, new sprnml(256));
      } else {
         if (spryhf.spr_u2579__uFEFF__u2014_/* $VF was: spr╹﻿— */().equals("SHA3-256")) {
            this.spr_u201D_ = sprwr.spr_u2506_;
            this.spr_u2031_ = new sproyf(securerandom, new sprzfl(256));
         }

         sprrbf = this;
      }

      sprrbf.spr_u2020_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2031_);
      this.spr_u2026_ = true;
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      throw new IllegalArgumentException(sprinh.spr_u2156__u201C_/* $VF was: spr⅖“ */("4)$z\u00006&53352,\n ( 7$.$(\u0012*$9"));
   }

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u2026_) {
         this.spr_u2031_ = new sproyf(this.spr_u203C_, new sprnml(256));
         this.spr_u2020_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2031_);
         this.spr_u2026_ = true;
      }

      sprsil sprsil;
      sprryf sprryf = (sprryf)(sprsil = this.spr_u2020_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprwag sprwag = (sprwag)sprsil.spr_u252B_/* $VF was: spr┫ */();
      return new KeyPair(new sprpze(this.spr_u201D_, sprryf), new sprgcf(this.spr_u201D_, sprwag));
   }
}
