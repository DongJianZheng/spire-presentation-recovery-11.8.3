package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.cert.X509Certificate;
import javax.security.auth.x500.X500Principal;

public class sprmqd extends sprsrd {
   public sprmqd(X509Certificate x509certificate) {
      super(
         spr_u215C__u201C_/* $VF was: spr⅜“ */(x509certificate.getIssuerX500Principal()),
         x509certificate.getSerialNumber(),
         sprwrd.spr_u2530__u21A1_/* $VF was: spr┰↡ */(x509certificate)
      );
   }

   public sprmqd(X500Principal x500principal, BigInteger biginteger) {
      super(spr_u215C__u201C_/* $VF was: spr⅜“ */(x500principal), biginteger);
   }

   public sprmqd(X500Principal x500principal, BigInteger biginteger, byte[] abyte) {
      super(spr_u215C__u201C_/* $VF was: spr⅜“ */(x500principal), biginteger, abyte);
   }

   private static spruhe spr_u215C__u201C_(X500Principal arg0) {
      return arg0 == null ? null : spruhe.spr_u2531__u201C_(arg0.getEncoded());
   }
}
