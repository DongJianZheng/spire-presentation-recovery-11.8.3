package com.spire.presentation.packages;

import java.security.AlgorithmParameterGeneratorSpi;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;

public abstract class sprrgc extends AlgorithmParameterGeneratorSpi {
   public SecureRandom spr_u201D_;
   public int spr_u2031_ = 1024;

   @Override
   public AlgorithmParameters engineGenerateParameters() {
      sprqjd sprqjdx = new sprqjd();
      sprqjd sprqjdx__local16_14 = sprqjdx;
      if (this.spr_u201D_ != null) {
         sprqjdx__local16_14.spr_u2532__uFE3C_/* $VF was: spr┲︼ */(this.spr_u2031_, 2, this.spr_u201D_);
      } else {
         byte b0 = 2;
         sprqjdx__local16_14.spr_u2532__uFE3C_/* $VF was: spr┲︼ */(this.spr_u2031_, 2, new SecureRandom());
      }

      sprcfd sprcfd = sprqjdx__local16_14.spr_u2580__uFE3B_/* $VF was: spr▀︻ */();

      try {
         AlgorithmParameters algorithmparameters;
         (algorithmparameters = AlgorithmParameters.getInstance(sprtxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u0007{\u001c\u001b|\u0019x"), "BC"))
            .init(new sprnnb(new sprrob(sprcfd.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprcfd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), sprcfd.spr_u2026__u00A9_/* $VF was: spr…© */())));
         return algorithmparameters;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      throw new InvalidAlgorithmParameterException(
         sprhur.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ecp\u007f%| c\"x5hpM<k?~9x8a\u0000m\"m=i$i\"_ i3,6c\",\u0017C\u0003Xc8a<p|1~1a5x5~pk5b5~1x9c>\"")
      );
   }

   @Override
   public void engineInit(int i, SecureRandom securerandom) {
      this.spr_u2031_ = i;
      this.spr_u201D_ = securerandom;
   }
}
