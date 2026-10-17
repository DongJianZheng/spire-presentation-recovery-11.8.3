package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;

public class sprjxi extends spraci {
   @Override
   public AlgorithmParameters engineGenerateParameters() {
      byte[] abyte1 = new byte[16];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      }

      this.spr_u203C_.nextBytes(abyte);

      try {
         AlgorithmParameters algorithmparameters = this.spr_u2157__u233C_/* $VF was: spr⅗⌼ */(sprbim.spr_u2156__u201C_/* $VF was: spr⅖“ */("%47"));
         algorithmparameters.init(new IvParameterSpec(abyte));
         return algorithmparameters;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      throw new InvalidAlgorithmParameterException(
         sprtxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tyge2f7y5b\"rgW+q(d.b/{\u0017w5w*s3s5E7s$6!y56\u0006S\u001467w5w*s3s56 s)s5w3\u007f(xi")
      );
   }
}
