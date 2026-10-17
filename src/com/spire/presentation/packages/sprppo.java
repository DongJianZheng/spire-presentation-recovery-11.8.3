package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprppo implements sprjt {
   private sprtvp spr_u201D_;
   private sprvrx<spreap> spr_u2031_;

   @sprtea
   public sprtvp spr_u258F__u2516_/* $VF was: spr▏┖ */() {
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = new sprtvp();
      }

      return this.spr_u201D_;
   }

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      Iterator iterator;
      for (Iterator iterator1 = iterator = this.spr_u21A1__u224B_/* $VF was: spr↡≋ */().iterator(); iterator1.hasNext(); iterator1 = iterator) {
         ((spreap)iterator.next()).spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      }

      if (this.spr_u2031_ != null) {
         this.spr_u2031_.clear();
         this.spr_u2031_ = null;
      }

      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u222D_/* $VF was: spr∭ */();
         this.spr_u201D_ = null;
      }
   }

   @sprtea
   public spreap spr_u251C__u2516_/* $VF was: spr├┖ */() {
      spreap spreap = new spreap();
      this.spr_u21A1__u224B_/* $VF was: spr↡≋ */().add(spreap);
      return spreap;
   }

   @sprtea
   public void spr_u2531__u2516_/* $VF was: spr┱┖ */(sprtvp sprtvp) {
      this.spr_u201D_ = sprtvp;
   }

   @sprtea
   public void spr_u2541__u2516_/* $VF was: spr╁┖ */(sprvrx<spreap> sprvrx) {
      this.spr_u2031_ = sprvrx;
   }

   @sprtea
   public sprvrx<spreap> spr_u21A1__u224B_/* $VF was: spr↡≋ */() {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = new sprvrx<>();
      }

      return this.spr_u2031_;
   }
}
