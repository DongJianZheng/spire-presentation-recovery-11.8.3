package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.cert.X509Certificate;
import javax.security.auth.x500.X500Principal;

public class sprubl extends sprdjl {
   public sprubl(X500Principal x500principal, BigInteger biginteger, byte[] abyte) {
      super(spr_u215C__u201C_/* $VF was: spr⅜“ */(x500principal), biginteger, abyte);
   }

   public sprubl(X500Principal x500principal, BigInteger biginteger) {
      super(spr_u215C__u201C_/* $VF was: spr⅜“ */(x500principal), biginteger);
   }

   public sprubl(X509Certificate x509certificate) {
      super(
         spr_u215C__u201C_/* $VF was: spr⅜“ */(x509certificate.getIssuerX500Principal()),
         x509certificate.getSerialNumber(),
         sproul.spr_u2530__u21A1_/* $VF was: spr┰↡ */(x509certificate)
      );
   }

   private static sprnbm spr_u215C__u201C_(X500Principal arg0) {
      return arg0 == null ? null : sprnbm.spr_u2531__u201C_(arg0.getEncoded());
   }
}
