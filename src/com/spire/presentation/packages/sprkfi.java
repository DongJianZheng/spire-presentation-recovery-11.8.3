package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;

public class sprkfi extends spraci {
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
         AlgorithmParameters algorithmparameters = this.spr_u2157__u233C_/* $VF was: spr⅗⌼ */(sprivy.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u000f="));
         algorithmparameters.init(new IvParameterSpec(abyte));
         return algorithmparameters;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      throw new InvalidAlgorithmParameterException(
         spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "t\u0007\u001a\u001bO\u0018J\u0007H\u001c_\f\u001a)V\u000fU\u001aS\u001cR\u0005j\tH\tW\rN\rH;J\rYH\\\u0007HHi%\u000eHJ\tH\tW\rN\rHH]\rT\rH\tN\u0001U\u0006\u0014"
         )
      );
   }
}
