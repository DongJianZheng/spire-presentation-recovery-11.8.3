package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;

public class sprwcc extends sprrkb {
   public AlgorithmParameters engineGenerateParameters() {
      byte[] var10000 = new byte[16];
      boolean var10002 = true;
      byte[] var1 = var10000;
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = new SecureRandom();
      }

      this.spr_u2031_.nextBytes(var1);

      try {
         AlgorithmParameters var2;
         (var2 = AlgorithmParameters.getInstance(sprmah.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016\n\u0002\u0011c}`qf"), "BC")).init(new IvParameterSpec(var1));
         return var2;
      } catch (Exception var4) {
         throw new RuntimeException(var4.getMessage());
      }
   }

   public void engineInit(AlgorithmParameterSpec arg0, SecureRandom arg1) throws InvalidAlgorithmParameterException {
      throw new InvalidAlgorithmParameterException(
         sprgpx.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "(\u0014F\b\u0013\u000b\u0016\u0014\u0014\u000f\u0003\u001fF:\n\u001c\t\t\u000f\u000f\u000e\u00166\u001a\u0014\u001a\u000b\u001e\u0012\u001e\u0014(\u0016\u001e\u0005[\u0000\u0014\u0014[!45/TCWOQ[\u0016\u001a\u0014\u001a\u000b\u001e\u0012\u001e\u0014[\u0001\u001e\b\u001e\u0014\u001a\u0012\u0012\t\u0015H"
         )
      );
   }
}
