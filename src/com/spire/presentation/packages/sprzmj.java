package com.spire.presentation.packages;

import java.security.spec.PSSParameterSpec;

public class sprzmj extends sprxhj {
   public sprzmj() {
      super(new sprbbl(), new PSSParameterSpec("SHA3-256", "SHAKE256", null, 32, 1));
   }
}
