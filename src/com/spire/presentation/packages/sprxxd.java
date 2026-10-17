package com.spire.presentation.packages;

import java.io.IOException;
import java.security.cert.X509CertSelector;

public class sprxxd {
   public sprzud spr_u251A__u21A0_/* $VF was: spr┚↠ */(X509CertSelector x509certselector) {
      try {
         return x509certselector.getSubjectKeyIdentifier() != null
            ? new sprzud(
               spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(x509certselector.getIssuerAsBytes()),
               x509certselector.getSerialNumber(),
               sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(x509certselector.getSubjectKeyIdentifier()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()
            )
            : new sprzud(spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(x509certselector.getIssuerAsBytes()), x509certselector.getSerialNumber());
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprboy.spr_u2156__u201C_/* $VF was: spr⅖“ */("$ 0,=+q:>n2!?84<%n8=\";4<kn")).append(ioexception.getMessage()).toString()
         );
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 5 << 1;
      int l1 = 3 << 3 ^ 5;
      int i2 = (3 ^ 5) << 4 ^ 2 ^ 5;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public sprsrd spr_u215B__u21A1_/* $VF was: spr⅛↡ */(X509CertSelector x509certselector) {
      try {
         return x509certselector.getSubjectKeyIdentifier() != null
            ? new sprsrd(
               spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(x509certselector.getIssuerAsBytes()),
               x509certselector.getSerialNumber(),
               sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(x509certselector.getSubjectKeyIdentifier()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()
            )
            : new sprsrd(spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(x509certselector.getIssuerAsBytes()), x509certselector.getSerialNumber());
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprcjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017M\u0003A\u000eFBW\r\u0003\u0001L\fU\u0007Q\u0016\u0003\u000bP\u0011V\u0007QX\u0003"))
               .append(ioexception.getMessage())
               .toString()
         );
      }
   }
}
