package com.spire.presentation.packages;

public class sprzlea extends sprvkea {
   private sprckea spr_u201D_ = null;
   private float[] spr_u2031_;

   @Override
   public void spr_u2531__u00AE__uFEFF__u2014_/* $VF was: spr┱®﻿— */() {
      super.spr_u2531__u00AE__uFEFF__u2014_/* $VF was: spr┱®﻿— */();
      sprzlea sprzlea;
      if (this.spr_u253D__u2031_/* $VF was: spr┽‱ */()) {
         sprzlea = this;
         this.spr_u201D_ = this.spr_u2535__u00A9__uFEFF__u2014_/* $VF was: spr┵©﻿— */(1800688195);
      } else {
         sprzlea = this;
         this.spr_u201D_ = this.spr_u2545__u00A9__uFEFF__u2014_/* $VF was: spr╅©﻿— */(1800688195);
      }

      sprzlea.spr_u201D_.spr_u2531__u00AE__uFEFF__u2014_/* $VF was: spr┱®﻿— */();
      if (this.spr_u201D_.spr_u2555__u2527_/* $VF was: spr╕┧ */()) {
         this.spr_u201D_ = null;
      }

      sprapea.spr_u3004__u00A9__uFEFF__u2014_/* $VF was: spr〄©﻿— */(this.spr_u2031_);
      if (this.spr_u2542__u2512_/* $VF was: spr╂┒ */().spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u00A7_ == 1281450528) {
         sprapea.spr_u2535__u00AE__uFEFF__u2014_/* $VF was: spr┵®﻿— */(this.spr_u2031_, false);
      }
   }

   @Override
   public void spr_u25A9__u00AE__uFEFF__u2014_/* $VF was: spr▩®﻿— */(float[] afloat) {
      this.spr_u233A__u00AE__uFEFF__u2014_/* $VF was: spr⌺®﻿— */(afloat);
      sprzlea sprzlea;
      if (this.spr_u253D__u2031_/* $VF was: spr┽‱ */()) {
         float f = afloat[0];
         if (this.spr_u201D_ != null) {
            f = this.spr_u201D_.spr_u25D0__u00A9__uFEFF__u2014_/* $VF was: spr◐©﻿— */(f);
         }

         afloat[0] = f * this.spr_u2031_[0];
         afloat[1] = f * this.spr_u2031_[1];
         afloat[2] = f * this.spr_u2031_[2];
         sprzlea = this;
      } else {
         if (this.spr_u2542__u2512_/* $VF was: spr╂┒ */().spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u00A7_ == 1281450528) {
            sprzlea = this;
            afloat[0] /= this.spr_u2031_[0];
         } else {
            afloat[0] = afloat[1] / this.spr_u2031_[1];
            sprzlea = this;
         }

         if (sprzlea.spr_u201D_ != null) {
            afloat[0] = this.spr_u201D_.spr_u25D0__u00A9__uFEFF__u2014_/* $VF was: spr◐©﻿— */(afloat[0]);
         }

         sprzlea = this;
      }

      sprzlea.spr_u322E__u20DE__u00A9__uFEFF__u2014_/* $VF was: spr㈮⃞©﻿— */(afloat);
   }

   public sprzlea() {
      float[] afloat = new float[3];
      boolean flag = true;
      afloat[0] = 0.9642F;
      afloat[1] = 1.0F;
      afloat[2] = 0.8249F;
      this.spr_u2031_ = afloat;
   }
}
