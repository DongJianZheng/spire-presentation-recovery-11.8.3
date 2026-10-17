package com.spire.presentation.packages;

public class spranm extends sprqqe implements sprlm {
   private sprcum spr_u201D_;
   private sprdsm spr_u2031_;

   public static spranm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_ != null ? this.spr_u2031_.spr_u201C_/* $VF was: spr“ */() : new sprycn(false, 0, this.spr_u201D_);
   }

   public spranm(sprcum sprcum) {
      this.spr_u2031_ = null;
      this.spr_u201D_ = sprcum;
   }

   public static spranm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof spranm) {
         return (spranm)object;
      } else if (object instanceof sprszm) {
         return new spranm(sprdsm.spr_u2531__u201C_/* $VF was: spr┱“ */(object));
      } else if (object instanceof sprnvm && ((sprnvm)object).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 0) {
         return new spranm(sprcum.spr_u250B__u222D_/* $VF was: spr┋∭ */((sprnvm)object, false));
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprfoo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "`\u001a_\u0015E\u001dMTb\u0011P5N\u0006L\u0011{\u0011J\u001dY\u001dL\u001a]=M\u0011G\u0000@\u0012@\u0011[N\t"
                  )
               )
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public sprdsm spr_u2020__u21C6_/* $VF was: spr†⇆ */() {
      return this.spr_u2031_;
   }

   public spranm(sprdsm sprdsm) {
      this.spr_u2031_ = sprdsm;
      this.spr_u201D_ = null;
   }

   public sprcum spr_u2555__u21C6_/* $VF was: spr╕⇆ */() {
      return this.spr_u201D_;
   }
}
