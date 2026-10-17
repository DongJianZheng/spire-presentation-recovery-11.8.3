package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;

public class sprcec extends sprrkb {
   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      throw new InvalidAlgorithmParameterException(
         sprinq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000sno;l>s<h+xn]\"{!n'h&q\u001e}<}#y:y<O>y-<(s<<\r]\u001dH{<>}<}#y:y<<)y y<}:u!r`")
      );
   }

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
         (algorithmparameters = AlgorithmParameters.getInstance(sprjtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("O9_,9"), "BC")).init(new IvParameterSpec(abyte));
         return algorithmparameters;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }
   }
}
