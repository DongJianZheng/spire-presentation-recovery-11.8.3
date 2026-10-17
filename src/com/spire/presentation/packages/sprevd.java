package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.cert.X509Certificate;
import javax.security.auth.x500.X500Principal;

public class sprevd extends sprgwd {
   public sprevd(X500Principal x500principal, BigInteger biginteger) {
      super(spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(x500principal.getEncoded()), biginteger);
   }

   public sprevd(X509Certificate x509certificate) {
      this(x509certificate.getIssuerX500Principal(), x509certificate.getSerialNumber());
   }
}
