package com.spire.presentation.packages;

import java.security.spec.PSSParameterSpec;

public class sprfrj extends sprxhj {
   public sprfrj() {
      super(new sprbbl(), new PSSParameterSpec("SHA-512", "SHAKE128", null, 64, 1));
   }
}
