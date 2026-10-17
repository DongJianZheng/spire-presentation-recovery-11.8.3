package com.spire.presentation.packages;

import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;

public class sprowl extends sprtpl {
   public sprowl(X509Certificate x509certificate) throws CertificateEncodingException {
      super(sprndm.spr_u2531__u201C_/* $VF was: spr┱“ */(x509certificate.getEncoded()));
   }
}
