package com.spire.presentation.packages;

import java.security.spec.PSSParameterSpec;

public class sprirj extends sprxhj {
   public sprirj() {
      super(new sprbbl(), new PSSParameterSpec("SHA-384", "SHAKE256", null, 48, 1));
   }
}
