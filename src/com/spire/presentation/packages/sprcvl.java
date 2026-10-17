package com.spire.presentation.packages;

import java.security.cert.X509Certificate;
import javax.security.auth.x500.X500Principal;

public class sprcvl extends sprhwl {
   public sprcvl(X509Certificate x509certificate) {
      this(x509certificate.getIssuerX500Principal());
   }

   public sprcvl(X500Principal x500principal) {
      super(sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(x500principal.getEncoded()));
   }
}
