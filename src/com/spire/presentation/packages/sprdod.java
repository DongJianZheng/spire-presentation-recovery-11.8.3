package com.spire.presentation.packages;

import java.io.IOException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;

import java.security.cert.CertificateEncodingException;
import java.util.Collection;

public class sprdod extends sprltd {
   public sprdod(Collection collection) throws CertificateEncodingException {
      super(spr_u2540__u21AE_/* $VF was: spr╀↮ */(collection));
   }


    private static  Collection spr_u2540__u21AE_(Collection arg0) throws CertificateEncodingException {
        ArrayList<sprcyd> arrayList = new ArrayList<sprcyd>(arg0.size());
        Iterator iterator = arg0.iterator();
        while (iterator.hasNext()) {
            Object e = iterator.next();
            if (e instanceof X509Certificate) {
                X509Certificate x509Certificate = (X509Certificate)e;
                try {
                    arrayList.add(new sprcyd(x509Certificate.getEncoded()));
                }
                catch (IOException iOException) {
                    throw new CertificateEncodingException(new StringBuilder().insert(0, sprkgka.spr_u2156__u201C_("\u0000\u001c\u0014\u0010\u0019\u0017U\u0006\u001aR\u0007\u0017\u0014\u0016U\u0017\u001b\u0011\u001a\u0016\u001c\u001c\u0012HU")).append(iOException.getMessage()).toString());
                }
            }
            arrayList.add((sprcyd)e);
        }
        return arrayList;
    }
}
