package com.spire.presentation.packages;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class sprdxja<T> implements Iterator<T> {
   public int spr_u201D_;
   public int spr_u2031_;
   public final com.spire.presentation.packages.sprvrx spr_u203C_;

   public sprdxja(sprvrx owner, sprjfka marker) {
      this(owner);
   }

   private sprdxja(sprvrx owner) {
      super();
      this.spr_u203C_ = owner;
      this.spr_u2031_ = -1;
   }

   @Override
   public void remove() {
      if (this.spr_u2031_ < 0) {
         throw new IllegalStateException();
      }

      try {
         this.spr_u203C_.remove(this.spr_u2031_);
         this.spr_u201D_ = this.spr_u2031_;
         this.spr_u2031_ = -1;
      } catch (IndexOutOfBoundsException indexoutofboundsexception) {
         throw new ConcurrentModificationException();
      }
   }

   @Override
   public T next() {
      int i;
      if ((i = this.spr_u201D_) >= sprvrx.spr_u2512__u2584_/* $VF was: spr┒▄ */(this.spr_u203C_)) {
         throw new NoSuchElementException();
      }

      Object[] aobject = sprvrx.spr_u2550__u2584_/* $VF was: spr═▄ */(this.spr_u203C_);
      if (i >= aobject.length) {
         throw new ConcurrentModificationException();
      }

      this.spr_u201D_ = i + 1;
      return (T)aobject[this.spr_u2031_ = i];
   }

   @Override
   public boolean hasNext() {
      return this.spr_u201D_ != sprvrx.spr_u2512__u2584_/* $VF was: spr┒▄ */(this.spr_u203C_);
   }
}
