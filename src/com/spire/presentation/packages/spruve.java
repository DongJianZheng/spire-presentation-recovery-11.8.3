package com.spire.presentation.packages;

public class spruve extends sprkra implements sprkj {
   private spra spr_u2031_;

   public static spruve spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof spruve) {
         return (spruve)object;
      } else if (object instanceof sprvre) {
         return new spruve((sprvre)object);
      } else if (object instanceof sprrvca) {
         return new spruve((sprrvca)object);
      } else if (object instanceof sprvqe) {
         return new spruve((sprvqe)object);
      } else if (object instanceof spryte) {
         return new spruve((spryte)object);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0011\r.\u00024\n<C\u0017\u00111\u00041\r9\u00177\u0011\u0011\u0007=\r,\n>\n=\u0011\u0017\u0011\u0013\u0006!Yx"
                  )
               )
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public static spruve spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      if (!i) {
         throw new IllegalArgumentException(
            sprsdn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "4N\u0019\b\u0003\u000f\u001eB\u0007C\u001eL\u001e[\u001bVW[\u0016HW`\u0005F\u0010F\u0019N\u0003@\u0005f\u0013J\u0019[\u001eI\u001eJ\u0005`\u0005d\u0012V"
            )
         );
      } else {
         return spr_u2531__u201C_/* $VF was: spr┱“ */(spryte.spr_u2514__u2022_/* $VF was: spr└• */());
      }
   }

   public spruve(sprrvca sprrvca) {
      this.spr_u2031_ = new sprhse(false, 0, sprrvca);
   }

   public spruve(sprvre sprvre) {
      this.spr_u2031_ = sprvre;
   }

   /** @deprecated */
   public spruve(sprvva sprvva) {
      this.spr_u2031_ = sprvva;
   }

   public sprrvca spr_u2509__u21A0_/* $VF was: spr┉↠ */() {
      return this.spr_u2031_ instanceof spryte && ((spryte)this.spr_u2031_).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 0
         ? sprrvca.spr_u2516__u201C_/* $VF was: spr┖“ */((spryte)this.spr_u2031_, false)
         : null;
   }

   public spruve(sprvqe sprvqe) {
      this.spr_u2031_ = new sprhse(false, 1, sprvqe);
   }

   /** @deprecated */
   public spruve(sprxue sprxue) {
      this(new sprrvca(sprxue.spr_u222D__u21C6_/* $VF was: spr∭⇆ */()));
   }

   public sprvre spr_u2020__u21C6_/* $VF was: spr†⇆ */() {
      return this.spr_u2031_ instanceof sprvre ? (sprvre)this.spr_u2031_ : null;
   }

   public sprvqe spr_u3181__u222B_/* $VF was: sprㆁ∫ */() {
      return this.spr_u2031_ instanceof spryte && ((spryte)this.spr_u2031_).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 1
         ? sprvqe.spr_u2516__u201C_/* $VF was: spr┖“ */((spryte)this.spr_u2031_, false)
         : null;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_.spr_u201C_/* $VF was: spr“ */();
   }

   public spra spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return this.spr_u2031_;
   }
}
