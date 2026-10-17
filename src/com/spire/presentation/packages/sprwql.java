package com.spire.presentation.packages;

import java.security.Provider;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;

public class sprwql extends sprvol {
   private final Provider spr_u2031_;

   @Override
   public CertificateFactory spr_u2587_/* $VF was: spr▇ */(String s) throws CertificateException {
      return CertificateFactory.getInstance(s, this.spr_u2031_);
   }

   public sprwql(Provider provider) {
      this.spr_u2031_ = provider;
   }
}
