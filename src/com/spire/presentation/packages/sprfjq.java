package com.spire.presentation.packages;

import java.util.AbstractSet;
import java.util.Iterator;

public final class sprfjq<K> extends AbstractSet<K> {
   public final spracq spr_u2031_;

   public sprfjq(spracq spracq) {
      this.spr_u2031_ = spracq;
   }

   @Override
   public int size() {
      return this.spr_u2031_.spr_u2031_;
   }

   @Override
   public Iterator<K> iterator() {
      return new sprreq(this);
   }

   @Override
   public boolean remove(Object object) {
      return this.spr_u2031_.spr_u2583__u2532_/* $VF was: spr▃┲ */(object) != null;
   }

   @Override
   public void clear() {
      this.spr_u2031_.clear();
   }

   @Override
   public boolean contains(Object object) {
      return this.spr_u2031_.containsKey(object);
   }
}
