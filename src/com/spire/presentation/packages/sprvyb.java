package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;

public class sprvyb extends sprrkb {
   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      throw new InvalidAlgorithmParameterException(
         sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            ".\u0015@\t\u0015\n\u0010\u0015\u0012\u000e\u0005\u001e@;\f\u001d\u000f\b\t\u000e\b\u00170\u001b\u0012\u001b\r\u001f\u0014\u001f\u0012)\u0010\u001f\u0003Z\u0006\u0015\u0012Z!?3Z\u0010\u001b\u0012\u001b\r\u001f\u0014\u001f\u0012Z\u0007\u001f\u000e\u001f\u0012\u001b\u0014\u0013\u000f\u0014N"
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
         (algorithmparameters = AlgorithmParameters.getInstance(sprhbh.spr_u2156__u201C_/* $VF was: spr⅖“ */("bIp"), "BC")).init(new IvParameterSpec(abyte));
         return algorithmparameters;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }
   }
}
