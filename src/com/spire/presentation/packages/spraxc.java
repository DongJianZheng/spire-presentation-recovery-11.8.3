package com.spire.presentation.packages;

import java.security.AlgorithmParameterGeneratorSpi;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.DHGenParameterSpec;
import javax.crypto.spec.DHParameterSpec;

public class spraxc extends AlgorithmParameterGeneratorSpi {
   public SecureRandom spr_u203C_;
   private int spr_u201D_;
   public int spr_u2031_ = 1024;

   @Override
   public AlgorithmParameters engineGenerateParameters() {
      sprbgd sprbgdx = new sprbgd();
      sprbgd sprbgdx__local19_14 = sprbgdx;
      if (this.spr_u203C_ != null) {
         sprbgdx__local19_14.spr_u2532__uFE3C_/* $VF was: spr┲︼ */(this.spr_u2031_, 20, this.spr_u203C_);
      } else {
         sprbgdx__local19_14.spr_u2532__uFE3C_/* $VF was: spr┲︼ */(this.spr_u2031_, 20, new SecureRandom());
      }

      sprzmd sprzmd = sprbgdx__local19_14.spr_u2580__uFE3B_/* $VF was: spr▀︻ */();

      try {
         AlgorithmParameters algorithmparameters = AlgorithmParameters.getInstance(sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("/U"), "BC");
         algorithmparameters.init(new DHParameterSpec(sprzmd.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprzmd.spr_u2584__u2020_/* $VF was: spr▄† */(), this.spr_u201D_));
         return algorithmparameters;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      if (!(algorithmparameterspec instanceof DHGenParameterSpec)) {
         throw new InvalidAlgorithmParameterException(
            sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u001bk\u007fS>Q>N:W:Q\u007fD:M:Q>W0Q\u007fQ:R*J-F,\u0003>\u0003\u001bk\u0018F1s>Q>N:W:Q\fS:@\u007fE0Q\u007fJ1J+J>O6P>W6L1"
            )
         );
      }

      DHGenParameterSpec dhgenparameterspec = (DHGenParameterSpec)algorithmparameterspec;
      this.spr_u2031_ = dhgenparameterspec.getPrimeSize();
      this.spr_u201D_ = dhgenparameterspec.getExponentSize();
      this.spr_u203C_ = securerandom;
   }

   public spraxc() {
      this.spr_u201D_ = 0;
   }

   @Override
   public void engineInit(int i, SecureRandom securerandom) {
      this.spr_u2031_ = i;
      this.spr_u203C_ = securerandom;
   }
}
