package com.spire.presentation.packages;

import java.awt.Color;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.awt.image.ColorModel;

public final class sproaga extends sprczfa {
   private final double spr_u00B6_;
   private float spr_u2020_;
   private final double spr_u2026_;
   private float spr_u201D_ = 1.0F;
   private final double spr_u2031_;

   @Override
   public void spr_u215E__u2020__uFEFF__u2014_(int[] arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
      this.spr_u224C__u2046__uFEFF__u2014_((int[])(arg0), (int)(arg1), (int)(arg2), (int)(arg3), (int)(arg4), (int)(arg5), (int)(arg6));
      return;
   }

   public sproaga(
      spraxfa spraxfa,
      ColorModel colormodel,
      Rectangle rectangle,
      Rectangle2D rectangle2d,
      AffineTransform affinetransform,
      RenderingHints renderinghints,
      Point2D point2d,
      Point2D point2d1,
      float[] afloat,
      Color[] acolor,
      spruwfa spruwfa,
      sprzbga sprzbga
   ) {
      super(spraxfa, colormodel, rectangle, rectangle2d, affinetransform, renderinghints, afloat, acolor, spruwfa, sprzbga);
      this.spr_u2020_ = 1.0F;
      this.spr_u201D_ = spraxfa.spr_u2523__u2530_/* $VF was: spr┣┰ */();
      this.spr_u2020_ = spraxfa.spr_u25A4__u2020__uFEFF__u2014_/* $VF was: spr▤†﻿— */();
      double d0 = point2d.getX();
      double d1 = point2d.getY();
      double d2 = point2d1.getX();
      double d3 = point2d1.getY();
      double d4 = d2 - d0;
      double d5 = d3 - d1;
      double d6 = d4 * d4 + d5 * d5;
      double d7 = d4 / d6;
      double d8 = d5 / d6;
      this.spr_u2031_ = this.spr_u00AE_ * d7 + this.spr_u203C_ * d8;
      this.spr_u2026_ = this.spr_u2022_ * d7 + this.spr_u00A9_ * d8;
      this.spr_u00B6_ = (this.spr_u2018_ - d0) * d7 + (this.spr_u201C_ - d1) * d8;
   }

   private void spr_u224C__u2046__uFEFF__u2014_(int[] arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
      double recoveredValue0 = 0.0D;
      int recoveredValue1 = (arg1 + arg5);
      int recoveredValue2 = recoveredValue1;
      double recoveredValue3 = ((com.spire.presentation.packages.sproaga)(this)).spr_u2031_;
      double recoveredValue4 = (double)(arg3);
      double recoveredValue5 = (recoveredValue3 * recoveredValue4);
      double recoveredValue6 = ((com.spire.presentation.packages.sproaga)(this)).spr_u00B6_;
      double recoveredValue7 = (recoveredValue5 + recoveredValue6);
      double recoveredValue8 = recoveredValue7;
      int recoveredValue9 = 0;
      int recoveredValue10 = (int)(arg1);
      double recoveredValue11 = (double)(recoveredValue0);
      int recoveredValue12 = (int)(recoveredValue2);
      int recoveredValue13 = (int)(recoveredValue9);
      int recoveredValue14 = (int)(0);
      looprecoveredValue15: while (true) {
         if (recoveredValue14 >= arg6) {
            return;
         } else {
            double recoveredValue16 = ((com.spire.presentation.packages.sproaga)(this)).spr_u2026_;
            int recoveredValue17 = (arg4 + recoveredValue13);
            double recoveredValue18 = (double)(recoveredValue17);
            double recoveredValue19 = (recoveredValue16 * recoveredValue18);
            double recoveredValue20 = (recoveredValue8 + recoveredValue19);
            double recoveredValue21 = recoveredValue20;
            int recoveredValue22 = (int)(recoveredValue10);
            double recoveredValue23 = (double)(recoveredValue21);
            int recoveredValue24 = (int)(recoveredValue10);
            looprecoveredValue25: while (true) {
               if (recoveredValue24 >= recoveredValue12) {
                  int recoveredValue26 = (recoveredValue22 + arg2);
                  int recoveredValue27 = recoveredValue26;
                  int recoveredValue28 = recoveredValue13 + (1);
                  int recoveredValue29 = (recoveredValue26 + arg5);
                  int recoveredValue30 = recoveredValue29;
                  int recoveredValue31 = (int)(recoveredValue27);
                  double recoveredValue32 = (double)(recoveredValue23);
                  int recoveredValue33 = (int)(recoveredValue30);
                  int recoveredValue34 = (int)(recoveredValue28);
                  int recoveredValue35 = (int)(recoveredValue28);
                  recoveredValue10 = recoveredValue31;
                  recoveredValue11 = recoveredValue32;
                  recoveredValue12 = recoveredValue33;
                  recoveredValue13 = recoveredValue34;
                  recoveredValue14 = recoveredValue35;
                  continue looprecoveredValue15;
               } else {
                  float recoveredValue36 = (float)(recoveredValue23);
                  int recoveredValue37 = recoveredValue22 + (1);
                  float recoveredValue38 = ((com.spire.presentation.packages.sproaga)(this)).spr_u2020_;
                  float recoveredValue39 = ((com.spire.presentation.packages.sproaga)(this)).spr_u201D_;
                  int recoveredValue40 = ((com.spire.presentation.packages.sproaga)(this)).spr_u2542__u2046__uFEFF__u2014_((float)(recoveredValue36), (float)(recoveredValue38), (float)(recoveredValue39));
                  arg0[recoveredValue22] = recoveredValue40;
                  double recoveredValue41 = ((com.spire.presentation.packages.sproaga)(this)).spr_u2031_;
                  double recoveredValue42 = (recoveredValue23 + recoveredValue41);
                  double recoveredValue43 = recoveredValue42;
                  int recoveredValue44 = (int)(recoveredValue37);
                  double recoveredValue45 = (double)(recoveredValue43);
                  int recoveredValue46 = (int)(recoveredValue37);
                  recoveredValue22 = recoveredValue44;
                  recoveredValue23 = recoveredValue45;
                  recoveredValue24 = recoveredValue46;
                  continue looprecoveredValue25;
               }
            }
         }
      }
   }
}
