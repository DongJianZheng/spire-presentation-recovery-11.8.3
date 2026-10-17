package com.spire.presentation.packages;

import java.security.AlgorithmParameterGeneratorSpi;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.DHGenParameterSpec;
import javax.crypto.spec.DHParameterSpec;

public class sprjnc extends AlgorithmParameterGeneratorSpi {
   public SecureRandom spr_u203C_;
   public int spr_u201D_ = 1024;
   private int spr_u2031_ = 0;

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      if (!(algorithmparameterspec instanceof DHGenParameterSpec)) {
         throw new InvalidAlgorithmParameterException(
            spryvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019I}q<s<l8u8s}f8o8s<u2s}s8p(h/d.!<!\u0019I\u001ad3Q<s<l8u8s\u000eq8b}g2s}h3h)h<m4r<u4n3")
         );
      }

      DHGenParameterSpec dhgenparameterspec = (DHGenParameterSpec)algorithmparameterspec;
      this.spr_u201D_ = dhgenparameterspec.getPrimeSize();
      this.spr_u2031_ = dhgenparameterspec.getExponentSize();
      this.spr_u203C_ = securerandom;
   }

   @Override
   public void engineInit(int i, SecureRandom securerandom) {
      this.spr_u201D_ = i;
      this.spr_u203C_ = securerandom;
   }

   @Override
   public AlgorithmParameters engineGenerateParameters() {
      sprvnd sprvndx = new sprvnd();
      sprvnd sprvndx__local39_14 = sprvndx;
      if (this.spr_u203C_ != null) {
         sprvndx__local39_14.spr_u2532__uFE3C_/* $VF was: spr┲︼ */(this.spr_u201D_, 20, this.spr_u203C_);
      } else {
         sprvndx__local39_14.spr_u2532__uFE3C_/* $VF was: spr┲︼ */(this.spr_u201D_, 20, new SecureRandom());
      }

      sprpgd sprpgd = sprvndx__local39_14.spr_u2580__uFE3B_/* $VF was: spr▀︻ */();

      try {
         AlgorithmParameters algorithmparameters = AlgorithmParameters.getInstance(sprnhl.spr_u2156__u201C_/* $VF was: spr⅖“ */("]5_8u8t"), "BC");
         algorithmparameters.init(new DHParameterSpec(sprpgd.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprpgd.spr_u2584__u2020_/* $VF was: spr▄† */(), this.spr_u2031_));
         return algorithmparameters;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }
   }
}
