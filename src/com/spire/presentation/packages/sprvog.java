package com.spire.presentation.packages;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;

public class sprvog extends X509CertSelector implements sprhd {
   @Override
   public Object clone() {
      return (sprvog)super.clone();
   }

   @Override
   public boolean match(Certificate certificate) {
      return this.spr_u2021_/* $VF was: spr‡ */(certificate);
   }

   @Override
   public boolean spr_u2021_/* $VF was: spr‡ */(Object object) {
      if (!(object instanceof X509Certificate)) {
         return false;
      }

      X509Certificate x509certificate = (X509Certificate)object;
      return super.match(x509certificate);
   }

   public static sprvog spr_u2522__u201C_/* $VF was: spr┢“ */(X509CertSelector x509certselector) {
      if (x509certselector == null) {
         throw new IllegalArgumentException(
            sprdhea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fQ\u0012^\u0013D\\S\u000eU\u001dD\u0019\u0010\u001aB\u0013]\\^\t\\\u0010\u0010\u000fU\u0010U\u001fD\u0013B")
         );
      }

      sprvog sprvog = new sprvog();
      sprvog.setAuthorityKeyIdentifier(x509certselector.getAuthorityKeyIdentifier());
      sprvog.setBasicConstraints(x509certselector.getBasicConstraints());
      sprvog.setCertificate(x509certselector.getCertificate());
      sprvog.setCertificateValid(x509certselector.getCertificateValid());
      sprvog.setMatchAllSubjectAltNames(x509certselector.getMatchAllSubjectAltNames());

      try {
         sprvog.setPathToNames(x509certselector.getPathToNames());
         sprvog.setExtendedKeyUsage(x509certselector.getExtendedKeyUsage());
         sprvog.setNameConstraints(x509certselector.getNameConstraints());
         sprvog.setPolicy(x509certselector.getPolicy());
         sprvog.setSubjectPublicKeyAlgID(x509certselector.getSubjectPublicKeyAlgID());
         sprvog.setSubjectAlternativeNames(x509certselector.getSubjectAlternativeNames());
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprdqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u007f`b`-{c2}s~ahv-{c2~wawnfb`72")).append(ioexception).toString()
         );
      }

      sprvog.setIssuer(x509certselector.getIssuer());
      sprvog.setKeyUsage(x509certselector.getKeyUsage());
      sprvog.setPrivateKeyValid(x509certselector.getPrivateKeyValid());
      sprvog.setSerialNumber(x509certselector.getSerialNumber());
      sprvog.setSubject(x509certselector.getSubject());
      sprvog.setSubjectKeyIdentifier(x509certselector.getSubjectKeyIdentifier());
      sprvog.setSubjectPublicKey(x509certselector.getSubjectPublicKey());
      return sprvog;
   }
}
