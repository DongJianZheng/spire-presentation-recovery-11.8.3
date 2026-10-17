package com.spire.presentation.packages;

import java.security.cert.CRL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class sprcng<T extends CRL> implements sprkl, sprse<CRL> {
   private Collection<CRL> spr_u2031_;

   public sprcng(sprug<CRL> sprug) {
      this.spr_u2031_ = new ArrayList<>(sprug.spr_u2159_/* $VF was: spr⅙ */(null));
   }

   @Override
   public Collection spr_u2159_/* $VF was: spr⅙ */(sprhd sprhd) {
      if (sprhd == null) {
         return new ArrayList<>(this.spr_u2031_);
      }

      ArrayList arraylist = new ArrayList();

      for (CRL crl : this.spr_u2031_) {
         if (sprhd.spr_u2021_/* $VF was: spr‡ */(crl)) {
            arraylist.add(crl);
         }
      }

      return arraylist;
   }

   @Override
   public Iterator<CRL> iterator() {
      return this.spr_u2159_/* $VF was: spr⅙ */(null).iterator();
   }
}
