package com.spire.presentation.packages;

import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Composite;
import java.awt.GradientPaint;
import java.awt.Paint;
import java.awt.Stroke;
import java.awt.TexturePaint;

public final class sprlzfa implements sprrwa {
   public static final sprlzfa spr_u2031_ = new sprlzfa();

   @Override
   public sprilfa spr_u251F__u2019_/* $VF was: spr┟’ */(Stroke stroke) {
      if (!stroke.getClass().equals(BasicStroke.class)) {
         return null;
      }

      BasicStroke basicstroke = (BasicStroke)stroke;
      sprzmfa sprzmfa = null;
      switch (basicstroke.getLineJoin()) {
         case 0:

            sprzmfa = sprzmfa.spr_u2026_;
            break;
         case 1:
            sprzmfa = sprzmfa.spr_u2031_;
            break;
         case 2:
            sprzmfa = sprzmfa.spr_u201D_;
      }

      sprwufa sprwufa = null;
      BasicStroke basicstroke1;
      switch (basicstroke.getEndCap()) {
         case 0:

            sprwufa = sprwufa.spr_u2031_;
            basicstroke1 = basicstroke;
            break;
         case 1:
            sprwufa = sprwufa.spr_u2026_;
         default:
            basicstroke1 = basicstroke;
            break;
         case 2:
            sprwufa = sprwufa.spr_u203C_;
            basicstroke1 = basicstroke;
      }

      float[] afloat;
      if ((afloat = basicstroke1.getDashArray()) != null && afloat.length != 0) {
         sprsqfa sprsqfa = null;
         if (sprevfa.spr_u2531__u2021__uFEFF__u2014_/* $VF was: spr┱‡﻿— */(afloat, sprxyfa.spr_u00AE_)) {
            sprsqfa = sprsqfa.spr_u201D_;
            basicstroke1 = basicstroke;
         } else if (sprevfa.spr_u2531__u2021__uFEFF__u2014_/* $VF was: spr┱‡﻿— */(afloat, sprxyfa.spr_u2046_)) {
            sprsqfa = sprsqfa.spr_u2026_;
            basicstroke1 = basicstroke;
         } else if (sprevfa.spr_u2531__u2021__uFEFF__u2014_/* $VF was: spr┱‡﻿— */(afloat, sprxyfa.spr_u00A7_)) {
            sprsqfa = sprsqfa.spr_u2031_;
            basicstroke1 = basicstroke;
         } else {
            if (!sprevfa.spr_u2531__u2021__uFEFF__u2014_/* $VF was: spr┱‡﻿— */(afloat, sprxyfa.spr_u00AC_)) {
               int[] aint1 = new int[afloat.length];
               int l = 1;
               int[] aint = aint1;
               float f = basicstroke.getLineWidth();

               int i;
               for (int j = i = 0; j < afloat.length; j = i) {
                  int k = i;
                  l = Math.round(afloat[i]);
                  i++;
                  aint[k] = l;
               }

               return sprilfa.spr_u3028__u2021__uFEFF__u2014_/* $VF was: spr〨‡﻿— */(Math.round(basicstroke.getLineWidth()), aint, sprwufa, sprzmfa);
            }

            sprsqfa = sprsqfa.spr_u2020_;
            basicstroke1 = basicstroke;
         }

         return sprilfa.spr_u215D__u2021__uFEFF__u2014_/* $VF was: spr⅝‡﻿— */(Math.round(basicstroke1.getLineWidth()), sprsqfa, sprwufa, sprzmfa);
      } else {
         return sprilfa.spr_u2518__u2020__uFEFF__u2014_/* $VF was: spr┘†﻿— */(Math.round(basicstroke.getLineWidth()), sprwufa, sprzmfa);
      }
   }

   @Override
   public sprlega spr_u252D__u2019_/* $VF was: spr┭’ */(Paint paint) {
      if (paint.getClass().equals(Color.class)) {
         return sprlega.spr_u2326__u2046__uFEFF__u2014_/* $VF was: spr⌦⁆﻿— */((Color)paint);
      } else if (paint.getClass().equals(TexturePaint.class)) {
         TexturePaint texturepaint;
         return sprlega.spr_u253A__u2046__uFEFF__u2014_/* $VF was: spr┺⁆﻿— */((texturepaint = (TexturePaint)paint).getImage(), texturepaint.getAnchorRect().getBounds());
      } else {
         GradientPaint gradientpaint;
         return paint.getClass().equals(GradientPaint.class)
            ? sprlega.spr_u25D0__u2020__uFEFF__u2014_/* $VF was: spr◐†﻿— */(
               (int)Math.round((gradientpaint = (GradientPaint)paint).getPoint1().getX()),
               (int)Math.round(gradientpaint.getPoint1().getY()),
               gradientpaint.getColor1(),
               (int)Math.round(gradientpaint.getPoint2().getX()),
               (int)Math.round(gradientpaint.getPoint2().getY()),
               gradientpaint.getColor2()
            )
            : null;
      }
   }

   @Override
   public sprlnfa spr_u258D__u2018_/* $VF was: spr▍‘ */(Composite composite) {
      return composite.getClass().equals(AlphaComposite.class) ? sprlnfa.spr_u2026_ : null;
   }
}
