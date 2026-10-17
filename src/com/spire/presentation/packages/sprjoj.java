package com.spire.presentation.packages;

import java.security.spec.PSSParameterSpec;

public class sprjoj extends sprxhj {
   public sprjoj() {
      super(new sprbbl(), new PSSParameterSpec("SHA-224", "SHAKE256", null, 28, 1));
   }
}
