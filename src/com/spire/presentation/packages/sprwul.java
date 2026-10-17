package com.spire.presentation.packages;

import java.security.cert.CRLException;
import java.util.Collection;

public class sprwul extends sprtul {
   public sprwul(Collection collection) throws CRLException {
      super(spr_u232D__u21C7_/* $VF was: spr⌭⇇ */(collection));
   }

   private static java.util.Collection spr_u232D__u21C7_(java.util.Collection arg0) throws java.security.cert.CRLException {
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
            boolean recoveredValue10 = ((java.lang.Object)(recoveredValue8) instanceof java.security.cert.X509CRL);
            if ((recoveredValue10 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprpxl recoveredValue11 = (com.spire.presentation.packages.sprpxl)((java.lang.Object)(recoveredValue9));
               boolean recoveredValue12 = ((java.util.List)(recoveredValue3)).add((java.lang.Object)(recoveredValue11));
               continue looprecoveredValue6;
            } else {
               tryExitrecoveredValue13: {
         try {
                  com.spire.presentation.packages.sprpxl recoveredValue17 = new com.spire.presentation.packages.sprpxl((byte[])((((java.security.cert.X509CRL)(((java.security.cert.X509CRL)((java.lang.Object)(recoveredValue9))))).getEncoded())));
                  boolean recoveredValue18 = ((java.util.List)(recoveredValue3)).add((java.lang.Object)(recoveredValue17));
                  
                  break tryExitrecoveredValue13;
               } catch (java.io.IOException recoveredValue20) {
                  java.security.cert.CRLException recoveredValue30 = new java.security.cert.CRLException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprvaea.spr_u2156__u201C_((java.lang.String)(("6\u007f;p:jul0\u007f1>0p6q1w;yo>"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue20)).getMessage())))))).toString())));
                  throw recoveredValue30;
               }
               }
               continue looprecoveredValue6;
            }
         }
      }
   }
}
