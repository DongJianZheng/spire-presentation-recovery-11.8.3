package com.spire.presentation.packages;

import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;

public class sprdsl extends sprrwl {
   public sprdsl(X509Certificate... ax509certificate) throws CertificateEncodingException {
      super(spr_u203C__u2500_/* $VF was: spr‼─ */(ax509certificate));
   }


    private static  sprtpl[] spr_u203C__u2500_(X509Certificate ... arg0) throws CertificateEncodingException {
        int n;
        sprtpl[] sprtplArray = new sprtpl[arg0.length];
        int n2 = n = 0;
        while (n2 != sprtplArray.length) {
            int n3 = n;
            sprowl sprowl2 = new sprowl(arg0[n]);
            sprtplArray[n3] = sprowl2;
            n2 = ++n;
        }
        return sprtplArray;
    }
}
