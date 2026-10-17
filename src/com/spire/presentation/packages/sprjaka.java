package com.spire.presentation.packages;

import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;

public class sprjaka extends sprofka implements ListIterator {
   public final com.spire.presentation.packages.sprwvn spr_u201D_;
   @Override
   public void add(Object object) {
      try {
         int i = this.spr_u2031_;
         this.spr_u201D_.add(i, object);
         this.spr_u2031_ = i + 1;
         this.spr_u203C_ = -1;
      } catch (IndexOutOfBoundsException indexoutofboundsexception) {
         throw new ConcurrentModificationException();
      }
   }

   @Override
   public boolean hasPrevious() {
      return this.spr_u2031_ != 0;
   }

   @Override
   public void set(Object object) {
      if (this.spr_u203C_ < 0) {
         throw new IllegalStateException();
      }

      try {
         sprwvn.spr_u2156__u2510_/* $VF was: spr⅖┐ */(this.spr_u201D_)[this.spr_u203C_] = object;
      } catch (IndexOutOfBoundsException indexoutofboundsexception) {
         throw new ConcurrentModificationException();
      }
   }

   @Override
   public Object previous() {
      int i;
      if ((i = this.spr_u2031_ - 1) < 0) {
         throw new NoSuchElementException();
      }

      Object[] aobject = sprwvn.spr_u2156__u2510_/* $VF was: spr⅖┐ */(this.spr_u201D_);
      if (i >= aobject.length) {
         throw new ConcurrentModificationException();
      }

      this.spr_u2031_ = i;
      return aobject[this.spr_u203C_ = i];
   }

   @Override
   public int previousIndex() {
      return this.spr_u2031_ - 1;
   }

   @Override
   public int nextIndex() {
      return this.spr_u2031_;
   }

   public sprjaka(sprwvn sprwvn, int i) {
      super(sprwvn, null);
      this.spr_u201D_ = sprwvn;
      this.spr_u2031_ = i;
   }
}
