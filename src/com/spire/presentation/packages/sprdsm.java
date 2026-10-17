package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprdsm extends sprqqe {
   private sprktm spr_u201D_;
   private sprnbm spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      return new sprcen(sprrvm);
   }

   /** @deprecated */
   public sprdsm(sprjii sprjii, BigInteger biginteger) {
      this.spr_u2031_ = sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprjii);
      this.spr_u201D_ = new sprktm(biginteger);
   }

   /** @deprecated */
   public sprdsm(sprjii sprjii, sprktm sprktm) {
      this.spr_u2031_ = sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprjii);
      this.spr_u201D_ = sprktm;
   }

   /** @deprecated */
   public sprdsm(sprcbm sprcbm) {
      this.spr_u2031_ = sprcbm.spr_u2022_/* $VF was: spr• */();
      this.spr_u201D_ = sprcbm.spr_u00AC_/* $VF was: spr¬ */();
   }

   public static sprdsm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprdsm) {
         return (sprdsm)object;
      } else {
         return object != null ? new sprdsm(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   /** @deprecated */
   public sprdsm(sprszm sprszm) {
      this.spr_u2031_ = sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(0));
      this.spr_u201D_ = (sprktm)sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(1);
   }

   public sprdsm(sprnbm sprnbm, BigInteger biginteger) {
      this.spr_u2031_ = sprnbm;
      this.spr_u201D_ = new sprktm(biginteger);
   }

   public sprdsm(sprndm sprndm) {
      this.spr_u2031_ = sprndm.spr_u2022_/* $VF was: spr• */();
      this.spr_u201D_ = sprndm.spr_u00AC_/* $VF was: spr¬ */();
   }

   public sprktm spr_u00AC_/* $VF was: spr¬ */() {
      return this.spr_u201D_;
   }

   public sprnbm spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }
}
