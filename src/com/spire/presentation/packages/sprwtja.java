package com.spire.presentation.packages;

import java.awt.Color;
import java.awt.Paint;
import java.awt.RadialGradientPaint;
import java.awt.MultipleGradientPaint.CycleMethod;
import java.awt.geom.Point2D;

public final class sprwtja extends spricja {
   private RadialGradientPaint spr_u201D_;
   public boolean spr_u2031_ = true;

   public sprwtja(Point2D point2d, float f, Point2D point2d1, float[] afloat, Color[] acolor, CycleMethod cyclemethod) {
      this.spr_u201D_ = null;
      this.spr_u201D_ = new RadialGradientPaint(point2d, f, point2d1, afloat, acolor, cyclemethod);
   }

   @Override
   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      if (!this.spr_u2031_ && i) {
         throw new sprquha(sprdpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("INtU=urJtB_ThUu\u0006rDwC~R=E|H:R=Dx\u0006pIyO{OxB3"));
      }

      this.spr_u322C__u20DD__u232D__uFEFF__u2014_/* $VF was: spr㈬⃝⌭﻿— */();
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return this;
   }

   @Override
   public Paint spr_u21A0__u00AC_/* $VF was: spr↠¬ */() {
      return this.spr_u201D_;
   }
}
