package com.spire.presentation.packages;

import java.security.cert.CRL;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLSelector;
import java.util.List;

public class sprwgg extends X509CRLSelector {
   public final sprzhg spr_u201D_;
   public final java.util.List spr_u2031_;

   @Override
   public boolean match(CRL crl) {
      if (!(crl instanceof X509CRL)) {
         return false;
      }

      this.spr_u2031_.add(((X509CRL)crl).getIssuerX500Principal());
      return false;
   }

   public sprwgg(sprzhg sprzhg, List list) {
      this.spr_u201D_ = sprzhg;
      this.spr_u2031_ = list;
   }
}
