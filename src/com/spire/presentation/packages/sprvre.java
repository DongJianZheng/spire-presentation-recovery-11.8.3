package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprvre extends sprkra {
   private sprooe spr_u201D_;
   private spruhe spr_u2031_;

   /** @deprecated */
   public sprvre(spruib spruib, sprooe sprooe) {
      this.spr_u2031_ = spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(spruib);
      this.spr_u201D_ = sprooe;
   }

   public sprvre(sprcge sprcge) {
      this.spr_u2031_ = sprcge.spr_u2022_/* $VF was: spr• */();
      this.spr_u201D_ = sprcge.spr_u00AC_/* $VF was: spr¬ */();
   }

   public sprvre(spruhe spruhe, BigInteger biginteger) {
      this.spr_u2031_ = spruhe;
      this.spr_u201D_ = new sprooe(biginteger);
   }

   /** @deprecated */
   public sprvre(spruib spruib, BigInteger biginteger) {
      this.spr_u2031_ = spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(spruib);
      this.spr_u201D_ = new sprooe(biginteger);
   }

   public sprooe spr_u00AC_/* $VF was: spr¬ */() {
      return this.spr_u201D_;
   }

   /** @deprecated */
   public sprvre(sprbne sprbne) {
      this.spr_u2031_ = spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(0));
      this.spr_u201D_ = (sprooe)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(1);
   }

   public static sprvre spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprvre) {
         return (sprvre)object;
      } else {
         return object != null ? new sprvre(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      return new sprpse(sprlre);
   }

   /** @deprecated */
   public sprvre(sprdee sprdee) {
      this.spr_u2031_ = sprdee.spr_u2022_/* $VF was: spr• */();
      this.spr_u201D_ = sprdee.spr_u00AC_/* $VF was: spr¬ */();
   }

   public spruhe spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }
}
