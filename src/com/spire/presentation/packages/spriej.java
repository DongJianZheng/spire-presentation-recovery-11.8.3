package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;

public class spriej extends spraci {
   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      throw new InvalidAlgorithmParameterException(
         sprdfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "z\u000e\u0014\u0012A\u0011D\u000eF\u0015Q\u0005\u0014 X\u0006[\u0013]\u0015\\\fd\u0000F\u0000Y\u0004@\u0004F2D\u0004WAR\u000eFAu$gAD\u0000F\u0000Y\u0004@\u0004FAS\u0004Z\u0004F\u0000@\b[\u000f\u001a"
         )
      );
   }

   @Override
   public AlgorithmParameters engineGenerateParameters() {
      byte[] abyte1 = new byte[12];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = new SecureRandom();
      }

      this.spr_u203C_.nextBytes(abyte);

      try {
         AlgorithmParameters algorithmparameters;
         (algorithmparameters = this.spr_u2157__u233C_/* $VF was: spr⅗⌼ */(sprxfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("BlL"))).init(new sprtnk(abyte, 12).spr_u2018_/* $VF was: spr‘ */());
         return algorithmparameters;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }
   }
}
