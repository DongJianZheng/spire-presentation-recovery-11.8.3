package com.spire.presentation.packages;

import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;

public class sproyja<T> extends sprdxja<T> implements ListIterator<T> {
   public final com.spire.presentation.packages.sprvrx spr_u203C_;
   @Override
   public T next() { return (T)super.next(); }

   @Override
   public T previous() {
      int i;
      if ((i = this.spr_u201D_ - 1) < 0) {
         throw new NoSuchElementException();
      }

      Object[] aobject = sprvrx.spr_u2550__u2584_/* $VF was: spr═▄ */(this.spr_u203C_);
      if (i >= aobject.length) {
         throw new ConcurrentModificationException();
      }

      this.spr_u201D_ = i;
      return (T)aobject[this.spr_u2031_ = i];
   }

   @Override
   public boolean hasPrevious() {
      return this.spr_u201D_ != 0;
   }

   public sproyja(sprvrx sprvrx, int i) {
      super(sprvrx, null);
      this.spr_u203C_ = sprvrx;
      this.spr_u201D_ = i;
   }

   @Override
   public int nextIndex() {
      return this.spr_u201D_;
   }

   @Override
   public void set(Object object) {
      if (this.spr_u2031_ < 0) {
         throw new IllegalStateException();
      }

      try {
         this.spr_u203C_.set(this.spr_u2031_, object);
      } catch (IndexOutOfBoundsException indexoutofboundsexception) {
         throw new ConcurrentModificationException();
      }
   }

   @Override
   public void add(Object object) {
      try {
         int i = this.spr_u201D_;
         this.spr_u203C_.add(i, object);
         this.spr_u201D_ = i + 1;
         this.spr_u2031_ = -1;
      } catch (IndexOutOfBoundsException indexoutofboundsexception) {
         throw new ConcurrentModificationException();
      }
   }

   @Override
   public int previousIndex() {
      return this.spr_u201D_ - 1;
   }
}
