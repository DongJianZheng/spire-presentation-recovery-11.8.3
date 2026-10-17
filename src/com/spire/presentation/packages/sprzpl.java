package com.spire.presentation.packages;

import java.io.IOException;
import java.security.cert.X509CertSelector;

public class sprzpl {
   public sprdjl spr_u251A__u21A0_/* $VF was: spr┚↠ */(X509CertSelector x509certselector) {
      try {
         return x509certselector.getSubjectKeyIdentifier() != null
            ? new sprdjl(
               sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(x509certselector.getIssuerAsBytes()),
               x509certselector.getSerialNumber(),
               sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(x509certselector.getSubjectKeyIdentifier()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()
            )
            : new sprdjl(sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(x509certselector.getIssuerAsBytes()), x509certselector.getSerialNumber());
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprmwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012I\u0006E\u000bBGS\b\u0007\u0004H\tQ\u0002U\u0013\u0007\u000eT\u0014R\u0002U]\u0007"))
               .append(ioexception.getMessage())
               .toString()
         );
      }
   }

   public sprkol spr_u215B__u21A1_/* $VF was: spr⅛↡ */(X509CertSelector x509certselector) {
      try {
         return x509certselector.getSubjectKeyIdentifier() != null
            ? new sprkol(
               sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(x509certselector.getIssuerAsBytes()),
               x509certselector.getSerialNumber(),
               sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(x509certselector.getSubjectKeyIdentifier()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()
            )
            : new sprkol(sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(x509certselector.getIssuerAsBytes()), x509certselector.getSerialNumber());
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprxky.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u007fnsct/e`1l~agjc{1fb|djc51")).append(ioexception.getMessage()).toString()
         );
      }
   }
}
