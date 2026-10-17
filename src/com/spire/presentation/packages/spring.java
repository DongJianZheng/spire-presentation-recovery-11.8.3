package com.spire.presentation.packages;

public class spring {
   private final sprvhm spr_u2026_;
   private final sprhgm spr_u203C_;
   private final sprddm spr_u201D_;
   private final sprnbm spr_u2031_;

   public sprnbm spr_u2019__u203B_/* $VF was: spr’※ */() {
      return this.spr_u2031_;
   }

   public spring(sprurm sprurm) {
      sprszm sprszm = com.spire.presentation.packages.sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprurm.spr_u251B__u21C6_/* $VF was: spr┛⇆ */().spr_u2026__u222B_/* $VF was: spr…∫ */(0));
      int i = 0;
      spring spring;
      if (sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(0) instanceof sprnvm) {
         spring = this;
         sprnvm sprnvm = com.spire.presentation.packages.sprnvm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(0));
         i++;
         this.spr_u2031_ = sprnbm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, true);
      } else {
         spring = this;
         this.spr_u2031_ = null;
      }

      this.spr_u2026_ = sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(i++));
      sprhgm sprhgm = null;
      sprddm sprddm = null;
      if (i != sprszm.spr_u2339_/* $VF was: spr⌹ */()) {
         for (int j = i; j < sprszm.spr_u2339_/* $VF was: spr⌹ */(); j = ++i) {
            sprnvm sprnvmx;
            if ((sprnvmx = sprnvm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(i))).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 1) {
               sprhgm = sprhgm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvmx, false);
            } else {
               if (sprnvmx.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() != 2) {
                  throw new IllegalArgumentException(sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("T\u0001J\u0001N\u0018OOU\u000eF"));
               }

               sprddm = sprddm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvmx, false);
            }
         }
      }

      this.spr_u203C_ = sprhgm;
      this.spr_u201D_ = sprddm;
   }

   public sprvhm spr_u25A0__u2327_/* $VF was: spr■⌧ */() {
      return this.spr_u2026_;
   }

   public sprhgm spr_u25A1__u201D_/* $VF was: spr□” */() {
      return this.spr_u203C_;
   }

   public sprddm spr_u2518__u203B_/* $VF was: spr┘※ */() {
      return this.spr_u201D_;
   }
}
