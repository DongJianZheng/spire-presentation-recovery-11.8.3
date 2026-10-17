package com.spire.presentation.packages;

import java.security.PrivateKey;
import java.security.cert.X509Certificate;

public class sprfgg extends sprdlg {
   private final PrivateKey spr_u201D_;
   private final X509Certificate[] spr_u2031_;

   public X509Certificate[] spr_u2102__u2328_/* $VF was: sprℂ⌨ */() {
      X509Certificate[] ax509certificate1 = new X509Certificate[this.spr_u2031_.length];
      boolean flag = true;
      X509Certificate[] ax509certificate = ax509certificate1;
      System.arraycopy(this.spr_u2031_, 0, ax509certificate, 0, ax509certificate.length);
      return ax509certificate;
   }

   public sprfgg(PrivateKey privatekey, X509Certificate[] ax509certificate) {
      super(spr_u322F__u20E0__u2328_/* $VF was: spr㈯⃠⌨ */(privatekey), spr_u2503__u2327_/* $VF was: spr┃⌧ */(ax509certificate));
      this.spr_u201D_ = privatekey;
      X509Certificate[] ax509certificate1 = new X509Certificate[ax509certificate.length];
      boolean flag = true;
      this.spr_u2031_ = ax509certificate1;
      System.arraycopy(ax509certificate, 0, this.spr_u2031_, 0, ax509certificate.length);
   }

   public X509Certificate spr_u2532__u2327_/* $VF was: spr┲⌧ */() {
      return this.spr_u2031_[0];
   }

   public sprfgg(PrivateKey privatekey, X509Certificate x509certificate) {
this(privatekey, new X509Certificate[]{x509certificate});
   }

   public PrivateKey spr_u25D1__u2042_/* $VF was: spr◑⁂ */() {
      return this.spr_u201D_;
   }

   private static com.spire.presentation.packages.sprtpl[] spr_u2503__u2327_(java.security.cert.X509Certificate[] arg0) {
      int recoveredValue0 = arg0.length;
      com.spire.presentation.packages.sprtpl[] recoveredValue1 = new com.spire.presentation.packages.sprtpl[recoveredValue0];
      com.spire.presentation.packages.sprtpl[] recoveredValue2 = recoveredValue1;
      try {
         int recoveredValue3 = 0;
         int recoveredValue4 = (int)(recoveredValue3);
         int recoveredValue5 = (int)(0);
         looprecoveredValue6: while (true) {
            int recoveredValue7 = recoveredValue2.length;
            if (recoveredValue5 == recoveredValue7) {
               return (com.spire.presentation.packages.sprtpl[])(recoveredValue2);
            } else {
               com.spire.presentation.packages.sprowl recoveredValue10 = new com.spire.presentation.packages.sprowl((java.security.cert.X509Certificate)((arg0[recoveredValue4])));
               int recoveredValue11 = recoveredValue4 + (1);
               ((java.lang.Object[])(recoveredValue2))[recoveredValue4] = recoveredValue10;
               int recoveredValue12 = (int)(recoveredValue11);
               int recoveredValue13 = (int)(recoveredValue11);
               recoveredValue4 = recoveredValue12;
               recoveredValue5 = recoveredValue13;
               continue looprecoveredValue6;
            }
         }
      } catch (java.security.cert.CertificateEncodingException recoveredValue14) {
         java.lang.IllegalArgumentException recoveredValue24 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhrc.spr_u2156__u201C_((java.lang.String)(("Y;m7`0,!cu|'c6i&\u007fuo0~!e3e6m!i&6u"))))))))).append((java.lang.String)((((java.security.cert.CertificateEncodingException)(recoveredValue14)).getMessage())))))).toString())));
         throw recoveredValue24;
      }
   }

   private static com.spire.presentation.packages.sprcom spr_u322F__u20E0__u2328_(java.security.PrivateKey arg0) {
      try {
         byte[] recoveredValue0 = ((java.security.PrivateKey)(arg0)).getEncoded();
         com.spire.presentation.packages.sprcom recoveredValue1 = com.spire.presentation.packages.sprcom.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
         return (com.spire.presentation.packages.sprcom)(recoveredValue1);
      } catch (java.lang.Exception recoveredValue2) {
         return (com.spire.presentation.packages.sprcom)(null);
      }
   }
}
