package com.spire.presentation.packages;

import java.security.cert.CRLException;
import java.security.cert.X509CRL;
import java.security.cert.X509Certificate;
import java.util.Date;
import javax.security.auth.x500.X500Principal;

public class sprtql extends sprbnl {
   public sprtql(X509Certificate x509certificate, Date date) {
      this(x509certificate.getSubjectX500Principal(), date);
   }

   public sprtql(X509CRL x509crl) throws CRLException {
      super(new sprbwl(x509crl));
   }

   public sprtql(X500Principal x500principal, Date date) {
      super(sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(x500principal.getEncoded()), date);
   }
}
