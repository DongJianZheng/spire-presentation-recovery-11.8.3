package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;

public class sprhbc extends sprrkb {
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
         (algorithmparameters = AlgorithmParameters.getInstance(sprrnm.spr_u2156__u201C_/* $VF was: spr⅖“ */("JZ."), "BC")).init(new IvParameterSpec(abyte));
         return algorithmparameters;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      throw new InvalidAlgorithmParameterException(
         sprgon.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "3<] \b#\r<\u000f'\u00187]\u0012\u00114\u0012!\u0014'\u0015>-2\u000f2\u00106\t6\u000f\u0000\r6\u001es\u001b<\u000fs/\u0010Ks\r2\u000f2\u00106\t6\u000fs\u001a6\u00136\u000f2\t:\u0012=S"
         )
      );
   }
}
