package com.spire.presentation.packages;


import com.spire.presentation.packages.sprjsfa;
import com.spire.presentation.packages.sprrofa;
import com.spire.presentation.packages.sprssfa;
import java.awt.geom.Arc2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RectangularShape;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.geom.Arc2D.Float;
import java.io.IOException;

public abstract class sprbtfa extends sprssfa {
   public Point spr_u201D_;
   public Point spr_u2031_;

   public sprbtfa() {
   }

   public final java.awt.geom.Arc2D.Float spr_u2021__u2020__uFEFF__u2014_(int arg0, int arg1) {
      java.awt.Point recoveredValue0 = ((com.spire.presentation.packages.sprbtfa)(this)).spr_u201D_;
      float recoveredValue1 = this.spr_u2519__u2020__uFEFF__u2014_((java.awt.Point)(recoveredValue0));
      float recoveredValue2 = recoveredValue1;
      java.awt.Point recoveredValue3 = ((com.spire.presentation.packages.sprbtfa)(this)).spr_u2031_;
      float recoveredValue4 = this.spr_u2519__u2020__uFEFF__u2014_((java.awt.Point)(recoveredValue3));
      float recoveredValue5 = recoveredValue4;
      if (arg0 != 2) {
         int recoveredValue6 = (recoveredValue5 < recoveredValue2 ? -1 : recoveredValue5 == recoveredValue2 ? 0 : 1);
         if (recoveredValue6 >= 0) {
            float recoveredValue7 = (recoveredValue5 - recoveredValue2);
            float recoveredValue8 = recoveredValue7;
            float recoveredValue9 = java.lang.Math.abs((float)(recoveredValue7));
            double recoveredValue10 = (double)(recoveredValue9);
            int recoveredValue11 = (recoveredValue10 < 1e-05D ? -1 : recoveredValue10 == 1e-05D ? 0 : 1);
            if (recoveredValue11 >= 0) {
               java.awt.geom.Arc2D.Float recoveredValue14 = new java.awt.geom.Arc2D.Float((java.awt.geom.Rectangle2D)((((com.spire.presentation.packages.sprssfa)(this)).spr_u2031_)), (float)(recoveredValue2), (float)(recoveredValue8), (int)(arg1));
               return (java.awt.geom.Arc2D.Float)(recoveredValue14);
            } else {
               float recoveredValue15 = 360.0F;
               java.awt.geom.Arc2D.Float recoveredValue18 = new java.awt.geom.Arc2D.Float((java.awt.geom.Rectangle2D)((((com.spire.presentation.packages.sprssfa)(this)).spr_u2031_)), (float)(recoveredValue2), (float)(recoveredValue15), (int)(arg1));
               return (java.awt.geom.Arc2D.Float)(recoveredValue18);
            }
         } else {
            float recoveredValue19 = (recoveredValue5 + 360.0F);
            float recoveredValue20 = recoveredValue19;
            float recoveredValue21 = (recoveredValue20 - recoveredValue2);
            float recoveredValue22 = recoveredValue21;
            float recoveredValue23 = java.lang.Math.abs((float)(recoveredValue21));
            double recoveredValue24 = (double)(recoveredValue23);
            int recoveredValue25 = (recoveredValue24 < 1e-05D ? -1 : recoveredValue24 == 1e-05D ? 0 : 1);
            if (recoveredValue25 >= 0) {
               java.awt.geom.Arc2D.Float recoveredValue28 = new java.awt.geom.Arc2D.Float((java.awt.geom.Rectangle2D)((((com.spire.presentation.packages.sprssfa)(this)).spr_u2031_)), (float)(recoveredValue2), (float)(recoveredValue22), (int)(arg1));
               return (java.awt.geom.Arc2D.Float)(recoveredValue28);
            } else {
               float recoveredValue29 = 360.0F;
               java.awt.geom.Arc2D.Float recoveredValue32 = new java.awt.geom.Arc2D.Float((java.awt.geom.Rectangle2D)((((com.spire.presentation.packages.sprssfa)(this)).spr_u2031_)), (float)(recoveredValue2), (float)(recoveredValue29), (int)(arg1));
               return (java.awt.geom.Arc2D.Float)(recoveredValue32);
            }
         }
      } else {
         int recoveredValue33 = (recoveredValue5 > recoveredValue2 ? 1 : recoveredValue5 == recoveredValue2 ? 0 : -1);
         if (recoveredValue33 <= 0) {
            float recoveredValue34 = (recoveredValue5 - recoveredValue2);
            float recoveredValue35 = recoveredValue34;
            float recoveredValue36 = java.lang.Math.abs((float)(recoveredValue34));
            double recoveredValue37 = (double)(recoveredValue36);
            int recoveredValue38 = (recoveredValue37 < 1e-05D ? -1 : recoveredValue37 == 1e-05D ? 0 : 1);
            if (recoveredValue38 >= 0) {
               java.awt.geom.Arc2D.Float recoveredValue41 = new java.awt.geom.Arc2D.Float((java.awt.geom.Rectangle2D)((((com.spire.presentation.packages.sprssfa)(this)).spr_u2031_)), (float)(recoveredValue2), (float)(recoveredValue35), (int)(arg1));
               return (java.awt.geom.Arc2D.Float)(recoveredValue41);
            } else {
               float recoveredValue42 = 360.0F;
               java.awt.geom.Arc2D.Float recoveredValue45 = new java.awt.geom.Arc2D.Float((java.awt.geom.Rectangle2D)((((com.spire.presentation.packages.sprssfa)(this)).spr_u2031_)), (float)(recoveredValue2), (float)(recoveredValue42), (int)(arg1));
               return (java.awt.geom.Arc2D.Float)(recoveredValue45);
            }
         } else {
            float recoveredValue46 = (recoveredValue5 - 360.0F);
            float recoveredValue47 = recoveredValue46;
            float recoveredValue48 = (recoveredValue46 - recoveredValue2);
            float recoveredValue49 = recoveredValue48;
            float recoveredValue50 = java.lang.Math.abs((float)(recoveredValue48));
            double recoveredValue51 = (double)(recoveredValue50);
            int recoveredValue52 = (recoveredValue51 < 1e-05D ? -1 : recoveredValue51 == 1e-05D ? 0 : 1);
            if (recoveredValue52 >= 0) {
               java.awt.geom.Arc2D.Float recoveredValue55 = new java.awt.geom.Arc2D.Float((java.awt.geom.Rectangle2D)((((com.spire.presentation.packages.sprssfa)(this)).spr_u2031_)), (float)(recoveredValue2), (float)(recoveredValue49), (int)(arg1));
               return (java.awt.geom.Arc2D.Float)(recoveredValue55);
            } else {
               float recoveredValue56 = 360.0F;
               java.awt.geom.Arc2D.Float recoveredValue59 = new java.awt.geom.Arc2D.Float((java.awt.geom.Rectangle2D)((((com.spire.presentation.packages.sprssfa)(this)).spr_u2031_)), (float)(recoveredValue2), (float)(recoveredValue56), (int)(arg1));
               return (java.awt.geom.Arc2D.Float)(recoveredValue59);
            }
         }
      }
   }

   public sprbtfa(Rectangle rectangle, Point point, Point point1) {
      super(rectangle);
      this.spr_u201D_ = point;
      this.spr_u2031_ = point1;
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      short short2 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i + 2);
      int k = i + 4;
      this.spr_u2031_ = new Point(short2, sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i));
      short short1 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, k + 2);
      i = k + 4;
      this.spr_u201D_ = new Point(short1, sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, k));
      super.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, i, j);
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return super.spr_u2528__u2018_/* $VF was: spr┨‘ */() + 8;
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i + 4;
      sprjsfa.spr_u2540__u2020__uFEFF__u2014_/* $VF was: spr╀†﻿— */(abyte, i, this.spr_u2031_);
      i = j + 4;
      sprjsfa.spr_u2540__u2020__uFEFF__u2014_/* $VF was: spr╀†﻿— */(abyte, j, this.spr_u201D_);
      return super.spr_u2545__u2018_/* $VF was: spr╅‘ */(abyte, i);
   }


   private final float spr_u2519__u2020__uFEFF__u2014_(java.awt.Point arg0) {
      java.awt.Rectangle recoveredValue0 = ((com.spire.presentation.packages.sprssfa)(this)).spr_u2031_;
      double recoveredValue1 = ((java.awt.Rectangle)(recoveredValue0)).getCenterX();
      double recoveredValue2 = recoveredValue1;
      java.awt.Rectangle recoveredValue3 = ((com.spire.presentation.packages.sprssfa)(this)).spr_u2031_;
      double recoveredValue4 = ((java.awt.Rectangle)(recoveredValue3)).getCenterY();
      double recoveredValue5 = recoveredValue4;
      int recoveredValue6 = ((java.awt.Point)(arg0)).x;
      double recoveredValue7 = (double)(recoveredValue6);
      double recoveredValue8 = (recoveredValue7 - recoveredValue2);
      double recoveredValue9 = recoveredValue8;
      int recoveredValue10 = ((java.awt.Point)(arg0)).y;
      double recoveredValue11 = (double)(recoveredValue10);
      double recoveredValue12 = (recoveredValue11 - recoveredValue5);
      double recoveredValue13 = recoveredValue12;
      double recoveredValue14 = (recoveredValue9 * recoveredValue9);
      double recoveredValue15 = (recoveredValue13 * recoveredValue13);
      double recoveredValue16 = (recoveredValue14 + recoveredValue15);
      double recoveredValue17 = java.lang.Math.sqrt((double)(recoveredValue16));
      double recoveredValue18 = recoveredValue17;
      double recoveredValue19 = (recoveredValue13 / recoveredValue18);
      double recoveredValue20 = (recoveredValue9 / recoveredValue18);
      double recoveredValue21 = java.lang.Math.atan2((double)(recoveredValue19), (double)(recoveredValue20));
      double recoveredValue22 = -(recoveredValue21);
      double recoveredValue23 = (recoveredValue22 * 180.0D);
      double recoveredValue24 = (recoveredValue23 / 3.141592653589793D);
      float recoveredValue25 = (float)(recoveredValue24);
      float recoveredValue26 = recoveredValue25;
      int recoveredValue27 = (recoveredValue25 < 0.0F ? -1 : recoveredValue25 == 0.0F ? 0 : 1);
      if (recoveredValue27 >= 0) {
         return (float)(recoveredValue26);
      } else {
         float recoveredValue28 = (recoveredValue26 + 360.0F);
         float recoveredValue29 = recoveredValue28;
         return (float)(recoveredValue29);
      }
   }
}
