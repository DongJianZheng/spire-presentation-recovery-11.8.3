package com.spire.presentation.packages;

import java.awt.Color;
import java.awt.PaintContext;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.Point2D.Double;
import java.awt.geom.Point2D.Float;
import java.awt.image.ColorModel;

public final class spraxfa extends sprehga {
   private final Point2D spr_u2026_;
   private final Point2D spr_u203C_;
   private float spr_u201D_ = 1.0F;
   private float spr_u2031_ = 0.0F;

   public spraxfa(float f, float f1, float f2, float f3, float[] afloat, Color[] acolor) {
      this(new Float(f, f1), new Float(f2, f3), afloat, acolor, spruwfa.spr_u201D_);
   }

   @Override
   public java.awt.PaintContext createContext(java.awt.image.ColorModel arg0, java.awt.Rectangle arg1, java.awt.geom.Rectangle2D arg2, java.awt.geom.AffineTransform arg3, java.awt.RenderingHints arg4) {
      java.awt.geom.AffineTransform recoveredValue1 = new java.awt.geom.AffineTransform((java.awt.geom.AffineTransform)(arg3));
      java.awt.geom.AffineTransform recoveredValue2 = recoveredValue1;
      java.awt.geom.AffineTransform recoveredValue3 = ((com.spire.presentation.packages.sprehga)(this)).spr_u00AE_;
      ((java.awt.geom.AffineTransform)(recoveredValue1)).concatenate((java.awt.geom.AffineTransform)(recoveredValue3));
      float[] recoveredValue4 = ((com.spire.presentation.packages.sprehga)(this)).spr_u2018_;
      int recoveredValue5 = recoveredValue4.length;
      if (recoveredValue5 != 2) {
         com.spire.presentation.packages.sproaga recoveredValue13 = new com.spire.presentation.packages.sproaga((com.spire.presentation.packages.spraxfa)(this), (java.awt.image.ColorModel)(arg0), (java.awt.Rectangle)(arg1), (java.awt.geom.Rectangle2D)(arg2), (java.awt.geom.AffineTransform)(recoveredValue2), (java.awt.RenderingHints)(arg4), (java.awt.geom.Point2D)((((com.spire.presentation.packages.spraxfa)(this)).spr_u2026_)), (java.awt.geom.Point2D)((((com.spire.presentation.packages.spraxfa)(this)).spr_u203C_)), (float[])((((com.spire.presentation.packages.sprehga)(this)).spr_u2018_)), (java.awt.Color[])((((com.spire.presentation.packages.sprehga)(this)).spr_u2020_)), (com.spire.presentation.packages.spruwfa)((((com.spire.presentation.packages.sprehga)(this)).spr_u2026_)), (com.spire.presentation.packages.sprzbga)((((com.spire.presentation.packages.sprehga)(this)).spr_u2031_)));
         return (java.awt.PaintContext)(recoveredValue13);
      } else {
         com.spire.presentation.packages.spruwfa recoveredValue14 = ((com.spire.presentation.packages.sprehga)(this)).spr_u2026_;
         com.spire.presentation.packages.spruwfa recoveredValue15 = com.spire.presentation.packages.spruwfa.spr_u2026_;
         if (((java.lang.Object)(recoveredValue14)) == ((java.lang.Object)(recoveredValue15))) {
            com.spire.presentation.packages.sproaga recoveredValue23 = new com.spire.presentation.packages.sproaga((com.spire.presentation.packages.spraxfa)(this), (java.awt.image.ColorModel)(arg0), (java.awt.Rectangle)(arg1), (java.awt.geom.Rectangle2D)(arg2), (java.awt.geom.AffineTransform)(recoveredValue2), (java.awt.RenderingHints)(arg4), (java.awt.geom.Point2D)((((com.spire.presentation.packages.spraxfa)(this)).spr_u2026_)), (java.awt.geom.Point2D)((((com.spire.presentation.packages.spraxfa)(this)).spr_u203C_)), (float[])((((com.spire.presentation.packages.sprehga)(this)).spr_u2018_)), (java.awt.Color[])((((com.spire.presentation.packages.sprehga)(this)).spr_u2020_)), (com.spire.presentation.packages.spruwfa)((((com.spire.presentation.packages.sprehga)(this)).spr_u2026_)), (com.spire.presentation.packages.sprzbga)((((com.spire.presentation.packages.sprehga)(this)).spr_u2031_)));
            return (java.awt.PaintContext)(recoveredValue23);
         } else {
            com.spire.presentation.packages.sprzbga recoveredValue24 = ((com.spire.presentation.packages.sprehga)(this)).spr_u2031_;
            com.spire.presentation.packages.sprzbga recoveredValue25 = com.spire.presentation.packages.sprzbga.spr_u203C_;
            if (((java.lang.Object)(recoveredValue24)) != ((java.lang.Object)(recoveredValue25))) {
               com.spire.presentation.packages.sproaga recoveredValue33 = new com.spire.presentation.packages.sproaga((com.spire.presentation.packages.spraxfa)(this), (java.awt.image.ColorModel)(arg0), (java.awt.Rectangle)(arg1), (java.awt.geom.Rectangle2D)(arg2), (java.awt.geom.AffineTransform)(recoveredValue2), (java.awt.RenderingHints)(arg4), (java.awt.geom.Point2D)((((com.spire.presentation.packages.spraxfa)(this)).spr_u2026_)), (java.awt.geom.Point2D)((((com.spire.presentation.packages.spraxfa)(this)).spr_u203C_)), (float[])((((com.spire.presentation.packages.sprehga)(this)).spr_u2018_)), (java.awt.Color[])((((com.spire.presentation.packages.sprehga)(this)).spr_u2020_)), (com.spire.presentation.packages.spruwfa)((((com.spire.presentation.packages.sprehga)(this)).spr_u2026_)), (com.spire.presentation.packages.sprzbga)((((com.spire.presentation.packages.sprehga)(this)).spr_u2031_)));
               return (java.awt.PaintContext)(recoveredValue33);
            } else {
               com.spire.presentation.packages.spruwfa recoveredValue34 = ((com.spire.presentation.packages.sprehga)(this)).spr_u2026_;
               com.spire.presentation.packages.spruwfa recoveredValue35 = com.spire.presentation.packages.spruwfa.spr_u201D_;
               if (((java.lang.Object)(recoveredValue34)) == ((java.lang.Object)(recoveredValue35))) {
                  int recoveredValue36 = 0;
                  com.spire.presentation.packages.sprcaga recoveredValue44 = new com.spire.presentation.packages.sprcaga((java.awt.image.ColorModel)(arg0), (java.awt.geom.Point2D)((((com.spire.presentation.packages.spraxfa)(this)).spr_u2026_)), (java.awt.geom.Point2D)((((com.spire.presentation.packages.spraxfa)(this)).spr_u203C_)), (java.awt.geom.AffineTransform)(recoveredValue2), (java.awt.Color)(((((com.spire.presentation.packages.sprehga)(this)).spr_u2020_)[0])), (java.awt.Color)(((((com.spire.presentation.packages.sprehga)(this)).spr_u2020_)[1])), (boolean)(((recoveredValue36 & 1) != 0)));
                  return (java.awt.PaintContext)(recoveredValue44);
               } else {
                  int recoveredValue45 = 1;
                  com.spire.presentation.packages.sprcaga recoveredValue53 = new com.spire.presentation.packages.sprcaga((java.awt.image.ColorModel)(arg0), (java.awt.geom.Point2D)((((com.spire.presentation.packages.spraxfa)(this)).spr_u2026_)), (java.awt.geom.Point2D)((((com.spire.presentation.packages.spraxfa)(this)).spr_u203C_)), (java.awt.geom.AffineTransform)(recoveredValue2), (java.awt.Color)(((((com.spire.presentation.packages.sprehga)(this)).spr_u2020_)[0])), (java.awt.Color)(((((com.spire.presentation.packages.sprehga)(this)).spr_u2020_)[1])), (boolean)(((recoveredValue45 & 1) != 0)));
                  return (java.awt.PaintContext)(recoveredValue53);
               }
            }
         }
      }
   }

   public float spr_u2523__u2530_/* $VF was: spr┣┰ */() {
      return this.spr_u201D_;
   }

   public float spr_u25A4__u2020__uFEFF__u2014_/* $VF was: spr▤†﻿— */() {
      return this.spr_u2031_;
   }

   public spraxfa(float f, float f1, float f2, float f3, float[] afloat, Color[] acolor, spruwfa spruwfa) {
      this(new Float(f, f1), new Float(f2, f3), afloat, acolor, spruwfa);
   }

   public spraxfa(Point2D point2d, Point2D point2d1, float[] afloat, Color[] acolor, spruwfa spruwfa) {
      this(point2d, point2d1, afloat, acolor, spruwfa, sprzbga.spr_u203C_, new AffineTransform());
   }

   public spraxfa(float f, float f1, float f2, float f3, float[] afloat, Color[] acolor, spruwfa spruwfa, float f4, float f5) {
      this(f, f1, f2, f3, afloat, acolor, spruwfa);
      this.spr_u201D_ = f5;
      this.spr_u2031_ = f4;
   }

   public spraxfa(Point2D point2d, Point2D point2d1, float[] afloat, Color[] acolor) {
      this(point2d, point2d1, afloat, acolor, spruwfa.spr_u201D_);
   }

   public spraxfa(Point2D point2d, Point2D point2d1, float[] afloat, Color[] acolor, spruwfa spruwfa, sprzbga sprzbga, AffineTransform affinetransform) {
      super(afloat, acolor, spruwfa, sprzbga, affinetransform);
      if (point2d != null && point2d1 != null) {
         this.spr_u2026_ = new Double(point2d.getX(), point2d.getY());
         this.spr_u203C_ = new Double(point2d1.getX(), point2d1.getY());
      } else {
         throw new NullPointerException(spraqe.spr_u2156__u201C_/* $VF was: spr⅖“ */("{}I{\\)IgL)MgL)XfAg\\z\bd]z\\)Jl\bgGg\u0005g]eD"));
      }
   }

   public Point2D spr_u2525__u250A_/* $VF was: spr┥┊ */() {
      return new Double(this.spr_u203C_.getX(), this.spr_u203C_.getY());
   }

   public Point2D spr_u3004__u2509_/* $VF was: spr〄┉ */() {
      return new Double(this.spr_u2026_.getX(), this.spr_u2026_.getY());
   }
}
