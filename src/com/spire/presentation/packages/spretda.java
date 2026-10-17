package com.spire.presentation.packages;

import java.awt.geom.GeneralPath;

public class spretda implements sprjea {
   public final java.awt.geom.GeneralPath spr_u201D_;
   public final sprcaea spr_u2031_;

   @Override
   public void spr_u2243__u00A9_/* $VF was: spr≃© */(float f, float f1) {
      this.spr_u201D_.lineTo(f, f1);
   }

   @Override
   public void spr_u250F__u2013_/* $VF was: spr┏– */(float f, float f1) {
      this.spr_u201D_.moveTo(f, f1);
   }

   @Override
   public void spr_u2509__u2018_/* $VF was: spr┉‘ */() {
   }

   public spretda(sprcaea sprcaea, GeneralPath generalpath) {
      this.spr_u2031_ = sprcaea;
      this.spr_u201D_ = generalpath;
   }

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      this.spr_u201D_.closePath();
   }

   @Override
   public void spr_u21C6__u2019_/* $VF was: spr⇆’ */(float f, float f1, float f2, float f3, float f4, float f5) {
      this.spr_u201D_.curveTo(f, f1, f2, f3, f4, f5);
   }

   @Override
   public void spr_u257D__u2018_/* $VF was: spr╽‘ */(float f, float f1, float f2, float f3) {
      this.spr_u201D_.quadTo(f, f1, f2, f3);
   }
}
