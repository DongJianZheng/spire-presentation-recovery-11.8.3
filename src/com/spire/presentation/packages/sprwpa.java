package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Collection;

public class sprwpa implements sprw {
   private Collection spr_u2031_;

   public Collection spr_u2102__u2019_/* $VF was: sprℂ’ */() {
      return new ArrayList(this.spr_u2031_);
   }

   public sprwpa(Collection collection) {
      if (collection == null) {
         throw new NullPointerException(sprgur.spr_u2156__u201C_/* $VF was: spr⅖“ */("yBvA\u007fNnDuC:N{CtBn\rxH:CoAv"));
      }

      this.spr_u2031_ = collection;
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer;
      (stringbuffer = new StringBuffer()).append(sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u0002*\u000eYXv[\u007fTn^uYICuE\u007fg{E{Z\u007fC\u007fEi\r:l\u0010"));
      stringbuffer.append(sprgur.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r:NuAvHyYsBt\u0017:") + this.spr_u2031_ + "\n");
      stringbuffer.append("]");
      return stringbuffer.toString();
   }

   @Override
   public Object clone() {
      return new sprwpa(this.spr_u2031_);
   }
}
