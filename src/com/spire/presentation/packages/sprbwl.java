package com.spire.presentation.packages;

import java.security.cert.CRLException;
import java.security.cert.X509CRL;

public class sprbwl extends sprpxl {
   public sprbwl(X509CRL x509crl) throws CRLException {
      super(sprffm.spr_u2531__u201C_/* $VF was: spr┱“ */(x509crl.getEncoded()));
   }
}
