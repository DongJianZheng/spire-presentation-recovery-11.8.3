package com.spire.presentation.packages;

public class spryaq implements spreka {
   private double spr_u2020_;
   private double spr_u2026_;
   private double spr_u203C_;
   private double spr_u201D_;
   private double spr_u2031_;

   @Override
   public double spr_u25A1__u00AE_/* $VF was: spr□® */(double d0) {
      double d1 = d0 + this.spr_u201D_;
      if (this.spr_u2020_ > 0.0) {
         if (d1 > this.spr_u203C_ + this.spr_u2020_) {
            return this.spr_u203C_ + this.spr_u2020_ - sprwrq.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u3028__u252D_/* $VF was: spr〨┭ */();
         }

         if (d1 < this.spr_u203C_) {
            return this.spr_u203C_ + sprwrq.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u3028__u252D_/* $VF was: spr〨┭ */();
         }
      } else {
         if (d1 < this.spr_u203C_ + this.spr_u2020_) {
            d1 = this.spr_u203C_ + this.spr_u2020_ + sprwrq.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u3028__u252D_/* $VF was: spr〨┭ */();
         }

         if (d1 > this.spr_u203C_) {
            d1 = this.spr_u203C_ - sprwrq.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u3028__u252D_/* $VF was: spr〨┭ */();
         }
      }

      return d1;
   }

   public double spr_u257A__u252F_/* $VF was: spr╺┯ */() {
      return this.spr_u2026_;
   }

   public double spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return this.spr_u2031_;
   }

   public double spr_u2543__u252F_/* $VF was: spr╃┯ */() {
      return this.spr_u201D_;
   }

   public double spr_u00AE__u252E_/* $VF was: spr®┮ */() {
      return this.spr_u203C_;
   }

   @Override
   public boolean spr_u2517__u00AE_/* $VF was: spr┗® */(double d0) {
      return d0 >= this.spr_u2031_ - sprwrq.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u25A4__u252D_/* $VF was: spr▤┭ */()
            && d0 <= this.spr_u2031_ + this.spr_u2026_ + sprwrq.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u25A4__u252D_/* $VF was: spr▤┭ */()
         || d0 <= this.spr_u2031_ + sprwrq.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u25A4__u252D_/* $VF was: spr▤┭ */()
            && d0 >= this.spr_u2031_ + this.spr_u2026_ - sprwrq.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u25A4__u252D_/* $VF was: spr▤┭ */();
   }

   public void spr_u00A7__u252F_/* $VF was: spr§┯ */(double d0) {
      this.spr_u2020_ = d0;
   }

   public void spr_u2242__u252F_/* $VF was: spr≂┯ */(double d0) {
      this.spr_u203C_ = d0;
   }

   public spryaq(double d0, double d1) {
      this.spr_u2031_ = d0;
      this.spr_u2026_ = d1;
      this.spr_u203C_ = d0;
      this.spr_u2020_ = d1;
   }

   public double spr_u322E__u20DE__u2530_/* $VF was: spr㈮⃞┰ */() {
      return this.spr_u2020_;
   }

   public void spr_u252C__u252F_/* $VF was: spr┬┯ */(double d0) {
      this.spr_u201D_ = d0;
   }
}
