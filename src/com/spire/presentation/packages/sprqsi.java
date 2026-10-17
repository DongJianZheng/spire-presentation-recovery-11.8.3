package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;

public class sprqsi extends spraci {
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
         AlgorithmParameters algorithmparameters = this.spr_u2157__u233C_/* $VF was: spr⅗⌼ */(sproqda.spr_u2156__u201C_/* $VF was: spr⅖“ */("SG_B"));
         algorithmparameters.init(new IvParameterSpec(abyte));
         return algorithmparameters;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      throw new InvalidAlgorithmParameterException(
         sprwgs.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            ";hUt\u0000w\u0005h\u0007s\u0010cUF\u0019`\u001au\u001cs\u001dj%f\u0007f\u0018b\u0001b\u0007T\u0005b\u0016'\u0013h\u0007'<C0FUw\u0014u\u0014j\u0010s\u0010uU`\u0010i\u0010u\u0014s\u001ch\u001b)"
         )
      );
   }
}
