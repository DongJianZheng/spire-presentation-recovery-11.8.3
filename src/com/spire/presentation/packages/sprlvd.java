package com.spire.presentation.packages;

import java.security.cert.X509Certificate;

public class sprlvd {
   public static spruhe spr_u232C__u21AE_/* $VF was: spr⌬↮ */(sprok sprok, X509Certificate x509certificate) {
      return spruhe.spr_u257E__u21C7_/* $VF was: spr╾⇇ */(sprok, x509certificate.getSubjectX500Principal().getEncoded());
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 1;
      int l1 = (2 ^ 5) << 4 ^ 1;
      int i2 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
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

   public static spruhe spr_u2030__u21C7_/* $VF was: spr‰⇇ */(X509Certificate x509certificate) {
      return spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(x509certificate.getIssuerX500Principal().getEncoded());
   }

   public static spruhe spr_u201D__u21AE_/* $VF was: spr”↮ */(sprok sprok, X509Certificate x509certificate) {
      return spruhe.spr_u257E__u21C7_/* $VF was: spr╾⇇ */(sprok, x509certificate.getIssuerX500Principal().getEncoded());
   }

   public static spruhe spr_u2516__u21AE_/* $VF was: spr┖↮ */(X509Certificate x509certificate) {
      return spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(x509certificate.getSubjectX500Principal().getEncoded());
   }
}
