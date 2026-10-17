package com.spire.presentation.packages;

import java.util.AbstractSet;
import java.util.Iterator;

public final class sprzgq<K> extends AbstractSet<K> {
   public final sprxeq spr_u2031_;

   @Override
   public boolean contains(Object object) {
      return this.spr_u2031_.containsKey(object);
   }

   @Override
   public boolean remove(Object object) {
      return this.spr_u2031_.spr_u2583__u2532_/* $VF was: spr▃┲ */(object) != null;
   }

   public sprzgq(sprxeq sprxeq) {
      this.spr_u2031_ = sprxeq;
   }

   @Override
   public void clear() {
      this.spr_u2031_.clear();
   }

   @Override
   public Iterator<K> iterator() {
      return new sprhhq(this);
   }

   @Override
   public int size() {
      return this.spr_u2031_.spr_u2026_;
   }
}
