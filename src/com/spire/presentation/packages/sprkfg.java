package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;

public class sprkfg extends sprulg {
   public sprkfg(X509Certificate x509certificate) throws IOException {
      super(spr_u2512__u203B_/* $VF was: spr┒※ */(x509certificate));
   }

   public sprkfg(PrivateKey privatekey, sprmh sprmh) {
      super(sprcom.spr_u2531__u201C_/* $VF was: spr┱“ */(privatekey.getEncoded()), sprmh);
   }

   public sprkfg(PrivateKey privatekey) {
      super(sprcom.spr_u2531__u201C_/* $VF was: spr┱“ */(privatekey.getEncoded()));
   }

   private static com.spire.presentation.packages.sprndm spr_u2512__u203B_(java.security.cert.X509Certificate arg0) throws java.io.IOException {
      try {
         byte[] recoveredValue0 = ((java.security.cert.X509Certificate)(arg0)).getEncoded();
         com.spire.presentation.packages.sprndm recoveredValue1 = com.spire.presentation.packages.sprndm.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
         return (com.spire.presentation.packages.sprndm)(recoveredValue1);
      } catch (java.security.cert.CertificateEncodingException recoveredValue2) {
         com.spire.presentation.packages.sprdkg recoveredValue12 = new com.spire.presentation.packages.sprdkg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sproyia.spr_u2156__u201C_((java.lang.String)(("gLjCkY$HjNkIa\rgHvYmKmNeYa\u0017$"))))))))).append((java.lang.String)((((java.security.cert.CertificateEncodingException)(recoveredValue2)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue2));
         throw recoveredValue12;
      }
   }
}
