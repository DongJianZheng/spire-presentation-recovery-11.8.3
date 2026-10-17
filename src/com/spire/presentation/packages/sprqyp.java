package com.spire.presentation.packages;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

public abstract class sprqyp<T, K, V> implements Iterator<T> {
   public final spracq spr_u201D_;

   public int spr_u2026_;
   public sprpbq<K, V> spr_u203C_;
   public sprpbq<K, V> spr_u2031_;

   @Override
   public final void remove() {
      if (this.spr_u203C_ == null) {
         throw new IllegalStateException();
      }

      this.spr_u201D_.spr_u06E9__u2531_/* $VF was: spr۩┱ */(this.spr_u203C_, true);
      this.spr_u203C_ = null;
      this.spr_u2026_ = this.spr_u201D_.spr_u2018_;
   }

   public sprqyp(spracq spracq) {
      this.spr_u201D_ = spracq;
      this.spr_u2031_ = this.spr_u201D_.spr_u00B6_.spr_u201D_;
      this.spr_u203C_ = null;
      this.spr_u2026_ = this.spr_u201D_.spr_u2018_;
   }

   @Override
   public final boolean hasNext() {
      return this.spr_u2031_ != this.spr_u201D_.spr_u00B6_;
   }

   public final sprpbq<K, V> spr_u2153__u2532_/* $VF was: spr⅓┲ */() {
      sprpbq sprpbq = this.spr_u2031_;
      if (this.spr_u2031_ == this.spr_u201D_.spr_u00B6_) {
         throw new NoSuchElementException();
      }

      if (this.spr_u201D_.spr_u2018_ != this.spr_u2026_) {
         throw new ConcurrentModificationException();
      }

      this.spr_u2031_ = sprpbq.spr_u201D_;
      return this.spr_u203C_ = sprpbq;
   }
}
