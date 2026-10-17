package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.cert.X509Certificate;
import javax.security.auth.x500.X500Principal;

public class sprwsl extends sprcyl {
   public sprwsl(X509Certificate x509certificate) {
      super(spr_u215C__u201C_/* $VF was: spr⅜“ */(x509certificate.getIssuerX500Principal()), x509certificate.getSerialNumber(), spr_u2530__u21A1_/* $VF was: spr┰↡ */(x509certificate));
   }

   public sprwsl(X500Principal x500principal, BigInteger biginteger, byte[] abyte) {
      super(spr_u215C__u201C_/* $VF was: spr⅜“ */(x500principal), biginteger, abyte);
   }

   public sprwsl(X500Principal x500principal, BigInteger biginteger) {
      super(spr_u215C__u201C_/* $VF was: spr⅜“ */(x500principal), biginteger);
   }

   private static sprnbm spr_u215C__u201C_(X500Principal arg0) {
      return arg0 == null ? null : sprnbm.spr_u2531__u201C_(arg0.getEncoded());
   }

   private static byte[] spr_u2530__u21A1_(java.security.cert.X509Certificate arg0) {
      com.spire.presentation.packages.sprlem recoveredValue0 = com.spire.presentation.packages.sprrdm.spr_u2030_;
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprlem)(recoveredValue0)).spr_u2539__u2018_();
      byte[] recoveredValue2 = ((java.security.cert.X509Certificate)(arg0)).getExtensionValue((java.lang.String)(recoveredValue1));
      byte[] recoveredValue3 = recoveredValue2;
      if (recoveredValue2 == null) {
         return (byte[])(null);
      } else {
         com.spire.presentation.packages.sproug recoveredValue4 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
         byte[] recoveredValue5 = ((com.spire.presentation.packages.sproug)(recoveredValue4)).spr_u222D__u21C6_();
         com.spire.presentation.packages.sproug recoveredValue6 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         byte[] recoveredValue7 = ((com.spire.presentation.packages.sproug)(recoveredValue6)).spr_u222D__u21C6_();
         return (byte[])(recoveredValue7);
      }
   }
}
