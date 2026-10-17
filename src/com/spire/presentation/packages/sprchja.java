package com.spire.presentation.packages;

import java.awt.BasicStroke;
import java.awt.Stroke;
import java.awt.geom.AffineTransform;

public final class sprchja implements sprdma {
   @Override
   public Stroke spr_u2581__u201C_/* $VF was: spr▁“ */(
      float f,
      int i,
      int j,
      int k,
      float f1,
      float[] afloat,
      float f2,
      int l,
      AffineTransform affinetransform,
      AffineTransform affinetransform1,
      int i1,
      sprfrja sprfrja
   ) {
      return new BasicStroke(f, sprxtja.spr_u2019__u233B__uFEFF__u2014_/* $VF was: spr’⌻﻿— */(j), sprptja.spr_u2019__u233B__uFEFF__u2014_/* $VF was: spr’⌻﻿— */(k), f1, afloat, f2);
   }

   @Override
   public Stroke spr_u2157__u201C_/* $VF was: spr⅗“ */(
      float f, int i, int j, int k, float f1, float[] afloat, float f2, AffineTransform affinetransform, AffineTransform affinetransform1, int l
   ) {
      return this.spr_u2581__u201C_/* $VF was: spr▁“ */(f, i, j, k, f1, afloat, f2, 0, affinetransform, affinetransform1, l, null);
   }
}
