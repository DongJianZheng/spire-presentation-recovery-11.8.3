package com.spire.presentation.packages;

import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.Provider;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;

public class sprwrd {
   public static sprqzd spr_u25CF__u21A0_/* $VF was: spr●↠ */(X509Certificate x509certificate) throws CertificateEncodingException {
      return sprqzd.spr_u2531__u201C_/* $VF was: spr┱“ */(x509certificate.getTBSCertificate());
   }

   public static sprvre spr_u232E__u21A0_/* $VF was: spr⌮↠ */(X509Certificate x509certificate) throws CertificateEncodingException {
      sprcge sprcge = com.spire.presentation.packages.sprcge.spr_u2531__u201C_/* $VF was: spr┱“ */(x509certificate.getEncoded());
      return new sprvre(sprcge.spr_u2022_/* $VF was: spr• */(), x509certificate.getSerialNumber());
   }

   public static spra spr_u25A2__u2031_/* $VF was: spr▢‱ */(AlgorithmParameters algorithmparameters) throws sprlqd {
      try {
         return sproib.spr_u25A2__u2031_/* $VF was: spr▢‱ */(algorithmparameters);
      } catch (IOException ioexception) {
         throw new sprlqd(
            new StringBuilder()
               .insert(0, sprbgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z<W3V)\u00198A)K<Z)\u0019-X/X0\\)\\/Jg\u0019"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   public static byte[] spr_u2530__u21A1_/* $VF was: spr┰↡ */(X509Certificate x509certificate) {
      byte[] abyte;
      return (abyte = x509certificate.getExtensionValue(sprtie.spr_u00AE_.spr_u2539__u2018_/* $VF was: spr┹‘ */())) != null
         ? sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()
         : null;
   }

   public static void spr_u203C__u2022_/* $VF was: spr‼• */(AlgorithmParameters algorithmparameters, spra spra) throws sprlqd {
      try {
         sproib.spr_u203C__u2022_/* $VF was: spr‼• */(algorithmparameters, spra);
      } catch (IOException ioexception) {
         throw new sprlqd(sprxll.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\"&?&p1>7?09:7t187;\"=$<=t 5\"5=1$1\"'~"), ioexception);
      }
   }

   public static sprzxd spr_u2326__u21A0_/* $VF was: spr⌦↠ */(Provider provider) {
      return provider != null ? new sprzxd(new sprqrd(provider)) : new sprzxd(new sprypd());
   }

   public static sprzxd spr_u215C__u21A1_/* $VF was: spr⅜↡ */(String s) {
      return s != null ? new sprzxd(new sprbqd(s)) : new sprzxd(new sprypd());
   }
}
