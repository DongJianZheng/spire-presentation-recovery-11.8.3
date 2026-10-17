package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.cert.X509Certificate;
import javax.security.auth.x500.X500Principal;

public class spruel extends sprmhl {
   public spruel(X509Certificate x509certificate) {
      this(x509certificate.getIssuerX500Principal(), x509certificate.getSerialNumber());
   }

   public spruel(X500Principal x500principal, BigInteger biginteger) {
      super(sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(x500principal.getEncoded()), biginteger);
   }
}
