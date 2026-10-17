package com.spire.presentation.packages;

import javax.crypto.spec.OAEPParameterSpec;

public class sprkmc extends sprchc {
   public sprkmc() {
      super(OAEPParameterSpec.DEFAULT);
   }
}
