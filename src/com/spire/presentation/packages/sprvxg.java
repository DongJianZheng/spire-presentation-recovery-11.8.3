package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class sprvxg {
   public ArrayList<Object> spr_u2031_ = new ArrayList<>();

   public sprhbh spr_u2535__u2013_/* $VF was: spr┵– */() {
      return new sprhbh(Collections.unmodifiableList(this.spr_u2031_), null);
   }

   public sprvxg spr_u2586__u232C_/* $VF was: spr▆⌬ */(Object object) {
      if (object instanceof String || object instanceof sprtok) {
         this.spr_u2031_.add(object.toString());
         return this;
      }

      if (object instanceof byte[]) {
         this.spr_u2031_.add(object);
         return this;
      }

      if (!(object instanceof spronk)) {
         throw new IllegalArgumentException(sprbxp.spr_u2156__u201C_/* $VF was: spr⅖“ */("Jf_{LjJz\u000f{FjG{]>\\j]wAy\u000fq]>|[Wn]{\\mFqA>@|E{Lj\u0001"));
      }

      sprvxg sprvxg = new sprvxg();
      Iterator iterator;
      Iterator iterator1 = iterator = ((spronk)object).spr_u2551__u00AC_/* $VF was: spr║¬ */().iterator();

      while (iterator1.hasNext()) {
         iterator1 = iterator;
         sprvxg.spr_u2586__u232C_/* $VF was: spr▆⌬ */(iterator.next());
      }

      this.spr_u2031_.add(sprvxg.spr_u2535__u2013_/* $VF was: spr┵– */());
      return this;
   }
}
