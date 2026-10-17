package com.spire.presentation.packages;

import java.security.cert.X509Certificate;
import java.util.Date;
import javax.security.auth.x500.X500Principal;

public class sprktd extends sprqyd {
   public sprktd(X500Principal x500principal, Date date) {
      super(spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(x500principal.getEncoded()), date);
   }

   public sprktd(X509Certificate x509certificate, Date date) {
      this(x509certificate.getSubjectX500Principal(), date);
   }
}
