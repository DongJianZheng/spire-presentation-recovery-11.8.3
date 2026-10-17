package com.spire.presentation.packages;

public class sprzxga {
   private sprzxga spr_u2020_;
   private spralq spr_u2026_;
   private sprwvn spr_u203C_;
   private int spr_u201D_ = 0;
   private int spr_u2031_ = 0;

   public void spr_u2501__u21A0__uFEFF__u2014_/* $VF was: spr━↠﻿— */() {
      if (this.spr_u2020_ != null) {
         this.spr_u2020_.spr_u2031_ = Math.max(this.spr_u2516__u21A0__uFEFF__u2014_/* $VF was: spr┖↠﻿— */(), this.spr_u2020_.spr_u2516__u21A0__uFEFF__u2014_/* $VF was: spr┖↠﻿— */());
      }
   }

   public int spr_u2519__u21A0__uFEFF__u2014_/* $VF was: spr┙↠﻿— */(sprckga sprckga) {
      if (this.spr_u2026_ == null) {
         this.spr_u203C_ = new sprwvn();
         this.spr_u2026_ = new spralq();
      }

      this.spr_u2026_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(sprckga.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprckga);
      int i;
      if ((i = this.spr_u203C_.indexOf(sprckga.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) >= 0) {
         return i;
      }

      this.spr_u203C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprckga.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
      return this.spr_u201D_++;
   }

   public sprzxga spr_u222F__u2026_/* $VF was: spr∯… */() {
      return this.spr_u2020_;
   }

   public sprzxga(sprzxga sprzxga) {
      this.spr_u2020_ = sprzxga;
      if (sprzxga != null) {
         this.spr_u201D_ = sprzxga.spr_u201D_;
      }
   }

   public sprckga spr_u2505__u21A0__uFEFF__u2014_/* $VF was: spr┅↠﻿— */(sprdtga sprdtga) {
      sprzxga sprzxgax;
      sprzxga sprzxgax__local45_15 = sprzxgax = this;

      while (sprzxgax__local45_15 != null) {
         if (sprzxgax__local45_15.spr_u2026_ == null) {
            sprzxgax__local45_15 = sprzxgax__local45_15;
         } else {
            Object object;
            if ((object = sprzxgax__local45_15.spr_u2026_.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprdtga)) instanceof sprckga) {
               return (sprckga)object;
            }

            sprzxgax__local45_15 = sprzxgax__local45_15;
         }

         sprzxgax__local45_15 = sprzxgax__local45_15 = sprzxgax__local45_15.spr_u222F__u2026_/* $VF was: spr∯… */();
      }

      return null;
   }

   public int spr_u2516__u21A0__uFEFF__u2014_/* $VF was: spr┖↠﻿— */() {
      return Math.max(this.spr_u2031_, this.spr_u201D_);
   }

   public sprckga spr_u2109__u21A1__uFEFF__u2014_/* $VF was: spr℉↡﻿— */(sprhnga sprhnga, sprdtga sprdtga) {
      sprzxga sprzxgax;
      sprzxga sprzxgax__local71_15 = sprzxgax = this;

      while (sprzxgax__local71_15 != null) {
         if (sprzxgax__local71_15.spr_u2026_ == null) {
            sprzxgax__local71_15 = sprzxgax__local71_15;
         } else {
            Object object;
            sprckga sprckga = (object = sprzxgax__local71_15.spr_u2026_.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprdtga)) instanceof sprckga ? (sprckga)object : null;
            if (sprckga != null && sprckga.spr_u2544__u203C__uFEFF__u2014_/* $VF was: spr╄‼﻿— */(sprhnga)) {
               return sprckga;
            }

            sprzxgax__local71_15 = sprzxgax__local71_15;
         }

         sprzxgax__local71_15 = sprzxgax__local71_15 = sprzxgax__local71_15.spr_u222F__u2026_/* $VF was: spr∯… */();
      }

      return null;
   }
}
