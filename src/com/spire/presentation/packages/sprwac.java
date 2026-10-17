package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;

public class sprwac extends sprrkb {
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
         (algorithmparameters = AlgorithmParameters.getInstance(sprxra.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u0019o\u001dn\u0014k\u0019"), "BC"))
            .init(new IvParameterSpec(abyte));
         return algorithmparameters;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      throw new InvalidAlgorithmParameterException(
         sprpaia.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "4\u0013Z\u000f\u000f\f\n\u0013\b\b\u001f\u0018Z=\u0016\u001b\u0015\u000e\u0013\b\u0012\u0011*\u001d\b\u001d\u0017\u0019\u000e\u0019\b/\n\u0019\u0019\\\u001c\u0013\b\\9\u001d\u0017\u0019\u0016\u0010\u0013\u001dZ\f\u001b\u000e\u001b\u0011\u001f\b\u001f\u000eZ\u001b\u001f\u0012\u001f\u000e\u001b\b\u0013\u0013\u0014R"
         )
      );
   }
}
