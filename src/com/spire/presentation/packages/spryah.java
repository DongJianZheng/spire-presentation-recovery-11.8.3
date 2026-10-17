package com.spire.presentation.packages;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class spryah<T> implements Iterator<T> {
   private final Iterator<Long> spr_u201D_;
   private final Map<Long, T> spr_u2031_;

   public spryah(List<Long> list, Map<Long, T> map) {
      this.spr_u201D_ = list.iterator();
      this.spr_u2031_ = map;
   }

   @Override
   public T next() {
      return this.spr_u2031_.get(this.spr_u201D_.next());
   }

   @Override
   public boolean hasNext() {
      return this.spr_u201D_.hasNext();
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException(spravo.spr_u2156__u201C_/* $VF was: spr⅖“ */(";$$.?$i/&5i ?  -(#%$"));
   }
}
