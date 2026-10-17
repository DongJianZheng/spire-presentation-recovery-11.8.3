package com.spire.presentation.packages;

import java.security.spec.PSSParameterSpec;

public class sprbrj extends sprxhj {
   public sprbrj() {
      super(new sprbbl(), new PSSParameterSpec("SHA-256", "SHAKE128", null, 32, 1));
   }
}
