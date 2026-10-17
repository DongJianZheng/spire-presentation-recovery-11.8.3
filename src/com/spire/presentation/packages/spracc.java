package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;

public class spracc extends sprrkb {
   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      throw new InvalidAlgorithmParameterException(
         sprndo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "(NFR\u0013Q\u0016N\u0014U\u0003EF`\nF\tS\u000fU\u000eL6@\u0014@\u000bD\u0012D\u0014r\u0016D\u0005\u0001\u0000N\u0014\u00015d#eFQ\u0007S\u0007L\u0003U\u0003SFF\u0003O\u0003S\u0007U\u000fN\b\u000f"
         )
      );
   }

   @Override
   public AlgorithmParameters engineGenerateParameters() {
      byte[] abyte1 = new byte[16];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = new SecureRandom();
      }

      this.spr_u2031_.nextBytes(abyte);

      try {
         AlgorithmParameters algorithmparameters;
         (algorithmparameters = AlgorithmParameters.getInstance(sprcfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("{1m0"), "BC")).init(new IvParameterSpec(abyte));
         return algorithmparameters;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }
   }
}
