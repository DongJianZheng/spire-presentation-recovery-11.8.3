package com.spire.presentation.packages;

import java.security.cert.CertificateEncodingException;
import java.util.Collection;

public class sprtol extends sprtul {
   public sprtol(Collection collection) throws CertificateEncodingException {
      super(spr_u2540__u21AE_/* $VF was: spr╀↮ */(collection));
   }

   private static java.util.Collection spr_u2540__u21AE_(java.util.Collection arg0) throws java.security.cert.CertificateEncodingException {
      java.util.ArrayList recoveredValue2 = new java.util.ArrayList((int)((((java.util.Collection)(arg0)).size())));
      java.util.ArrayList recoveredValue3 = recoveredValue2;
      java.util.Iterator recoveredValue4 = ((java.util.Collection)(arg0)).iterator();
      java.util.Iterator recoveredValue5 = recoveredValue4;
      looprecoveredValue6: while (true) {
         boolean recoveredValue7 = ((java.util.Iterator)(recoveredValue5)).hasNext();
         if ((recoveredValue7 ? 1 : 0) == 0) {
            return (java.util.Collection)(recoveredValue3);
         } else {
            java.lang.Object recoveredValue8 = ((java.util.Iterator)(recoveredValue5)).next();
            java.lang.Object recoveredValue9 = recoveredValue8;
            boolean recoveredValue10 = ((java.lang.Object)(recoveredValue8) instanceof java.security.cert.X509Certificate);
            if ((recoveredValue10 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprtpl recoveredValue11 = (com.spire.presentation.packages.sprtpl)((java.lang.Object)(recoveredValue9));
               boolean recoveredValue12 = ((java.util.List)(recoveredValue3)).add((java.lang.Object)(recoveredValue11));
               continue looprecoveredValue6;
            } else {
               java.security.cert.X509Certificate recoveredValue13 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue9));
               java.security.cert.X509Certificate recoveredValue14 = recoveredValue13;
               tryExitrecoveredValue15: {
         try {
                  com.spire.presentation.packages.sprtpl recoveredValue18 = new com.spire.presentation.packages.sprtpl((byte[])((((java.security.cert.X509Certificate)(recoveredValue14)).getEncoded())));
                  boolean recoveredValue19 = ((java.util.List)(recoveredValue3)).add((java.lang.Object)(recoveredValue18));
                  
                  break tryExitrecoveredValue15;
               } catch (java.io.IOException recoveredValue21) {
                  java.security.cert.CertificateEncodingException recoveredValue31 = new java.security.cert.CertificateEncodingException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprfyha.spr_u2156__u201C_((java.lang.String)(("}\u0005i\td\u000e(\u001fgKz\u000ei\u000f(\u000ef\bg\u000fa\u0005oQ("))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue21)).getMessage())))))).toString())));
                  throw recoveredValue31;
               }
               }
               continue looprecoveredValue6;
            }
         }
      }
   }
}
