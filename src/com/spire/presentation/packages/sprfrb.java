package com.spire.presentation.packages;

import java.io.IOException;
import java.security.cert.CRLException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509CRL;
import java.security.cert.X509Certificate;

public class sprfrb {
   public static sprfjb spr_u2580__u2031_/* $VF was: spr▀‱ */(X509Certificate x509certificate) throws CertificateEncodingException {
      try {
         sprqzd sprqzd = com.spire.presentation.packages.sprqzd.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(x509certificate.getTBSCertificate()));
         return new sprfjb(spruib.spr_u2531__u201C_/* $VF was: spr┱“ */(sprqzd.spr_u2022_/* $VF was: spr• */()));
      } catch (IOException ioexception) {
         throw new CertificateEncodingException(ioexception.toString());
      }
   }

   public static sprfjb spr_u2594__u2031_/* $VF was: spr▔‱ */(X509CRL x509crl) throws CRLException {
      try {
         sprxbe sprxbe = com.spire.presentation.packages.sprxbe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(x509crl.getTBSCertList()));
         return new sprfjb(spruib.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxbe.spr_u2022_/* $VF was: spr• */()));
      } catch (IOException ioexception) {
         throw new CRLException(ioexception.toString());
      }
   }

   public static sprfjb spr_u250A__u2022_/* $VF was: spr┊• */(X509Certificate x509certificate) throws CertificateEncodingException {
      try {
         sprqzd sprqzd = com.spire.presentation.packages.sprqzd.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(x509certificate.getTBSCertificate()));
         return new sprfjb(spruib.spr_u2531__u201C_/* $VF was: spr┱“ */(sprqzd.spr_u2019__u203B_/* $VF was: spr’※ */()));
      } catch (IOException ioexception) {
         throw new CertificateEncodingException(ioexception.toString());
      }
   }
}
