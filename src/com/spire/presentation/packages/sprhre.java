package com.spire.presentation.packages;

public class sprhre extends sprkra implements sprkj {
   private sprvre spr_u201D_;
   private sprgne spr_u2031_;

   public sprgne spr_u2555__u21C6_/* $VF was: spr╕⇆ */() {
      return this.spr_u2031_;
   }

   public sprhre(sprgne sprgne) {
      this.spr_u201D_ = null;
      this.spr_u2031_ = sprgne;
   }

   public sprhre(sprvre sprvre) {
      this.spr_u201D_ = sprvre;
      this.spr_u2031_ = null;
   }

   public static sprhre spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprhre) {
         return (sprhre)object;
      } else if (object instanceof sprbne) {
         return new sprhre(sprvre.spr_u2531__u201C_/* $VF was: spr┱“ */(object));
      } else if (object instanceof spryte && ((spryte)object).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 0) {
         return new sprhre(sprgne.spr_u2516__u201C_/* $VF was: spr┖“ */((spryte)object, false));
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprcoca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "s\u001aL\u0015V\u001d^Tq\u0011C5]\u0006_\u0011h\u0011Y\u001dJ\u001d_\u001aN=^\u0011T\u0000S\u0012S\u0011HN\u001a"
                  )
               )
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public sprvre spr_u2020__u21C6_/* $VF was: spr†⇆ */() {
      return this.spr_u201D_;
   }

   public static sprhre spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u201D_ != null ? this.spr_u201D_.spr_u201C_/* $VF was: spr“ */() : new sprhse(false, 0, this.spr_u2031_);
   }
}
