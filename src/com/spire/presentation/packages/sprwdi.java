package com.spire.presentation.packages;

import java.io.IOException;
import java.security.cert.CRLException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509CRL;
import java.security.cert.X509Certificate;

public class sprwdi {
   public static sprdzh spr_u2594__u2031_/* $VF was: spr▔‱ */(X509CRL x509crl) throws CRLException {
      try {
         sprtfm sprtfm = com.spire.presentation.packages.sprtfm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(x509crl.getTBSCertList()));
         return new sprdzh(sprjii.spr_u2531__u201C_/* $VF was: spr┱“ */(sprtfm.spr_u2022_/* $VF was: spr• */()));
      } catch (IOException ioexception) {
         throw new CRLException(ioexception.toString());
      }
   }

   public static sprdzh spr_u250A__u2022_/* $VF was: spr┊• */(X509Certificate x509certificate) throws CertificateEncodingException {
      try {
         sprzzl sprzzl = com.spire.presentation.packages.sprzzl.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(x509certificate.getTBSCertificate()));
         return new sprdzh(sprjii.spr_u2531__u201C_/* $VF was: spr┱“ */(sprzzl.spr_u2019__u203B_/* $VF was: spr’※ */()));
      } catch (IOException ioexception) {
         throw new CertificateEncodingException(ioexception.toString());
      }
   }

   public static sprdzh spr_u2580__u2031_/* $VF was: spr▀‱ */(X509Certificate x509certificate) throws CertificateEncodingException {
      try {
         sprzzl sprzzl = com.spire.presentation.packages.sprzzl.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(x509certificate.getTBSCertificate()));
         return new sprdzh(sprjii.spr_u2531__u201C_/* $VF was: spr┱“ */(sprzzl.spr_u2022_/* $VF was: spr• */()));
      } catch (IOException ioexception) {
         throw new CertificateEncodingException(ioexception.toString());
      }
   }
}
