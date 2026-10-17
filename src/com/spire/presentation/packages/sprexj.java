package com.spire.presentation.packages;


import com.spire.presentation.packages.sprhd;
import com.spire.presentation.packages.sprqtj;
import com.spire.presentation.packages.sprqzj;
import java.security.cert.CertSelector;
import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.security.cert.Certificate;
import java.security.cert.X509CertSelector;
import java.util.Collection;

public class sprexj<T extends Certificate> implements sprhd<T> {
   private final CertSelector spr_u2031_;


   private sprexj(CertSelector selector) {
      this(selector, null);
   }

   public sprexj(CertSelector selector, sprqzj access) {
      this.spr_u2031_ = (CertSelector)selector.clone();
   }

   public static Collection<? extends Certificate> spr_u2446__u2444_/* $VF was: spr⑆⑄ */(sprexj sprexj, CertStore certstore) throws CertStoreException {
      return certstore.getCertificates(new sprqtj(sprexj));
   }

   public boolean spr_u2547__u2440_/* $VF was: spr╇⑀ */(Certificate certificate) {
      return this.spr_u2031_.match(certificate);
   }

   @Override
   public Object clone() {
      return new sprexj(this.spr_u2031_);
   }

   public Certificate spr_u2023__uFEFF__u2014_/* $VF was: spr‣﻿— */() {
      return this.spr_u2031_ instanceof X509CertSelector ? ((X509CertSelector)this.spr_u2031_).getCertificate() : null;
   }

   public static /* synthetic */ CertSelector spr_u2586__u2440_(sprexj arg0) {
        return arg0.spr_u2031_;
    }

   public boolean spr_u2021_(java.lang.Object arg0) {
      java.security.cert.Certificate recoveredValue0 = (java.security.cert.Certificate)((java.lang.Object)(arg0));
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprexj)(this)).spr_u2547__u2440_((java.security.cert.Certificate)(recoveredValue0));
      return recoveredValue1;
   }

}
