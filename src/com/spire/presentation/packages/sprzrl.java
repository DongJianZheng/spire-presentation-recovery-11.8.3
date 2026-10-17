package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprzrl implements sprtr {
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public sprzrl(int i) {
      this(i, false, false, false);
   }

   public sprzrl(int i, boolean j, boolean k, boolean l) {
      boolean flag;
      if (j) {
         flag = (boolean)k;
         this.spr_u201D_ = 0;
      } else {
         this.spr_u201D_ = i + 1;
         flag = (boolean)k;
      }

      if (flag) {
         flag = (boolean)l;
         this.spr_u203C_ = 0;
      } else {
         this.spr_u203C_ = i + 1;
         flag = (boolean)l;
      }

      if (flag) {
         this.spr_u2031_ = 0;
      } else {
         this.spr_u2031_ = i + 1;
      }
   }

   @Override
   public void spr_u2527__u2013_/* $VF was: spr┧– */(sprxwl sprxwl, sprtpl sprtpl) throws spreyl {
      sprxwl.spr_u21C6__u2500_/* $VF was: spr⇆─ */(sprrdm.spr_u2042_);
      sprxwl.spr_u21C6__u2500_/* $VF was: spr⇆─ */(sprrdm.spr_uFEFF__u2014_);
      if (!sprxwl.spr_u2102__u21A1_/* $VF was: sprℂ↡ */() && !sprnsl.spr_u2507__u2476_/* $VF was: spr┇⑶ */(sprtpl)) {
         this.spr_u201D_ = this.spr_u2545__u21A1_/* $VF was: spr╅↡ */(this.spr_u201D_);
         this.spr_u2031_ = this.spr_u2545__u21A1_/* $VF was: spr╅↡ */(this.spr_u2031_);
         this.spr_u203C_ = this.spr_u2545__u21A1_/* $VF was: spr╅↡ */(this.spr_u203C_);
         sprbhm sprbhm;
         if ((sprbhm = com.spire.presentation.packages.sprbhm.spr_u2122__u222C_/* $VF was: spr™∬ */(sprtpl.spr_u25A1__u201D_/* $VF was: spr□” */())) != null) {
            BigInteger biginteger;
            if ((biginteger = sprbhm.spr_u2592__u21AE_/* $VF was: spr▒↮ */()) != null && biginteger.intValue() < this.spr_u201D_) {
               this.spr_u201D_ = biginteger.intValue();
            }

            BigInteger biginteger1;
            if ((biginteger1 = sprbhm.spr_u2590__u21AE_/* $VF was: spr▐↮ */()) != null && biginteger1.intValue() < this.spr_u2031_) {
               this.spr_u2031_ = biginteger1.intValue();
            }
         }

         sprrdm sprrdm;
         int i;
         if ((sprrdm = sprtpl.spr_u2550__u222D_/* $VF was: spr═∭ */(com.spire.presentation.packages.sprrdm.spr_uFEFF__u2014_)) != null
            && (i = sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrdm.spr_u251E__u21AE_/* $VF was: spr┞↮ */()).spr_u2122__u232E_/* $VF was: spr™⌮ */()) < this.spr_u203C_) {
            this.spr_u203C_ = i;
         }
      }
   }

   @Override
   public void spr_u224C__u00AC_/* $VF was: spr≌¬ */(sprhx sprhx) {
      sprzrl sprzrl = (sprzrl)sprhx;
   }

   @Override
   public sprhx spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new sprzrl(0);
   }

   private int spr_u2545__u21A1_(int arg0) {
      return arg0 != 0 ? arg0 - 1 : 0;
   }
}
