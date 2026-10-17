package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;

public class sprvvb extends sprrkb {
   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      throw new InvalidAlgorithmParameterException(
         sprfzk.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "+&E:\u00109\u0015&\u0017=\u0000-E\b\t.\n;\f=\r$5(\u0017(\b,\u0011,\u0017\u001a\u0015,\u0006i\u0003&\u0017i!\f6i\u0015(\u0017(\b,\u0011,\u0017i\u0002,\u000b,\u0017(\u0011 \n'K"
         )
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
         (algorithmparameters = AlgorithmParameters.getInstance("DES", "BC")).init(new IvParameterSpec(abyte));
         return algorithmparameters;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }
   }
}
