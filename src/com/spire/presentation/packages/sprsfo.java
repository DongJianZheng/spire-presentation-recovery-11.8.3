package com.spire.presentation.packages;

@sprtea
public class sprsfo extends sprmgo {
   private Double spr_u201D_;
   private Double spr_u2031_ = 0.0;

   @sprtea
   public sprsfo(double d0, double d1) {
      this.spr_u201D_ = 0.0;
      this.spr_u2031_ = d0;
      this.spr_u201D_ = d1;
   }

   @Override
   public String toString() {
      return new StringBuilder().insert(0, spr_u222D__u250F_/* $VF was: spr∭┏ */(this.spr_u2031_)).append(" ").append(spr_u222D__u250F_/* $VF was: spr∭┏ */(this.spr_u201D_)).toString();
   }

   @sprtea
   public static sprsfo spr_u2544__u201C_/* $VF was: spr╄“ */(String s) {
      if (!sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null) && sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() != 0) {
         String[] astring;
         return (astring = sprqio.spr_u2512__u2513_/* $VF was: spr┒┓ */(s, " ", true)).length != 2
            ? null
            : new sprsfo(
               sprssja.spr_u258C__u215A_/* $VF was: spr▌⅚ */(astring[0], sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()),
               sprssja.spr_u258C__u215A_/* $VF was: spr▌⅚ */(astring[1], sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */())
            );
      } else {
         return null;
      }
   }

   @sprtea
   public sprsfo spr_u25A5__u250E_/* $VF was: spr▥┎ */(Double d0) {
      this.spr_u2031_ = d0;
      return this;
   }

   @sprtea
   public Double spr_u3181_() {
      return this.spr_u201D_;
   }

   @sprtea
   public static sprsfo spr_u233C__u250F_/* $VF was: spr⌼┏ */(double d0, double d1) {
      return new sprsfo(d0, d1);
   }

   @sprtea
   public sprsfo spr_u2157__u2511_/* $VF was: spr⅗┑ */(Double d0) {
      this.spr_u201D_ = d0;
      return this;
   }

   @sprtea
   public Double spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return this.spr_u2031_;
   }
}
