package com.spire.presentation.packages;

import java.util.Enumeration;
import java.util.NoSuchElementException;

public class sprgan implements Enumeration {
   public final sprszm spr_u2031_;

   private int spr_u201D_;

   @Override
   public boolean hasMoreElements() {
      return this.spr_u201D_ < this.spr_u2031_.spr_u2031_.length;
   }

   public sprgan(sprszm sprszm) {
      this.spr_u2031_ = sprszm;
      this.spr_u201D_ = 0;
   }

   @Override
   public Object nextElement() {
      if (this.spr_u201D_ < this.spr_u2031_.spr_u2031_.length) {
         return this.spr_u2031_.spr_u2031_[this.spr_u201D_++];
      } else {
         throw new NoSuchElementException();
      }
   }
}
