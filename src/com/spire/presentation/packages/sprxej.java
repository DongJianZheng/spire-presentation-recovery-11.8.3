package com.spire.presentation.packages;

import java.util.Enumeration;
import java.util.Iterator;

public class sprxej implements Enumeration {
   public final java.util.Iterator spr_u201D_;
   public final sprcej spr_u2031_;

   public sprxej(sprcej sprcej, Iterator iterator) {
      this.spr_u2031_ = sprcej;
      this.spr_u201D_ = iterator;
   }

   @Override
   public boolean hasMoreElements() {
      return this.spr_u201D_.hasNext();
   }

   @Override
   public Object nextElement() {
      return this.spr_u201D_.next();
   }
}
