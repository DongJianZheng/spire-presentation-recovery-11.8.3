package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcbea;
import com.spire.presentation.packages.sprduda;
import com.spire.presentation.packages.spretda;
import com.spire.presentation.packages.sprjea;
import com.spire.presentation.packages.sprjtda;
import com.spire.presentation.packages.sprorda;
import com.spire.presentation.packages.sprwrda;
import com.spire.presentation.packages.sprxqda;
import com.spire.presentation.packages.sprxyda;
import java.awt.BasicStroke;
import java.awt.Shape;
import java.awt.geom.AffineTransform;
import java.awt.geom.GeneralPath;
import java.awt.geom.PathIterator;
import java.util.Arrays;

public class sprcaea {
   public static void spr_u215B__u2122_/* $VF was: spr⅛™ */(PathIterator pathiterator, sprjea sprjea) {
      spr_u25A9__u2121_/* $VF was: spr▩℡ */(pathiterator, sprjea);
      sprjea.spr_u2509__u2018_/* $VF was: spr┉‘ */();
   }

   public Shape spr_u203C__u2120_/* $VF was: spr‼℠ */(Shape shape, float f, int i, int j, int k, float f1, float[] afloat, float f2, int l) {
      GeneralPath generalpath;
      GeneralPath generalpath1 = generalpath = new GeneralPath();
      this.spr_u2515__u2121_/* $VF was: spr┕℡ */(shape, null, f, sprjtda.spr_u203C_, i, j, k, f1, afloat, f2, l, new sprwrda(this, generalpath));
      return generalpath1;
   }

   public Shape spr_u25A7__u2121_/* $VF was: spr▧℡ */(Shape shape, AffineTransform affinetransform, float f, int i, int j, int k, float f1, float[] afloat, float f2, int l) {
      GeneralPath generalpath;
      GeneralPath generalpath1 = generalpath = new GeneralPath();
      this.spr_u2515__u2121_/* $VF was: spr┕℡ */(shape, affinetransform, f, sprjtda.spr_u203C_, i, j, k, f1, afloat, f2, l, new spretda(this, generalpath));
      return generalpath1;
   }

   public void spr_u2551__u2121_(java.awt.Shape arg0, java.awt.geom.AffineTransform arg1, java.awt.BasicStroke arg2, boolean arg3, boolean arg4, boolean arg5, com.spire.presentation.packages.sprjea arg6) {
      if ((arg4 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprjtda recoveredValue0 = com.spire.presentation.packages.sprjtda.spr_u203C_;
         com.spire.presentation.packages.sprjtda recoveredValue1 = recoveredValue0;
         ((com.spire.presentation.packages.sprcaea)(this)).spr_u253D__u2121_((java.awt.Shape)(arg0), (java.awt.geom.AffineTransform)(arg1), (java.awt.BasicStroke)(arg2), (boolean)(arg3), (com.spire.presentation.packages.sprjtda)(recoveredValue1), (boolean)(arg5), (com.spire.presentation.packages.sprjea)(arg6));
         return;
      } else {
         if ((arg5 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprjtda recoveredValue2 = com.spire.presentation.packages.sprjtda.spr_u2031_;
            com.spire.presentation.packages.sprjtda recoveredValue3 = recoveredValue2;
            ((com.spire.presentation.packages.sprcaea)(this)).spr_u253D__u2121_((java.awt.Shape)(arg0), (java.awt.geom.AffineTransform)(arg1), (java.awt.BasicStroke)(arg2), (boolean)(arg3), (com.spire.presentation.packages.sprjtda)(recoveredValue3), (boolean)(arg5), (com.spire.presentation.packages.sprjea)(arg6));
            return;
         } else {
            com.spire.presentation.packages.sprjtda recoveredValue4 = com.spire.presentation.packages.sprjtda.spr_u2026_;
            com.spire.presentation.packages.sprjtda recoveredValue5 = recoveredValue4;
            ((com.spire.presentation.packages.sprcaea)(this)).spr_u253D__u2121_((java.awt.Shape)(arg0), (java.awt.geom.AffineTransform)(arg1), (java.awt.BasicStroke)(arg2), (boolean)(arg3), (com.spire.presentation.packages.sprjtda)(recoveredValue5), (boolean)(arg5), (com.spire.presentation.packages.sprjea)(arg6));
            return;
         }
      }
   }

   public static void spr_u25A9__u2121_/* $VF was: spr▩℡ */(PathIterator pathiterator, sprjea sprjea) {
      float[] afloat1 = new float[6];
      boolean flag = true;
      float[] afloat = afloat1;

      for (PathIterator pathiterator1 = pathiterator; !pathiterator1.isDone(); pathiterator1 = pathiterator) {
         PathIterator pathiterator2;
         switch (pathiterator.currentSegment(afloat)) {
            case 0:

               sprjea.spr_u250F__u2013_/* $VF was: spr┏– */(afloat[0], afloat[1]);
               pathiterator2 = pathiterator;
               break;
            case 1:
               sprjea.spr_u2243__u00A9_/* $VF was: spr≃© */(afloat[0], afloat[1]);
               pathiterator2 = pathiterator;
               break;
            case 2:
               sprjea.spr_u257D__u2018_/* $VF was: spr╽‘ */(afloat[0], afloat[1], afloat[2], afloat[3]);
               pathiterator2 = pathiterator;
               break;
            case 3:
               sprjea.spr_u21C6__u2019_/* $VF was: spr⇆’ */(afloat[0], afloat[1], afloat[2], afloat[3], afloat[4], afloat[5]);
               pathiterator2 = pathiterator;
               break;
            case 4:
               sprjea.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            default:
               pathiterator2 = pathiterator;
         }

         pathiterator2.next();
      }
   }

   public void spr_u2515__u2121_/* $VF was: spr┕℡ */(
      Shape shape, AffineTransform affinetransform, float f, sprjtda sprjtda, int i, int j, int k, float f1, float[] afloat, float f2, int l, sprjea sprjea
   ) {
      AffineTransform affinetransform1 = null;
      Object object = null;
      PathIterator pathiterator = null;
      if (affinetransform != null && !affinetransform.isIdentity()) {
         double d0 = affinetransform.getScaleX();
         double d1 = affinetransform.getShearX();
         double d2 = affinetransform.getShearY();
         double d3 = affinetransform.getScaleY();
         if (Math.abs(d0 * d3 - d2 * d1) <= 3.0E-45F) {
            sprjea.spr_u250F__u2013_/* $VF was: spr┏– */(0.0F, 0.0F);
            sprjea.spr_u2509__u2018_/* $VF was: spr┉‘ */();
            return;
         }

         if (spr_u2522__u2121_/* $VF was: spr┢℡ */(d0 * d1 + d2 * d3, 2) && spr_u2522__u2121_/* $VF was: spr┢℡ */(d0 * d0 + d2 * d2 - (d1 * d1 + d3 * d3), 2)) {
            double d4 = Math.sqrt(d0 * d0 + d2 * d2);
            if (afloat != null) {
               afloat = Arrays.copyOf(afloat, afloat.length);

               int i1;
               for (int j1 = i1 = 0; j1 < afloat.length; j1 = i1) {
                  int k1 = i1;
                  float f3 = (float)(d4 * afloat[i1]);
                  i1++;
                  afloat[k1] = f3;
               }

               f2 = (float)(d4 * f2);
            }

            f = (float)(d4 * f);
            pathiterator = shape.getPathIterator(null);
            if (sprjtda != sprjtda.spr_u203C_) {
               pathiterator = new sprduda(pathiterator, sprjtda);
            }
         } else if (sprjtda != sprjtda.spr_u203C_) {
            affinetransform1 = affinetransform;
            pathiterator = shape.getPathIterator(affinetransform);
            pathiterator = new sprduda(pathiterator, sprjtda);
         } else {
            affinetransform1 = affinetransform;
            pathiterator = shape.getPathIterator(null);
         }
      } else {
         affinetransform1 = affinetransform;
         pathiterator = shape.getPathIterator(null);
         if (sprjtda != sprjtda.spr_u203C_) {
            pathiterator = new sprduda(pathiterator, sprjtda);
         }
      }

      sprjea = sprcbea.spr_u2102__u2122_/* $VF was: sprℂ™ */(sprcbea.spr_u250A__u2121_/* $VF was: spr┊℡ */(sprjea, (AffineTransform)object), affinetransform1);
      sprjea = new sprorda(sprjea, f, i, j, k, f1, l);
      if (afloat != null) {
         sprjea = new sprxyda(sprjea, afloat, f2);
      }

      sprjea = sprcbea.spr_u215B__u2121_/* $VF was: spr⅛℡ */(sprjea, affinetransform1);
      spr_u215B__u2122_/* $VF was: spr⅛™ */(pathiterator, sprjea);
   }

   public void spr_u253D__u2121_/* $VF was: spr┽℡ */(
      Shape shape, AffineTransform affinetransform, BasicStroke basicstroke, boolean i, sprjtda sprjtda, boolean j, sprjea sprjea
   ) {
      float f;
      sprcaea sprcaea;
      if (i) {
         if (j) {
            sprcaea = this;
            f = this.spr_u2026__u2120_/* $VF was: spr…℠ */(affinetransform, 0.5F);
         } else {
            sprcaea = this;
            f = this.spr_u2026__u2120_/* $VF was: spr…℠ */(affinetransform, 1.0F);
         }
      } else {
         f = basicstroke.getLineWidth();
         sprcaea = this;
      }

      sprcaea.spr_u2515__u2121_/* $VF was: spr┕℡ */(
         shape,
         null,
         f,
         sprjtda,
         basicstroke.getEndCap(),
         basicstroke.getEndCap(),
         basicstroke.getLineJoin(),
         basicstroke.getMiterLimit(),
         basicstroke.getDashArray(),
         basicstroke.getDashPhase(),
         0,
         sprjea
      );
   }

   private /* synthetic */ float spr_u2026__u2120_(AffineTransform arg0, float arg1) {
        float f;
        double d;
        if ((arg0.getType() & 0x24) != 0) {
            d = Math.sqrt(arg0.getDeterminant());
            f = arg1;
        } else {
            AffineTransform affineTransform = arg0;
            double d2 = affineTransform.getScaleX();
            double d3 = affineTransform.getShearX();
            double d4 = affineTransform.getShearY();
            double d5 = affineTransform.getScaleY();
            double d6 = d2;
            double d7 = d4;
            double d8 = d6 * d6 + d7 * d7;
            double d9 = 2.0 * (d2 * d3 + d4 * d5);
            double d10 = d3;
            double d11 = d5;
            double d12 = d10 * d10 + d11 * d11;
            double d13 = d9;
            double d14 = Math.sqrt(d13 * d13 + (d8 - d12) * (d8 - d12));
            d = Math.sqrt((d8 + d12 + d14) / 2.0);
            f = arg1;
        }
        return (float)((double)f / d);
    }

   private static /* synthetic */ boolean spr_u2522__u2121_(double arg0, int arg1) {
        return Math.abs(arg0) < (double)arg1 * sprxqda.spr_u2593__u2121_((double)arg0);
    }
}
