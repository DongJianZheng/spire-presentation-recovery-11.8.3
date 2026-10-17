package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CRLSelector;
import java.security.cert.CertSelector;
import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.security.cert.CertStoreParameters;
import java.security.cert.CertStoreSpi;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class sprywh extends CertStoreSpi {
   private sprzii spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 << 3 ^ 2;
      int l1 = 4 << 4 ^ 2 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      byte b0 = 3;
      int j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   @Override
   public Collection engineGetCRLs(CRLSelector crlselector) throws CertStoreException {
      boolean flag = this.spr_u2031_.spr_u2591__u2022_/* $VF was: spr░• */();
      Iterator iterator = this.spr_u2031_.spr_u2592__u2022_/* $VF was: spr▒• */().iterator();
      List list = flag ? new ArrayList() : Collections.EMPTY_LIST;

      while (iterator.hasNext()) {
         Collection collection = ((CertStore)iterator.next()).getCRLs(crlselector);
         if (flag) {
            list.addAll(collection);
         } else if (!collection.isEmpty()) {
            return collection;
         }
      }

      return list;
   }

   @Override
   public Collection engineGetCertificates(CertSelector certselector) throws CertStoreException {
      boolean flag = this.spr_u2031_.spr_u2591__u2022_/* $VF was: spr░• */();
      Iterator iterator = this.spr_u2031_.spr_u2592__u2022_/* $VF was: spr▒• */().iterator();
      List list = flag ? new ArrayList() : Collections.EMPTY_LIST;

      while (iterator.hasNext()) {
         Collection collection = ((CertStore)iterator.next()).getCertificates(certselector);
         if (flag) {
            list.addAll(collection);
         } else if (!collection.isEmpty()) {
            return collection;
         }
      }

      return list;
   }

   public sprywh(CertStoreParameters certstoreparameters) throws InvalidAlgorithmParameterException {
      super(certstoreparameters);
      if (!(certstoreparameters instanceof sprzii)) {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder()
               .insert(
                  0,
                  sprkcp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0004\u0005\nD\u0014\u001a\u000e\u0018\u0002D\u0017\u0019\n\u0005\u0003\u000f\u000bD\u0014\u000f\u0004\u001f\u0015\u0003\u0013\u0013I\u0000\u0004\u000fI\u001a\u0015\u0005\u0011\u0003\u0003\u000f\u0015D*\u001f\u000b\u001e\u000e)\u0002\u0018\u00139\u0013\u0005\u0015\u000f4\u001a\u000ePG\u001a\u0006\u0018\u0006\u0007\u0002\u001e\u0002\u0018G\u0007\u0012\u0019\u0013J\u0005\u000fG\u000bG'\u0012\u0006\u0013\u0003$\u000f\u0015\u001e4\u001e\b\u0018\u0002:\u0006\u0018\u0006\u0007\u0002\u001e\u0002\u0018\u0014J\b\b\r\u000f\u0004\u001em"
                  )
               )
               .append(certstoreparameters.toString())
               .toString()
         );
      }

      this.spr_u2031_ = (sprzii)certstoreparameters;
   }
}
