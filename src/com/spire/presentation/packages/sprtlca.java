package com.spire.presentation.packages;

import java.util.ArrayList;

public class sprtlca implements sprtca {
   private int spr_u201D_ = -1;
   private ArrayList spr_u2031_;

   public Boolean spr_u258A__u00AC_/* $VF was: spr▊¬ */() {
      this.spr_u201D_++;
      return this.spr_u201D_ < this.spr_u2031_.size();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_ = 0;
   }

   public sprtlca(ArrayList arraylist) {
      this.spr_u2031_ = arraylist;
   }

   @Override
   public Object next() {
      return this.spr_u2031_.get(this.spr_u201D_++);
   }

   @Override
   public boolean hasNext() {
      return this.spr_u201D_ < this.spr_u2031_.size();
   }

   @Override
   public void remove() {
   }

   public Object spr_u2102__u2511_/* $VF was: sprℂ┑ */() {
      try {
         return this.spr_u2031_.get(this.spr_u201D_);
      } catch (sprdeja sprdeja) {
         throw new spreica();
      }
   }
}
