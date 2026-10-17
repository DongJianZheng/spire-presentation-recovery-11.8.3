package com.spire.presentation.packages;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class sprofka implements Iterator {
   public int spr_u203C_;
   public int spr_u2031_;
   public final com.spire.presentation.packages.sprwvn spr_u201D_;

   public sprofka(sprwvn list, sprvdka marker) {
      this(list);
   }

   private sprofka(sprwvn list) {
      super();
      this.spr_u201D_ = list;
      this.spr_u203C_ = -1;
   }

   @Override
   public Object next() {
      int i;
      if ((i = this.spr_u2031_) >= this.spr_u201D_.size()) {
         throw new NoSuchElementException();
      }

      Object[] aobject = sprwvn.spr_u2156__u2510_/* $VF was: spr⅖┐ */(this.spr_u201D_);
      if (i >= aobject.length) {
         throw new ConcurrentModificationException();
      }

      this.spr_u2031_ = i + 1;
      return aobject[this.spr_u203C_ = i];
   }

   @Override
   public void remove() {
      if (this.spr_u203C_ < 0) {
         throw new IllegalStateException();
      }

      try {
         this.spr_u201D_.remove(this.spr_u203C_);
         this.spr_u2031_ = this.spr_u203C_;
         this.spr_u203C_ = -1;
      } catch (IndexOutOfBoundsException indexoutofboundsexception) {
         throw new ConcurrentModificationException();
      }
   }

   @Override
   public boolean hasNext() {
      return this.spr_u2031_ != this.spr_u201D_.size();
   }
}
