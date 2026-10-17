package com.spire.presentation.packages;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map.Entry;

public class sprigq<K, V> extends AbstractSet<Entry<K, V>> {
   public final spracq spr_u2031_;

   @Override
   public boolean remove(Object object) {
      if (!(object instanceof Entry)) {
         return false;
      }

      sprpbq sprpbq;
      if ((sprpbq = this.spr_u2031_.spr_u3004__u2532_/* $VF was: spr〄┲ */((Entry<?, ?>)object)) == null) {
         return false;
      }

      this.spr_u2031_.spr_u06E9__u2531_/* $VF was: spr۩┱ */(sprpbq, true);
      return true;
   }

   @Override
   public boolean contains(Object object) {
      return object instanceof Entry && this.spr_u2031_.spr_u3004__u2532_/* $VF was: spr〄┲ */((Entry<?, ?>)object) != null;
   }

   @Override
   public void clear() {
      this.spr_u2031_.clear();
   }

   @Override
   public int size() {
      return this.spr_u2031_.spr_u2031_;
   }

   @Override
   public Iterator<Entry<K, V>> iterator() {
      return new spraeq(this);
   }

   public sprigq(spracq spracq) {
      this.spr_u2031_ = spracq;
   }
}
