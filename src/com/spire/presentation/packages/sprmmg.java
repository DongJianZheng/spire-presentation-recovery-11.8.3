package com.spire.presentation.packages;

import java.security.cert.CertPathValidatorException;

public class sprmmg extends CertPathValidatorException {
   public sprmmg(String s) {
      super(s);
   }

   public sprmmg(String s, Throwable throwable) {
      super(s, throwable);
   }
}
