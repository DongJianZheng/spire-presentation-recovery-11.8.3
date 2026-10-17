package com.spire.presentation.packages;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;

/** @deprecated */
public class sprgma extends X509CertSelector implements sprb {
   @Override
   public boolean spr_u2021_/* $VF was: spr‡ */(Object object) {
      if (!(object instanceof X509Certificate)) {
         return false;
      }

      X509Certificate x509certificate = (X509Certificate)object;
      return super.match(x509certificate);
   }

   @Override
   public boolean match(Certificate certificate) {
      return this.spr_u2021_/* $VF was: spr‡ */(certificate);
   }

   @Override
   public Object clone() {
      return (sprgma)super.clone();
   }

   public static sprgma spr_u2522__u201C_/* $VF was: spr┢“ */(X509CertSelector x509certselector) {
      if (x509certselector == null) {
         throw new IllegalArgumentException(sprvjn.spr_u2156__u201C_/* $VF was: spr⅖“ */("]4P;Q!\u001e6L0_![uX'Q8\u001e;K9RuM0R0]!Q'"));
      }

      sprgma sprgma = new sprgma();
      sprgma.setAuthorityKeyIdentifier(x509certselector.getAuthorityKeyIdentifier());
      sprgma.setBasicConstraints(x509certselector.getBasicConstraints());
      sprgma.setCertificate(x509certselector.getCertificate());
      sprgma.setCertificateValid(x509certselector.getCertificateValid());
      sprgma.setMatchAllSubjectAltNames(x509certselector.getMatchAllSubjectAltNames());

      try {
         sprgma.setPathToNames(x509certselector.getPathToNames());
         sprgma.setExtendedKeyUsage(x509certselector.getExtendedKeyUsage());
         sprgma.setNameConstraints(x509certselector.getNameConstraints());
         sprgma.setPolicy(x509certselector.getPolicy());
         sprgma.setSubjectPublicKeyAlgID(x509certselector.getSubjectPublicKeyAlgID());
         sprgma.setSubjectAlternativeNames(x509certselector.getSubjectAlternativeNames());
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprefs.spr_u2156__u201C_/* $VF was: spr⅖“ */("k(|5|zg4.*o)}?jzg4.)k6k9z5|`.")).append(ioexception).toString()
         );
      }

      sprgma.setIssuer(x509certselector.getIssuer());
      sprgma.setKeyUsage(x509certselector.getKeyUsage());
      sprgma.setPrivateKeyValid(x509certselector.getPrivateKeyValid());
      sprgma.setSerialNumber(x509certselector.getSerialNumber());
      sprgma.setSubject(x509certselector.getSubject());
      sprgma.setSubjectKeyIdentifier(x509certselector.getSubjectKeyIdentifier());
      sprgma.setSubjectPublicKey(x509certselector.getSubjectPublicKey());
      return sprgma;
   }
}
