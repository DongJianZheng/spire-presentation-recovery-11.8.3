package com.spire.presentation.packages;

public class sprcqe implements sprhd {
   private sprcse spr_u203C_;
   private sprhve spr_u201D_;
   private sprhve spr_u2031_;

   public void spr_u2556__u222C_/* $VF was: spr╖∬ */(sprhve sprhve) {
      this.spr_u201D_ = sprhve;
   }

   public sprhve spr_u215D__u201C_/* $VF was: spr⅝“ */() {
      return this.spr_u201D_;
   }

   public sprcse spr_u2527__u201C_/* $VF was: spr┧“ */() {
      return this.spr_u203C_;
   }

   @Override
   public Object clone() {
      sprcqe sprcqe;
      (sprcqe = new sprcqe()).spr_u203C_ = this.spr_u203C_;
      if (this.spr_u2031_ != null) {
         sprcqe.spr_u203C__u222C_/* $VF was: spr‼∬ */((sprhve)this.spr_u2031_.clone());
      }

      if (this.spr_u201D_ != null) {
         sprcqe.spr_u2556__u222C_/* $VF was: spr╖∬ */((sprhve)this.spr_u201D_.clone());
      }

      return sprcqe;
   }

   public void spr_u203C__u222C_/* $VF was: spr‼∬ */(sprhve sprhve) {
      this.spr_u2031_ = sprhve;
   }

   @Override
   public boolean spr_u2021_/* $VF was: spr‡ */(Object object) {
      try {
         if (!(object instanceof sprcse)) {
            return false;
         } else {
            sprcse sprcse = (sprcse)object;
            if (this.spr_u2031_ != null && !this.spr_u2031_.spr_u2021_/* $VF was: spr‡ */(sprcse.spr_u2594__u00A7_/* $VF was: spr▔§ */())) {
               return false;
            } else if (this.spr_u201D_ != null && !this.spr_u201D_.spr_u2021_/* $VF was: spr‡ */(sprcse.spr_u322C__u20DD__u2019_/* $VF was: spr㈬⃝’ */())) {
               return false;
            } else {
               return this.spr_u203C_ != null ? this.spr_u203C_.equals(object) : true;
            }
         }
      } catch (Exception exception) {
         return false;
      }
   }

   public void spr_u25D0__u222C_/* $VF was: spr◐∬ */(sprcse sprcse) {
      this.spr_u203C_ = sprcse;
   }

   public sprhve spr_uFEFF__u2014__u201D_/* $VF was: spr﻿—” */() {
      return this.spr_u2031_;
   }
}
