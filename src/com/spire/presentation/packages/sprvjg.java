package com.spire.presentation.packages;

import java.security.cert.CRL;
import java.security.cert.X509CRL;
import java.util.List;

public class sprvjg implements sprhd<CRL> {
   public final sprzhg spr_u201D_;
   public final java.util.List spr_u2031_;

   public sprvjg(sprzhg sprzhg, List list) {
      this.spr_u201D_ = sprzhg;
      this.spr_u2031_ = list;
   }

   @Override
   public Object clone() {
      return this;
   }

   public boolean spr_u322B__u20E1__u2327_/* $VF was: spr㈫⃡⌧ */(CRL crl) {
      if (!(crl instanceof X509CRL)) {
         return false;
      }

      this.spr_u2031_.add(((X509CRL)crl).getIssuerX500Principal());
      return false;
   }

   public boolean spr_u2021_(java.lang.Object arg0) {
      java.security.cert.CRL recoveredValue0 = (java.security.cert.CRL)((java.lang.Object)(arg0));
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprvjg)(this)).spr_u322B__u20E1__u2327_((java.security.cert.CRL)(recoveredValue0));
      return recoveredValue1;
   }

}
