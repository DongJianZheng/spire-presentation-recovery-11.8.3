package com.spire.presentation.packages;

import java.security.AlgorithmParameterGeneratorSpi;
import java.security.SecureRandom;

public abstract class sprrkb extends AlgorithmParameterGeneratorSpi {
   public int spr_u201D_ = 1024;
   public SecureRandom spr_u2031_;

   @Override
   public void engineInit(int i, SecureRandom securerandom) {
      this.spr_u201D_ = i;
      this.spr_u2031_ = securerandom;
   }
}
