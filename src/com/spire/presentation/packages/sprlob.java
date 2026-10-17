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

public class sprlob extends CertStoreSpi {
   private sprpjb spr_u2031_;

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

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 3;
      int l1 = 5 << 4 ^ 3 << 2 ^ 3;
      int i2 = (2 ^ 5) << 3 ^ 2 ^ 5;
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

   public sprlob(CertStoreParameters certstoreparameters) throws InvalidAlgorithmParameterException {
      super(certstoreparameters);
      if (!(certstoreparameters instanceof sprpjb)) {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder()
               .insert(
                  0,
                  sprjdz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "wl\u007f0zqmp{g{\u007fkjt{6t{{6njqnw|{j0Uktjq]}llMlqj{Knq$8nylys}j}l8smml>z{8\u007f8Smrlw[{jjKjwl}Nylys}j}lk>w|r{{j\u0012"
                  )
               )
               .append(certstoreparameters.toString())
               .toString()
         );
      }

      this.spr_u2031_ = (sprpjb)certstoreparameters;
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
}
