package com.spire.presentation.packages;

public class sprpwga implements sprtca {
   private sprxba spr_u203C_;
   private sprlvq spr_u201D_ = null;
   private boolean spr_u2031_;

   @Override
   public void remove() {
      throw new sprmmia();
   }

   public sprpwga(sprxba sprxba) {
      this.spr_u203C_ = sprxba;
      this.spr_u2031_ = false;
   }

   @Override
   public boolean hasNext() {
      boolean flag = true;
      if (this.spr_u203C_.spr_u2550__u00AE_/* $VF was: spr═® */() == null) {
         flag = false;
         return false;
      } else if (this.spr_u201D_ == null) {
         this.spr_u201D_ = this.spr_u203C_.spr_u2550__u00AE_/* $VF was: spr═® */().spr_u224C__u253B_/* $VF was: spr≌┻ */();
         return flag;
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(this.spr_u201D_, this.spr_u203C_.spr_u2550__u00AE_/* $VF was: spr═® */())) {
         flag = false;
         this.spr_u2031_ = true;
         return false;
      } else {
         this.spr_u201D_ = this.spr_u201D_.spr_u224C__u253B_/* $VF was: spr≌┻ */();
         return flag;
      }
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_ = null;
   }

   @Override
   public Object next() {
      if (this.spr_u201D_ != null && this.spr_u203C_.spr_u2550__u00AE_/* $VF was: spr═® */() != null && !this.spr_u2031_) {
         return this.spr_u201D_;
      } else {
         throw new spreica();
      }
   }
}
