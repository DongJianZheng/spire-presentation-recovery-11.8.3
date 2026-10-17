package com.spire.presentation.packages;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509CertSelector;

public class sprqtj extends X509CertSelector {
   private final sprexj spr_u2031_;

   @Override
   public boolean match(Certificate certificate) {
      return this.spr_u2031_ == null ? certificate != null : this.spr_u2031_.spr_u2547__u2440_/* $VF was: spr╇⑀ */(certificate);
   }

   public sprqtj(sprexj sprexj) {
      this.spr_u2031_ = sprexj;
      if (sprexj.spr_u2586__u2440_/* $VF was: spr▆⑀ */(sprexj) instanceof X509CertSelector) {
         X509CertSelector x509certselector;
         X509CertSelector x509certselector1 = x509certselector = (X509CertSelector)sprexj.spr_u2586__u2440_/* $VF was: spr▆⑀ */(sprexj);
         this.setAuthorityKeyIdentifier(x509certselector.getAuthorityKeyIdentifier());
         this.setBasicConstraints(x509certselector.getBasicConstraints());
         this.setCertificate(x509certselector.getCertificate());
         this.setCertificateValid(x509certselector.getCertificateValid());
         this.setKeyUsage(x509certselector.getKeyUsage());
         this.setMatchAllSubjectAltNames(x509certselector.getMatchAllSubjectAltNames());
         this.setPrivateKeyValid(x509certselector.getPrivateKeyValid());
         this.setSerialNumber(x509certselector.getSerialNumber());
         this.setSubjectKeyIdentifier(x509certselector.getSubjectKeyIdentifier());
         this.setSubjectPublicKey(x509certselector1.getSubjectPublicKey());

         try {
            this.setExtendedKeyUsage(x509certselector.getExtendedKeyUsage());
            this.setIssuer(x509certselector.getIssuerAsBytes());
            this.setNameConstraints(x509certselector.getNameConstraints());
            this.setPathToNames(x509certselector.getPathToNames());
            this.setPolicy(x509certselector.getPolicy());
            this.setSubject(x509certselector.getSubjectAsBytes());
            this.setSubjectAlternativeNames(x509certselector.getSubjectAlternativeNames());
            this.setSubjectPublicKeyAlgID(x509certselector.getSubjectPublicKeyAlgID());
         } catch (IOException ioexception) {
            throw new IllegalStateException(
               new StringBuilder()
                  .insert(0, sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("*X;\\hJ-U-Z<V:\u0019!W>X$P,\u0003h"))
                  .append(ioexception.getMessage())
                  .toString(),
               ioexception
            );
         }
      }
   }
}
