package com.spire.presentation.packages;

import java.util.ArrayList;
import java.io.IOException;
import java.util.Iterator;
import java.security.cert.X509CRL;

import java.security.cert.CRLException;
import java.util.Collection;

public class sprfod extends sprltd {
   public sprfod(Collection collection) throws CRLException {
      super(spr_u232D__u21C7_/* $VF was: spr⌭⇇ */(collection));
   }


    private static  Collection spr_u232D__u21C7_(Collection arg0) throws CRLException {
        ArrayList<spreud> arrayList = new ArrayList<spreud>(arg0.size());
        Iterator iterator = arg0.iterator();
        while (iterator.hasNext()) {
            Object e = iterator.next();
            if (e instanceof X509CRL) {
                try {
                    arrayList.add(new spreud(((X509CRL)e).getEncoded()));
                }
                catch (IOException iOException) {
                    throw new CRLException(new StringBuilder().insert(0, sprvub.spr_u2156__u201C_("\b0\u0005?\u0004%K#\u000e0\u000fq\u000e?\b>\u000f8\u00056Qq")).append(iOException.getMessage()).toString());
                }
            }
            arrayList.add((spreud)e);
        }
        return arrayList;
    }
}
