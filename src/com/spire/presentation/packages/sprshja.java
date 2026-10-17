package com.spire.presentation.packages;

import java.awt.BasicStroke;
import java.awt.Stroke;
import java.awt.geom.AffineTransform;

public final class sprshja implements sprdma {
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
      if (l == 0
         && (afloat == null || afloat.length < 2)
         && i1 == 0
         && (affinetransform1 == null || affinetransform1.isIdentity())
         && (affinetransform == null || affinetransform.isIdentity())
         && !sprljja.spr_u201C__u322E__u20DE_/* $VF was: spr“㈮⃞ */(i)
         && !sprljja.spr_u201C__u322E__u20DE_/* $VF was: spr“㈮⃞ */(j)) {
         return new BasicStroke(f, sprxtja.spr_u2019__u233B__uFEFF__u2014_/* $VF was: spr’⌻﻿— */(j), sprptja.spr_u2019__u233B__uFEFF__u2014_/* $VF was: spr’⌻﻿— */(k), f1 * 1.8F - 0.799F, afloat, f2);
      }

      try {
         return new sprxaea(f, i, j, sprptja.spr_u2019__u233B__uFEFF__u2014_/* $VF was: spr’⌻﻿— */(k), f1, afloat, f2, l, affinetransform, affinetransform1, i1, sprfrja);
      } catch (Exception exception) {
         spramja.spr_u2522__u2440__uFEFF__u2014_/* $VF was: spr┢⑀﻿— */(exception);
         return new BasicStroke(f, sprxtja.spr_u2019__u233B__uFEFF__u2014_/* $VF was: spr’⌻﻿— */(j), sprptja.spr_u2019__u233B__uFEFF__u2014_/* $VF was: spr’⌻﻿— */(k), f1, afloat, f2);
      }
   }

   @Override
   public Stroke spr_u2157__u201C_/* $VF was: spr⅗“ */(
      float f, int i, int j, int k, float f1, float[] afloat, float f2, AffineTransform affinetransform, AffineTransform affinetransform1, int l
   ) {
      try {
         return new sprxaea(f, i, j, sprptja.spr_u2019__u233B__uFEFF__u2014_/* $VF was: spr’⌻﻿— */(k), f1, afloat, f2, affinetransform, affinetransform1, l);
      } catch (Exception exception) {
         spramja.spr_u2522__u2440__uFEFF__u2014_/* $VF was: spr┢⑀﻿— */(exception);
         return new BasicStroke(f, sprxtja.spr_u2019__u233B__uFEFF__u2014_/* $VF was: spr’⌻﻿— */(j), sprptja.spr_u2019__u233B__uFEFF__u2014_/* $VF was: spr’⌻﻿— */(k), f1, afloat, f2);
      }
   }
}
