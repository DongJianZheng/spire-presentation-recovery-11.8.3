package com.spire.presentation.packages;

@sprtea
public class sprjgp {
   private int spr_u2018_;
   private int spr_u2020_;
   private sprshp spr_u2026_;
   private sprbro spr_u203C_;
   private int spr_u201D_;
   private sprqro spr_u2031_;

   public sprshp spr_u252C__u2524_/* $VF was: spr┬┤ */() {
      return this.spr_u2026_;
   }

   public int spr_u2515__u2519_/* $VF was: spr┕┙ */() {
      return this.spr_u2020_;
   }

   public sprbro spr_u2538__u251C_/* $VF was: spr┸├ */() {
      return this.spr_u203C_;
   }

   public int spr_u00A9__u251F_/* $VF was: spr©┟ */() {
      return this.spr_u201D_;
   }

   public boolean spr_u3028__u251F_/* $VF was: spr〨┟ */(sprjgp sprjgp) {
      return this.spr_u2026_.spr_u2501__u251F_/* $VF was: spr━┟ */(sprjgp.spr_u2026_)
         && this.spr_u203C_.equals(sprjgp.spr_u203C_)
         && this.spr_u2031_.equals(sprjgp.spr_u2031_)
         && this.spr_u2020_ == sprjgp.spr_u2020_
         && this.spr_u201D_ == sprjgp.spr_u201D_
         && this.spr_u2018_ == sprjgp.spr_u2018_;
   }

   public sprqro spr_u251C__u251D_/* $VF was: spr├┝ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(null, object)) {
         return false;
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(this, object)) {
         return true;
      } else {
         return object.getClass() != this.getClass() ? false : this.spr_u3028__u251F_/* $VF was: spr〨┟ */((sprjgp)object);
      }
   }

   public sprjgp(sprshp sprshp, sprbro sprbro, sprqro sprqro, int i, int j, int k) {
      this.spr_u2026_ = sprshp;
      this.spr_u203C_ = sprbro;
      this.spr_u2031_ = sprqro;
      this.spr_u2020_ = i;
      this.spr_u201D_ = j;
      this.spr_u2018_ = k;
   }

   public int spr_u2517__u250E_/* $VF was: spr┗┎ */() {
      return this.spr_u2018_;
   }

   @Override
   public int hashCode() {
      return ((((this.spr_u2026_.hashCode() * 397 ^ this.spr_u203C_.hashCode()) * 397 ^ this.spr_u2031_.hashCode()) * 397 ^ this.spr_u2020_) * 397 ^ this.spr_u201D_) * 397 ^ this.spr_u2018_;
   }
}
