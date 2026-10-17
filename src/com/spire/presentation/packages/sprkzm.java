package com.spire.presentation.packages;

import java.util.Enumeration;
import java.util.NoSuchElementException;

public class sprkzm implements Enumeration {
   public final spridn spr_u201D_;

   private int spr_u2031_;

   @Override
   public boolean hasMoreElements() {
      return this.spr_u2031_ < this.spr_u201D_.spr_u203C_.length;
   }

   public sprkzm(spridn spridn) {
      this.spr_u201D_ = spridn;
      this.spr_u2031_ = 0;
   }

   @Override
   public Object nextElement() {
      if (this.spr_u2031_ < this.spr_u201D_.spr_u203C_.length) {
         return this.spr_u201D_.spr_u203C_[this.spr_u2031_++];
      } else {
         throw new NoSuchElementException();
      }
   }
}
