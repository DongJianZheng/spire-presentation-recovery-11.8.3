package com.spire.presentation.packages;

import java.security.spec.PSSParameterSpec;

public class sprilj extends sprxhj {
   public sprilj() {
      super(new sprbbl(), new PSSParameterSpec("SHA-384", "SHAKE128", null, 48, 1));
   }
}
