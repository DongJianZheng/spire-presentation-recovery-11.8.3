package com.spire.presentation.packages;

import java.security.cert.CRL;
import java.security.cert.X509CRLSelector;

public class sprswj extends X509CRLSelector {
   private final sprlxj spr_u2031_;

   public sprswj(sprlxj sprlxj) {
      this.spr_u2031_ = sprlxj;
      if (sprlxj.spr_u06E9__u2440_/* $VF was: spr۩⑀ */(sprlxj) instanceof X509CRLSelector) {
         X509CRLSelector x509crlselector;
         X509CRLSelector x509crlselector1 = x509crlselector = (X509CRLSelector)sprlxj.spr_u06E9__u2440_/* $VF was: spr۩⑀ */(sprlxj);
         this.setCertificateChecking(x509crlselector.getCertificateChecking());
         this.setDateAndTime(x509crlselector.getDateAndTime());
         this.setIssuers(x509crlselector.getIssuers());
         this.setMinCRLNumber(x509crlselector.getMinCRL());
         this.setMaxCRLNumber(x509crlselector1.getMaxCRL());
      }
   }

   @Override
   public boolean match(CRL crl) {
      return this.spr_u2031_ == null ? crl != null : this.spr_u2031_.spr_u322B__u20E1__u2327_/* $VF was: spr㈫⃡⌧ */(crl);
   }
}
