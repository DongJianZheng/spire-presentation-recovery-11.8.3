package com.spire.presentation.packages;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

public abstract class sprtyp<T, K, V> implements Iterator<T> {
   public final sprxeq spr_u203C_;

   public int spr_u2026_;
   public sprkbq<K, V> spr_u201D_;
   public sprkbq<K, V> spr_u2031_;

   public sprtyp(sprxeq sprxeq) {
      this.spr_u203C_ = sprxeq;
      this.spr_u2031_ = this.spr_u203C_.spr_u2018_.spr_u201C_;
      this.spr_u201D_ = null;
      this.spr_u2026_ = this.spr_u203C_.spr_u2020_;
   }

   public final sprkbq<K, V> spr_u2153__u2532_/* $VF was: spr⅓┲ */() {
      sprkbq sprkbq = this.spr_u2031_;
      if (this.spr_u2031_ == this.spr_u203C_.spr_u2018_) {
         throw new NoSuchElementException();
      }

      if (this.spr_u203C_.spr_u2020_ != this.spr_u2026_) {
         throw new ConcurrentModificationException();
      }

      this.spr_u2031_ = sprkbq.spr_u201C_;
      return this.spr_u201D_ = sprkbq;
   }

   @Override
   public final void remove() {
      if (this.spr_u201D_ == null) {
         throw new IllegalStateException();
      }

      this.spr_u203C_.spr_u2030__u2531_/* $VF was: spr‰┱ */(this.spr_u201D_, true);
      this.spr_u201D_ = null;
      this.spr_u2026_ = this.spr_u203C_.spr_u2020_;
   }

   @Override
   public final boolean hasNext() {
      return this.spr_u2031_ != this.spr_u203C_.spr_u2018_;
   }
}
