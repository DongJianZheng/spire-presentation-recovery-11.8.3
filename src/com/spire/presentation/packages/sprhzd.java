package com.spire.presentation.packages;

import java.security.Provider;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;

public class sprhzd extends sprmtd {
   private final Provider spr_u2031_;

   public sprhzd(Provider provider) {
      this.spr_u2031_ = provider;
   }

   @Override
   public CertificateFactory spr_u2587_/* $VF was: spr▇ */(String s) throws CertificateException {
      return CertificateFactory.getInstance(s, this.spr_u2031_);
   }
}
