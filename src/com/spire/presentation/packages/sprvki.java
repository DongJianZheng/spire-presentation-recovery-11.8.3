package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;

public class sprvki extends spraci {
   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      throw new InvalidAlgorithmParameterException(
         sprjvm.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "(MFQ\u0013R\u0016M\u0014V\u0003FFc\nE\tP\u000fV\u000eO6C\u0014C\u000bG\u0012G\u0014q\u0016G\u0005\u0002\u0000M\u0014\u0002\"g5\u0002\u0016C\u0014C\u000bG\u0012G\u0014\u0002\u0001G\bG\u0014C\u0012K\tLH"
         )
      );
   }

   @Override
   public AlgorithmParameters engineGenerateParameters() {
      byte[] abyte1 = new byte[8];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      }

      this.spr_u203C_.nextBytes(abyte);

      try {
         AlgorithmParameters algorithmparameters = this.spr_u2157__u233C_/* $VF was: spr⅗⌼ */("DES");
         algorithmparameters.init(new IvParameterSpec(abyte));
         return algorithmparameters;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }
   }
}
