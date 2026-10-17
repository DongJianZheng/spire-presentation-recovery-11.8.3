package com.spire.presentation.packages;

@sprtea
public class sprkjo extends sprmgo {
   private Long spr_u2031_ = 0L;

   @sprtea
   public sprkjo(long i) {
      if (i <= 0L) {
         throw new NumberFormatException(sprjdda.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y70徶顫奔亞S "));
      }

      this.spr_u2031_ = i;
   }

   @sprtea
   public sprkjo spr_u2516__u250F_/* $VF was: spr┖┏ */(Long olong) {
      this.spr_u2031_ = olong;
      return this;
   }

   @sprtea
   public Long spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return this.spr_u2031_;
   }

   @sprtea
   public static sprkjo spr_u2544__u201C_/* $VF was: spr╄“ */(String s) {
      return !sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null) && sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() != 0
         ? new sprkjo(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s))
         : null;
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (!(object instanceof sprkjo)) {
         return false;
      }

      sprkjo sprkjo = (sprkjo)object;
      return sprriia.spr_u2533__u2019_/* $VF was: spr┳’ */(this.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprkjo.spr_u2539__u2018_/* $VF was: spr┹‘ */());
   }

   @Override
   public int hashCode() {
      return this.hashCode();
   }

   @sprtea
   public sprkjo(String s) {
      this.spr_u2031_ = Long.parseLong(s);
   }

   @sprtea
   public sprzjo spr_u2121__u2512_/* $VF was: spr℡┒ */() {
      return new sprzjo(this);
   }

   @Override
   public String toString() {
      return this.spr_u2031_.toString();
   }
}
