package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.DHGenParameterSpec;
import javax.crypto.spec.DHParameterSpec;

public class sprkqj extends sprnij {
   public SecureRandom spr_u203C_;
   private int spr_u201D_;
   public int spr_u2031_ = 1024;

   public sprkqj() {
      this.spr_u201D_ = 0;
   }

   @Override
   public void engineInit(int i, SecureRandom securerandom) {
      this.spr_u2031_ = i;
      this.spr_u203C_ = securerandom;
   }

   @Override
   public AlgorithmParameters engineGenerateParameters() {
      sprabl sprablx = new sprabl();
      sprabl sprablx__local28_14 = sprablx;
      if (this.spr_u203C_ != null) {
         sprablx__local28_14.spr_u2532__uFE3C_/* $VF was: spr┲︼ */(this.spr_u2031_, 20, this.spr_u203C_);
      } else {
         sprablx__local28_14.spr_u2532__uFE3C_/* $VF was: spr┲︼ */(this.spr_u2031_, 20, sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */());
      }

      sprcuk sprcuk = sprablx__local28_14.spr_u2580__uFE3B_/* $VF was: spr▀︻ */();

      try {
         AlgorithmParameters algorithmparameters = this.spr_u2157__u233C_/* $VF was: spr⅗⌼ */(sprkxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("i%k(A(@"));
         algorithmparameters.init(new DHParameterSpec(sprcuk.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprcuk.spr_u2584__u2020_/* $VF was: spr▄† */(), this.spr_u201D_));
         return algorithmparameters;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      if (!(algorithmparameterspec instanceof DHGenParameterSpec)) {
         throw new InvalidAlgorithmParameterException(
            sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "4xP@\u0011B\u0011]\u0015D\u0015BPW\u0015^\u0015B\u0011D\u001fBPB\u0015A\u0005Y\u0002U\u0003\u0010\u0011\u00104x7U\u001e`\u0011B\u0011]\u0015D\u0015B#@\u0015SPV\u001fBPY\u001eY\u0004Y\u0011\\\u0019C\u0011D\u0019_\u001e"
            )
         );
      }

      DHGenParameterSpec dhgenparameterspec = (DHGenParameterSpec)algorithmparameterspec;
      this.spr_u2031_ = dhgenparameterspec.getPrimeSize();
      this.spr_u201D_ = dhgenparameterspec.getExponentSize();
      this.spr_u203C_ = securerandom;
   }
}
