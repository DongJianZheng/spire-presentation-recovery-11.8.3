package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;

public class sprodj extends spraci {
   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      throw new InvalidAlgorithmParameterException(
         sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            ";(U4\u00007\u0005(\u00073\u0010#U\u0006\u0019 \u001a5\u001c3\u001d*%&\u0007&\u0018\"\u0001\"\u0007\u0014\u0005\"\u0016g\u0013(\u0007g4\u0002&g\u0005&\u0007&\u0018\"\u0001\"\u0007g\u0012\"\u001b\"\u0007&\u0001.\u001a)["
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
         (algorithmparameters = this.spr_u2157__u233C_/* $VF was: spr⅗⌼ */(sprzvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("r\u0004x")))
            .init(new sprsek(abyte, 16).spr_u2018_/* $VF was: spr‘ */());
         return algorithmparameters;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }
   }
}
