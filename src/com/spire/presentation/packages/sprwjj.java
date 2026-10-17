package com.spire.presentation.packages;

import java.security.spec.PSSParameterSpec;

public class sprwjj extends sprxhj {
   public sprwjj() {
      super(new sprbbl(), new PSSParameterSpec("SHA-224", "SHAKE128", null, 28, 1));
   }
}
