package com.spire.presentation.packages;

import java.security.NoSuchProviderException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;

public class sprrtd extends sprmtd {
   private final String spr_u2031_;

   @Override
   public CertificateFactory spr_u2587_/* $VF was: spr▇ */(String s) throws CertificateException, NoSuchProviderException {
      return CertificateFactory.getInstance(s, this.spr_u2031_);
   }

   public sprrtd(String s) {
      this.spr_u2031_ = s;
   }
}
