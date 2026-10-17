package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;

public class sprefc extends sprrkb {
   @Override
   public AlgorithmParameters engineGenerateParameters() {
      byte[] abyte1 = new byte[8];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = new SecureRandom();
      }

      this.spr_u2031_.nextBytes(abyte);

      try {
         AlgorithmParameters algorithmparameters;
         (algorithmparameters = AlgorithmParameters.getInstance(sprfjn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00142s"), "BC")).init(new IvParameterSpec(abyte));
         return algorithmparameters;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      throw new InvalidAlgorithmParameterException(
         sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003-m182=-?6(&m\u0003!%\"0$6%/\u001d#?# '9'?\u0011='.b+-?b\u001f\u0001xb=#?# '9'?b*'#'?#9+\",c")
      );
   }
}
