package com.spire.presentation.packages;


import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprriia;
public class sprzxca {
   private String spr_u201D_;
   private String spr_u2031_;

   public sprzxca(String s, String s1) {
      this.spr_u201D_ = s;
      this.spr_u2031_ = s1;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   public String spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(object, sprzxca.class)) {
         return false;
      }

      sprzxca sprzxca = (sprzxca)object;
      return sprriia.spr_u2533__u2019_/* $VF was: spr┳’ */(this.spr_u201D_, sprzxca.spr_u201D_) && sprriia.spr_u2533__u2019_/* $VF was: spr┳’ */(this.spr_u2031_, sprzxca.spr_u2031_);
   }

   @Override
   public int hashCode() {
      return this.spr_u215E__u2521_/* $VF was: spr⅞┡ */(this.spr_u201D_) + 31 * this.spr_u215E__u2521_/* $VF was: spr⅞┡ */(this.spr_u2031_);
   }

   private /* synthetic */ int spr_u215E__u2521_(String arg0) {
        if (arg0 == null) {
            return 1;
        }
        return arg0.hashCode();
    }
}
