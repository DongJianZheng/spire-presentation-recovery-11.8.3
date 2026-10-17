package com.spire.presentation.packages;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;

/** @deprecated */
public class sprhve extends X509CertSelector implements sprhd {
   @Override
   public Object clone() {
      return (sprhve)super.clone();
   }

   @Override
   public boolean match(Certificate certificate) {
      return this.spr_u2021_/* $VF was: spr‡ */(certificate);
   }

   public static sprhve spr_u2522__u201C_/* $VF was: spr┢“ */(X509CertSelector x509certselector) {
      if (x509certselector == null) {
         throw new IllegalArgumentException(
            spriifa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u001e\u0013\u0013\u001c\u0012\u0006]\u0011\u000f\u0017\u001c\u0006\u0018R\u001b\u0000\u0012\u001f]\u001c\b\u001e\u0011R\u000e\u0017\u0011\u0017\u001e\u0006\u0012\u0000"
            )
         );
      }

      sprhve sprhve = new sprhve();
      sprhve.setAuthorityKeyIdentifier(x509certselector.getAuthorityKeyIdentifier());
      sprhve.setBasicConstraints(x509certselector.getBasicConstraints());
      sprhve.setCertificate(x509certselector.getCertificate());
      sprhve.setCertificateValid(x509certselector.getCertificateValid());
      sprhve.setMatchAllSubjectAltNames(x509certselector.getMatchAllSubjectAltNames());

      try {
         sprhve.setPathToNames(x509certselector.getPathToNames());
         sprhve.setExtendedKeyUsage(x509certselector.getExtendedKeyUsage());
         sprhve.setNameConstraints(x509certselector.getNameConstraints());
         sprhve.setPolicy(x509certselector.getPolicy());
         sprhve.setSubjectPublicKeyAlgID(x509certselector.getSubjectPublicKeyAlgID());
         sprhve.setSubjectAlternativeNames(x509certselector.getSubjectAlternativeNames());
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprolha.spr_u2156__u201C_/* $VF was: spr⅖“ */("fnqsq<jr#lbopyg<jr#ofpf\u007fwsq&#")).append(ioexception).toString()
         );
      }

      sprhve.setIssuer(x509certselector.getIssuer());
      sprhve.setKeyUsage(x509certselector.getKeyUsage());
      sprhve.setPrivateKeyValid(x509certselector.getPrivateKeyValid());
      sprhve.setSerialNumber(x509certselector.getSerialNumber());
      sprhve.setSubject(x509certselector.getSubject());
      sprhve.setSubjectKeyIdentifier(x509certselector.getSubjectKeyIdentifier());
      sprhve.setSubjectPublicKey(x509certselector.getSubjectPublicKey());
      return sprhve;
   }

   @Override
   public boolean spr_u2021_/* $VF was: spr‡ */(Object object) {
      if (!(object instanceof X509Certificate)) {
         return false;
      }

      X509Certificate x509certificate = (X509Certificate)object;
      return super.match(x509certificate);
   }
}
