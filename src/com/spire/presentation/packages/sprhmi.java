package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;

public class sprhmi extends spraci {
   public byte[] spr_u201D_;
   public byte[] spr_u2031_;

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      if (algorithmparameterspec instanceof sprprh) {
         this.spr_u201D_ = ((sprprh)algorithmparameterspec).spr_u251D__uFE34_/* $VF was: spr┝︴ */();
      } else {
         throw new InvalidAlgorithmParameterException(
            spryrh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0000\u0017\u0002\u0017\u001d\u0013\u0004\u0013\u0002V\u0003\u0006\u0015\u0015P\u0018\u001f\u0002P\u0005\u0005\u0006\u0000\u0019\u0002\u0002\u0015\u0012"
            )
         );
      }
   }

   @Override
   public AlgorithmParameters engineGenerateParameters() {
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      }

      this.spr_u203C_.nextBytes(this.spr_u2031_);

      try {
         AlgorithmParameters algorithmparameters = this.spr_u2157__u233C_/* $VF was: spr⅗⌼ */(sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */("!t5oT\u0003W\u000fQ"));
         algorithmparameters.init(new sprprh(this.spr_u201D_, this.spr_u2031_));
         return algorithmparameters;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }
   }

   public sprhmi() {
      byte[] abyte = new byte[8];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u201D_ = spruml.spr_u233E__u21A1_/* $VF was: spr⌾↡ */(spryrh.spr_u2156__u201C_/* $VF was: spr⅖“ */("3]7"));
   }
}
