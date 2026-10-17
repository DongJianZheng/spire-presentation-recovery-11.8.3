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

public class sprvtb extends CertStoreSpi {
   private CollectionCertStoreParameters spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 2 << 2 ^ 1;
      int l1 = 3 << 3 ^ 3;
      int i2 = (2 ^ 5) << 3 ^ 2;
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

   public sprvtb(CertStoreParameters certstoreparameters) throws InvalidAlgorithmParameterException {
      super(certstoreparameters);
      if (!(certstoreparameters instanceof CollectionCertStoreParameters)) {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder()
               .insert(
                  0,
                  sprtno.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "}8udp%g$q3q+a>~/< q/<:`%d#v/`dQ/`>A>}8w\t}&~/q>{%|\u0019b#(jb+`+\u007f/f/`j\u007f?a>2(wjsjQ%~&w)f#}$Q/`>A>}8w\u001as8s'w>w8aj}(x/q>\u0018"
                  )
               )
               .append(certstoreparameters.toString())
               .toString()
         );
      }

      this.spr_u2031_ = (CollectionCertStoreParameters)certstoreparameters;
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
}
