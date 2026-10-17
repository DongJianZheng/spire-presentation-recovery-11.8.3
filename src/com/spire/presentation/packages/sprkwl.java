package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.security.cert.X509CertSelector;

public class sprkwl {
   public sprcyl spr_u233E__u21A0_/* $VF was: spr⌾↠ */(X509CertSelector x509certselector) {
      try {
         sprnbm sprnbm = com.spire.presentation.packages.sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(x509certselector.getIssuerAsBytes());
         BigInteger biginteger = x509certselector.getSerialNumber();
         byte[] abyte = null;
         byte[] abyte1;
         if ((abyte1 = x509certselector.getSubjectKeyIdentifier()) != null) {
            abyte = sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte1).spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
         }

         return new sprcyl(sprnbm, biginteger, abyte);
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprvof.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004h\u0010d\u001dcQr\u001e&\u0012i\u001fp\u0014t\u0005&\u0018u\u0002s\u0014tK&"))
               .append(ioexception.getMessage())
               .toString()
         );
      }
   }
}
