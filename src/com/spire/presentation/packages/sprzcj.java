package com.spire.presentation.packages;

import java.security.Provider;
import java.security.SecureRandom;
import java.security.SecureRandomSpi;

public class sprzcj extends SecureRandom {
   public sprzcj(Object[] aobject) {
      super((SecureRandomSpi)aobject[1], (Provider)aobject[0]);
   }
}
