package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CRL;
import java.security.cert.CRLSelector;
import java.security.cert.CertSelector;
import java.security.cert.CertStoreException;
import java.security.cert.CertStoreParameters;
import java.security.cert.CertStoreSpi;
import java.security.cert.Certificate;
import java.security.cert.CollectionCertStoreParameters;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class sprrfi extends CertStoreSpi {
   private CollectionCertStoreParameters spr_u2031_;

   @Override
   public Collection engineGetCRLs(CRLSelector crlselector) throws CertStoreException {
      ArrayList arraylist = new ArrayList();
      Iterator iterator = this.spr_u2031_.getCollection().iterator();
      if (crlselector == null) {
         while (iterator.hasNext()) {
            Object object1;
            if ((object1 = iterator.next()) instanceof CRL) {
               arraylist.add(object1);
            }
         }
      } else {
         while (iterator.hasNext()) {
            Object object;
            if ((object = iterator.next()) instanceof CRL && crlselector.match((CRL)object)) {
               arraylist.add(object);
            }
         }
      }

      return arraylist;
   }

   @Override
   public Collection engineGetCertificates(CertSelector certselector) throws CertStoreException {
      ArrayList arraylist = new ArrayList();
      Iterator iterator = this.spr_u2031_.getCollection().iterator();
      if (certselector == null) {
         while (iterator.hasNext()) {
            Object object1;
            if ((object1 = iterator.next()) instanceof Certificate) {
               arraylist.add(object1);
            }
         }
      } else {
         while (iterator.hasNext()) {
            Object object;
            if ((object = iterator.next()) instanceof Certificate && certselector.match((Certificate)object)) {
               arraylist.add(object);
            }
         }
      }

      return arraylist;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 2;
      int l1 = 2 << 3 ^ 4;
      int i2 = 2 << 3 ^ 5;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public sprrfi(CertStoreParameters certstoreparameters) throws InvalidAlgorithmParameterException {
      super(certstoreparameters);
      if (!(certstoreparameters instanceof CollectionCertStoreParameters)) {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder()
               .insert(
                  0,
                  sprzcf.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0002\\\f\u001d\u0012C\bA\u0004\u001d\u0011@\f\\\u0005V\r\u001d\u0012V\u0002F\u0013Z\u0015JOY\u0002VOC\u0013\\\u0017Z\u0005V\u0013\u001d\"V\u0013G2G\u000eA\u0004p\u000e_\rV\u0002G\b\\\u000f`\u0011Z[\u0013\u0011R\u0013R\fV\u0015V\u0013\u0013\fF\u0012GAQ\u0004\u0013\u0000\u0013\"\\\r_\u0004P\u0015Z\u000e]\"V\u0013G2G\u000eA\u0004c\u0000A\u0000^\u0004G\u0004A\u0012\u0013\u000eQ\u000bV\u0002Gk"
                  )
               )
               .append(certstoreparameters.toString())
               .toString()
         );
      }

      this.spr_u2031_ = (CollectionCertStoreParameters)certstoreparameters;
   }
}
