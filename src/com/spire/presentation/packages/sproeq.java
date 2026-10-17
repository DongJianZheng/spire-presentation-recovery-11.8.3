package com.spire.presentation.packages;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map.Entry;

public final class sproeq<K, V> extends AbstractSet<Entry<K, V>> {
   public final sprxeq spr_u2031_;

   @Override
   public Iterator<Entry<K, V>> iterator() {
      return new sprueq(this);
   }

   @Override
   public void clear() {
      this.spr_u2031_.clear();
   }

   @Override
   public boolean contains(Object object) {
      return object instanceof Entry && this.spr_u2031_.spr_u3004__u2532_/* $VF was: spr〄┲ */((Entry<?, ?>)object) != null;
   }

   @Override
   public int size() {
      return this.spr_u2031_.spr_u2026_;
   }

   @Override
   public boolean remove(Object object) {
      if (!(object instanceof Entry)) {
         return false;
      }

      sprkbq sprkbq;
      if ((sprkbq = this.spr_u2031_.spr_u3004__u2532_/* $VF was: spr〄┲ */((Entry<?, ?>)object)) == null) {
         return false;
      }

      this.spr_u2031_.spr_u2030__u2531_/* $VF was: spr‰┱ */(sprkbq, true);
      return true;
   }

   public sproeq(sprxeq sprxeq) {
      this.spr_u2031_ = sprxeq;
   }
}
