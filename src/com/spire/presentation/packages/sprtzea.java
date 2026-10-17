package com.spire.presentation.packages;

public class sprtzea {
   private int spr_u201D_;
   private sprxpea spr_u2031_;

   public Object spr_u2540_/* $VF was: spr╀ */() {
      Object object = null;
      if (this.spr_u2510__u2026__uFEFF__u2014_/* $VF was: spr┐…﻿— */() != null) {
         object = this.spr_u2510__u2026__uFEFF__u2014_/* $VF was: spr┐…﻿— */().spr_u2540_/* $VF was: spr╀ */();
      }

      return object;
   }

   public static void spr_u233E__u2026__uFEFF__u2014_/* $VF was: spr⌾…﻿— */(sprtyo<Integer, sprtzea> sprtyo, sprxpea sprxpea, int i) {
      if (sprxpea == null) {
         throw new sprkyja("value");
      }

      int j = sprxpea.spr_u2539__u2018_/* $VF was: spr┹‘ */();
      if (i == -1) {
         if (sprtyo.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(j)) {
            i = ((sprtzea)sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */(j)).spr_u2527__u2026__uFEFF__u2014_/* $VF was: spr┧…﻿— */();
         } else if (sprwjfa.spr_u2031_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(j)) {
            i = sprwjfa.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(j);
         } else {
            i = 0;
         }
      }

      sprtzea sprtzea = new sprtzea();
      sprtzea.spr_u2122__u00B6__uFEFF__u2014_/* $VF was: spr™¶﻿— */(sprxpea);
      sprtzea.spr_u25D1__u2026__uFEFF__u2014_/* $VF was: spr◑…﻿— */(i);
      sprtyo.spr_u257A__u00AC_/* $VF was: spr╺¬ */(sprxpea.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprtzea);
   }

   public sprxpea spr_u2510__u2026__uFEFF__u2014_/* $VF was: spr┐…﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public String toString() {
      return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2540_/* $VF was: spr╀ */(), String.class);
   }

   public int spr_u2527__u2026__uFEFF__u2014_/* $VF was: spr┧…﻿— */() {
      return this.spr_u201D_;
   }
   private void spr_u2122__u00B6__uFEFF__u2014_(sprxpea value) {
      this.spr_u2031_ = value;
   }

   private void spr_u25D1__u2026__uFEFF__u2014_(int value) {
      this.spr_u201D_ = value;
   }

}
