package com.spire.presentation.packages;

import java.io.IOException;
import java.security.cert.X509CertSelector;

public class sprmwd {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l = (3 ^ 5) << 4 ^ 1;
      int i1 = 5 << 4 ^ 3 << 2 ^ 1;
      int k1 = s.length();
      char[] achar1 = new char[k1];
      boolean flag = true;
      int j;
      int j1 = j = k1 - 1;
      char[] achar = achar1;
      byte b0 = 3;
      l = j1;
      int i = i1;

      while (l >= 0) {
         i1 = j;
         int k = s.charAt(j);
         j--;
         achar[i1] = (char)(k ^ i);
         if (j < 0) {
            break;
         }

         k = j--;
         achar[k] = (char)(s.charAt(k) ^ b0);
         l = j;
      }

      return new String(achar);
   }

   public sprntd spr_u233E__u21A0_/* $VF was: spr⌾↠ */(X509CertSelector x509certselector) {
      try {
         return x509certselector.getSubjectKeyIdentifier() != null
            ? new sprntd(
               spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(x509certselector.getIssuerAsBytes()),
               x509certselector.getSerialNumber(),
               sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(x509certselector.getSubjectKeyIdentifier()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()
            )
            : new sprntd(spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(x509certselector.getIssuerAsBytes()), x509certselector.getSerialNumber());
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\u0015/\u0019\"\u001en\u000f![-\u0014 \r+\t:['\b=\u000e+\tt["))
               .append(ioexception.getMessage())
               .toString()
         );
      }
   }
}
