package com.spire.presentation.packages;

import java.security.PublicKey;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.security.auth.x500.X500Principal;

public final class sprqmp implements sprgaa {
   private final Map<X500Principal, List<X509Certificate>> spr_u2031_ = new LinkedHashMap<>();

   public sprqmp(X509Certificate... ax509certificate) {
      X509Certificate[] ax509certificate1 = ax509certificate;
      int i = ax509certificate.length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         X509Certificate x509certificate;
         X500Principal x500principal = (x509certificate = ax509certificate1[j]).getSubjectX500Principal();
         List list;
         if ((list = this.spr_u2031_.get(x500principal)) == null) {
            list = new ArrayList(1);
            this.spr_u2031_.put(x500principal, list);
         }

         j++;
         list.add(x509certificate);
      }
   }

   @Override
   public X509Certificate spr_u25A5__u00AE_/* $VF was: spr▥® */(X509Certificate x509certificate) {
      X500Principal x500principal = x509certificate.getIssuerX500Principal();
      List list;
      if ((list = this.spr_u2031_.get(x500principal)) == null) {
         return null;
      }

      Iterator iterator;
      for (Iterator iterator1 = iterator = list.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         X509Certificate x509certificate1;
         PublicKey publickey = (x509certificate1 = (X509Certificate)iterator.next()).getPublicKey();

         try {
            x509certificate.verify(publickey);
            return x509certificate1;
         } catch (Exception exception) {
         }
      }

      return null;
   }
}
