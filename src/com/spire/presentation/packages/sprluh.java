package com.spire.presentation.packages;

import java.security.cert.CertPath;
import java.security.cert.CertPathValidatorException;

public class sprluh extends CertPathValidatorException {
   public sprluh(String s, Throwable throwable, CertPath certpath, int i) {
      super(s, throwable, certpath, i);
   }
}
