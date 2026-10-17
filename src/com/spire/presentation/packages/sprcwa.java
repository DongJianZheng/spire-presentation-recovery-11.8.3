package com.spire.presentation.packages;

public class sprcwa implements sprb {
   private sprgma spr_u203C_;
   private sprava spr_u201D_;
   private sprgma spr_u2031_;

   public void spr_u2504__u201C_/* $VF was: spr┄“ */(sprava sprava) {
      this.spr_u201D_ = sprava;
   }

   @Override
   public Object clone() {
      sprcwa sprcwa;
      (sprcwa = new sprcwa()).spr_u201D_ = this.spr_u201D_;
      if (this.spr_u203C_ != null) {
         sprcwa.spr_u251D__u201C_/* $VF was: spr┝“ */((sprgma)this.spr_u203C_.clone());
      }

      if (this.spr_u2031_ != null) {
         sprcwa.spr_u2122__u201C_/* $VF was: spr™“ */((sprgma)this.spr_u2031_.clone());
      }

      return sprcwa;
   }

   public void spr_u251D__u201C_/* $VF was: spr┝“ */(sprgma sprgma) {
      this.spr_u203C_ = sprgma;
   }

   @Override
   public boolean spr_u2021_/* $VF was: spr‡ */(Object object) {
      try {
         if (!(object instanceof sprava)) {
            return false;
         } else {
            sprava sprava = (sprava)object;
            if (this.spr_u203C_ != null && !this.spr_u203C_.spr_u2021_/* $VF was: spr‡ */(sprava.spr_u2594__u00A7_/* $VF was: spr▔§ */())) {
               return false;
            } else if (this.spr_u2031_ != null && !this.spr_u2031_.spr_u2021_/* $VF was: spr‡ */(sprava.spr_u322C__u20DD__u2019_/* $VF was: spr㈬⃝’ */())) {
               return false;
            } else {
               return this.spr_u201D_ != null ? this.spr_u201D_.equals(object) : true;
            }
         }
      } catch (Exception exception) {
         return false;
      }
   }

   public sprgma spr_uFEFF__u2014__u201D_/* $VF was: spr﻿—” */() {
      return this.spr_u203C_;
   }

   public sprgma spr_u215D__u201C_/* $VF was: spr⅝“ */() {
      return this.spr_u2031_;
   }

   public sprava spr_u2527__u201C_/* $VF was: spr┧“ */() {
      return this.spr_u201D_;
   }

   public void spr_u2122__u201C_/* $VF was: spr™“ */(sprgma sprgma) {
      this.spr_u2031_ = sprgma;
   }
}
