package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;

public class sprtyb extends sprrkb {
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
         (algorithmparameters = AlgorithmParameters.getInstance(sprplc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003\t(\r(\t#"), "BC")).init(new IvParameterSpec(abyte));
         return algorithmparameters;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      throw new InvalidAlgorithmParameterException(
         sprdgb.spr_u2156__u201C_/* $VF was: spr⅖“ */("BS,OyL|S~HiX,}`[cNeHdQ\\]~]aYxY~o|Yo\u001cjS~\u001cBSiWiSb\u001c|]~]aYxY~\u001ckYbY~]xUcR\"")
      );
   }
}
