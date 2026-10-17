package com.spire.presentation.packages;

import java.security.spec.PSSParameterSpec;

public class sprlkj extends sprxhj {
   public sprlkj() {
      super(new sprbbl(), new PSSParameterSpec("SHA1", "SHAKE128", null, 20, 1));
   }
}
