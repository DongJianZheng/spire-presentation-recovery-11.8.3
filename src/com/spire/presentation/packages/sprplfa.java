package com.spire.presentation.packages;

import java.awt.Color;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.Shape;
import java.awt.font.FontRenderContext;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.nio.charset.Charset;
import java.util.ArrayList;

public class sprplfa extends sprutfa {
   private ArrayList spr_u00B6_ = new ArrayList();
   public static final int spr_u201C_ = 10;
   private sprqufa spr_u2018_;
   private int spr_u2020_;
   private sprwtfa spr_u203C_ = new sprwtfa();
   private Shape spr_u201D_;
   public Charset spr_u2031_;

   @Override
   public void spr_u253C__u2020__uFEFF__u2014_/* $VF was: spr┼†﻿— */(Point[][] apoint) {
      this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new sprsufa(apoint));
   }

   @Override
   public void spr_u2553__u2021__uFEFF__u2014_/* $VF was: spr╓‡﻿— */(Point[] apoint) {
      Point[] apoint2 = new Point[apoint.length];
      boolean flag = true;
      Point[] apoint1 = apoint2;
      System.arraycopy(apoint, 0, apoint1, 1, apoint.length);
      boolean flag1 = false;
      apoint1[0] = new Point(this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), this.spr_u3181_());
      this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new sprsvfa(apoint1));
   }

   @Override
   public void spr_u2591__u2021__uFEFF__u2014_/* $VF was: spr░‡﻿— */(Rectangle rectangle) {
      this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new sprttfa(rectangle));
   }

   @Override
   public void spr_u215B__u2021__uFEFF__u2014_/* $VF was: spr⅛‡﻿— */(Point[] apoint) {
      this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new sprqrfa(apoint));
   }

   @Override
   public void spr_u25D0__u2021__uFEFF__u2014_/* $VF was: spr◐‡﻿— */(Point[] apoint) {
      Point[] apoint2 = new Point[apoint.length];
      boolean flag = true;
      Point[] apoint1 = apoint2;
      System.arraycopy(apoint, 0, apoint1, 1, apoint.length);
      boolean flag1 = false;
      apoint1[0] = new Point(this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), this.spr_u3181_());
      this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new sprsvfa(apoint1));
   }

   @Override
   public void spr_u257E__u2021__uFEFF__u2014_() {
      java.awt.Shape recoveredValue0 = this.spr_u201D_;
      com.spire.presentation.packages.sprqlfa recoveredValue1 = com.spire.presentation.packages.sprplfa.spr_u2508__u2021__uFEFF__u2014_((java.awt.Shape)(recoveredValue0));
      ((com.spire.presentation.packages.sprplfa)(this)).spr_u258D__u2021__uFEFF__u2014_((com.spire.presentation.packages.sprqlfa)(recoveredValue1));
      return;
   }

   @Override
   public void spr_u25A7__u2021__uFEFF__u2014_/* $VF was: spr▧‡﻿— */(int i, int j) {
      this.spr_u00B6_.add(i, new sprmpfa(j));
   }

   @Override
   public void spr_u2516__u2021__uFEFF__u2014_/* $VF was: spr┖‡﻿— */(Point[] apoint) {
      this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new sprsvfa(apoint));
   }

   @Override
   public void spr_u2449__u2021__uFEFF__u2014_/* $VF was: spr⑉‡﻿— */(spreufa spreufa, int i) {
      this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new sprqqfa(spreufa));
   }

   @Override
   public void spr_u251E__u2020__uFEFF__u2014_/* $VF was: spr┞†﻿— */(Object object, int i) {
      if (object instanceof sprqlfa) {
         this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new sprenfa((sprqlfa)object));
      } else {
         super.spr_u251E__u2020__uFEFF__u2014_/* $VF was: spr┞†﻿— */(object, i);
      }
   }

   @Override
   public void spr_u215B__uFEFF__u2014_() {
      java.awt.Shape recoveredValue0 = this.spr_u201D_;
      java.awt.Point[][] recoveredValue1 = this.spr_u25A8__u2021__uFEFF__u2014_((java.awt.Shape)(recoveredValue0));
      ((com.spire.presentation.packages.sprplfa)(this)).spr_u2506__u2021__uFEFF__u2014_((java.awt.Point[][])(recoveredValue1));
      return;
   }

   @Override
   public void spr_u2526__u2020__uFEFF__u2014_/* $VF was: spr┦†﻿— */(Point[] apoint, Color[] acolor, int[] aint) {
   }

   @Override
   public void spr_u21A0__u2020__uFEFF__u2014_/* $VF was: spr↠†﻿— */(Color color) {
      this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new sprusfa(color));
   }

   @Override
   public void spr_uFE3B__u00B6_/* $VF was: spr︻¶ */() {
      this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new sprrvfa(0));
   }

   @Override
   public void spr_u25CD__u2021__uFEFF__u2014_/* $VF was: spr◍‡﻿— */(int i, int j) {
      this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new sprfufa(i, j));
   }

   @Override
   public void spr_u232D__u2020__uFEFF__u2014_(java.awt.Rectangle arg0) {
      com.spire.presentation.packages.sprzwfa recoveredValue0 = com.spire.presentation.packages.sprzwfa.spr_u2018_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprplfa)(this)).spr_u253D__u2021__uFEFF__u2014_((java.lang.Object)(recoveredValue0));
      int recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.spreqfa recoveredValue4 = new com.spire.presentation.packages.spreqfa((int)(recoveredValue2));
      this.spr_u251A__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprpofa)(recoveredValue4));
      com.spire.presentation.packages.sprttfa recoveredValue6 = new com.spire.presentation.packages.sprttfa((java.awt.Rectangle)(arg0));
      this.spr_u251A__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprpofa)(recoveredValue6));
      int recoveredValue7 = ((com.spire.presentation.packages.sprutfa)(this)).spr_u201D_;
      if (recoveredValue7 <= 0) {
         ((com.spire.presentation.packages.sprplfa)(this)).spr_u2449__u2020__uFEFF__u2014_((int)(recoveredValue2));
         return;
      } else {
         com.spire.presentation.packages.spreqfa recoveredValue10 = new com.spire.presentation.packages.spreqfa((int)((((com.spire.presentation.packages.sprutfa)(this)).spr_u201D_)));
         this.spr_u251A__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprpofa)(recoveredValue10));
         ((com.spire.presentation.packages.sprplfa)(this)).spr_u2449__u2020__uFEFF__u2014_((int)(recoveredValue2));
         return;
      }
   }

   @Override
   public void spr_u233A__u2020__uFEFF__u2014_/* $VF was: spr⌺†﻿— */(String[] astring, Point[] apoint, FontRenderContext fontrendercontext) {
      int i;
      for (int j = i = 0; j < astring.length; j = i) {
         String s = astring[i];
         Point point = apoint[i];
         i++;
         this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new sprkufa(new sprrlfa(s, this.spr_u2031_, point)));
      }
   }

   @Override
   public void spr_u322B__u20E1__u2021__uFEFF__u2014_/* $VF was: spr㈫⃡‡﻿— */(int i, int j) {
      this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new sprymfa(i, j));
   }

   @Override
   public void spr_u252E__u2021__uFEFF__u2014_/* $VF was: spr┮‡﻿— */(Shape shape) {
      this.spr_u201D_ = shape;
   }

   @Override
   public void spr_u258D__u2021__uFEFF__u2014_/* $VF was: spr▍‡﻿— */(sprqlfa sprqlfa) {
      int i = this.spr_u253D__u2021__uFEFF__u2014_/* $VF was: spr┽‡﻿— */(sprqlfa);
      this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new sprrvfa(i));
      this.spr_u2449__u2020__uFEFF__u2014_/* $VF was: spr⑉†﻿— */(i);
   }

   public sprplfa(Rectangle rectangle, Charset charset, short i) {
      this.spr_u2018_ = new sprqufa();
      this.spr_u2020_ = 0;
      this.spr_u203C_.spr_u2031_ = rectangle;
      this.spr_u203C_.spr_u201D_ = (short)i;
      this.spr_u2031_ = charset != null ? charset : Charset.forName("ISO-8859-1");
      this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new sprnmfa((short)8));
      this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new sprdofa((short)1));
      this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new sprxufa((short)24));
   }

   @Override
   public void spr_uFEFF__u2014__u2020__uFEFF__u2014_/* $VF was: spr﻿—†﻿— */(int i) {
   }

   @Override
   public void spr_u232C__u2020__uFEFF__u2014_/* $VF was: spr⌬†﻿— */(BufferedImage bufferedimage, Rectangle rectangle, Rectangle rectangle1) {
      try {
         int[] aint1 = new int[1];
         boolean flag = true;
         int[] aint = aint1;
         new sproxfa(bufferedimage, false, aint);
         this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new sprypfa());
      } catch (sprrofa sprrofa) {
      }
   }

   @Override
   public void spr_u2529__u2020__uFEFF__u2014_/* $VF was: spr┩†﻿— */(AffineTransform affinetransform) {
      Rectangle rectangle;
      Rectangle rectangle1;
      sprplfa sprplfa;
      if (affinetransform != null && !affinetransform.isIdentity()) {
         sprplfa = this;
         rectangle1 = this.spr_u203C_.spr_u2031_;
         rectangle = new Rectangle(
            (int)Math.round(-affinetransform.getTranslateX() / affinetransform.getScaleX()),
            (int)Math.round(-affinetransform.getTranslateY() / affinetransform.getScaleY()),
            (int)Math.round(rectangle1.width / affinetransform.getScaleX()),
            (int)Math.round(rectangle1.height / affinetransform.getScaleY())
         );
      } else {
         sprplfa = this;
         rectangle1 = this.spr_u203C_.spr_u2031_;
         rectangle = this.spr_u203C_.spr_u2031_;
      }

      sprplfa.spr_u250E__u2021__uFEFF__u2014_/* $VF was: spr┎‡﻿— */(rectangle);
      this.spr_u2122__u2020__uFEFF__u2014_/* $VF was: spr™†﻿— */(rectangle1);
   }

   @Override
   public void spr_u2500__u2020__uFEFF__u2014_/* $VF was: spr─†﻿— */(sprzyfa sprzyfa, int i) {
      this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new sprblfa(sprzyfa));
   }

   @Override
   public void spr_u222D__u2013_/* $VF was: spr∭– */(int i) {
      this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new sprosfa((short)i));
   }

   @Override
   public void spr_u2515__u2021__uFEFF__u2014_/* $VF was: spr┕‡﻿— */(int[] aint) {
      int[] aint1 = aint;

      int i;
      for (int j = i = 0; j < this.spr_u00B6_.size(); j = i) {
         Object object = this.spr_u00B6_.get(i);
         i++;
         ((sprpofa)object).spr_u232B__u201D__uFEFF__u2014_/* $VF was: spr⌫”﻿— */(aint1);
      }
   }

   @Override
   public void spr_u253A__u2020__uFEFF__u2014_/* $VF was: spr┺†﻿— */(sprfnfa sprfnfa, int i) {
      this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new sprvrfa(sprfnfa));
   }

   @Override
   public void spr_u244A__u2021__uFEFF__u2014_/* $VF was: spr⑊‡﻿— */(int i, int j) {
      this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new sprbsfa(i, j));
   }

   @Override
   public void spr_u2527__u2021__uFEFF__u2014_/* $VF was: spr┧‡﻿— */(int i, int j) {
      this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new sprmmfa(i, j));
   }

   @Override
   public void spr_u2554__u2021__uFEFF__u2014_/* $VF was: spr╔‡﻿— */(sprzwfa sprzwfa, int i) {
      this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new sprsrfa(sprzwfa));
   }

   @Override
   public void spr_u2339__u2021__uFEFF__u2014_/* $VF was: spr⌹‡﻿— */(int i, int j) {
      this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new spryufa(i, j));
   }

   @Override
   public void spr_u251B__u2021__uFEFF__u2014_/* $VF was: spr┛‡﻿— */(int i, int j) {
      this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new sprqkfa(i, j));
   }

   @Override
   public void spr_u2509__u2021__uFEFF__u2014_/* $VF was: spr┉‡﻿— */(String s, Point point, FontRenderContext fontrendercontext) {
      this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new sprkufa(new sprrlfa(s, this.spr_u2031_, point)));
   }

   @Override
   public void spr_u2545__u2515_(int arg0) {
      com.spire.presentation.packages.sprwcga recoveredValue0 = ((com.spire.presentation.packages.sprplfa)(this)).spr_u215E__u2021__uFEFF__u2014_((int)(arg0));
      com.spire.presentation.packages.sprwcga recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = ((com.spire.presentation.packages.sprwcga)(recoveredValue0)).spr_u2031_;
      boolean recoveredValue3 = (recoveredValue2 instanceof com.spire.presentation.packages.sprzwfa);
      if ((recoveredValue3 ? 1 : 0) == 0) {
         java.lang.Object recoveredValue4 = ((com.spire.presentation.packages.sprwcga)(recoveredValue1)).spr_u2031_;
         boolean recoveredValue5 = (recoveredValue4 instanceof com.spire.presentation.packages.spreufa);
         if ((recoveredValue5 ? 1 : 0) == 0) {
            java.lang.Object recoveredValue6 = ((com.spire.presentation.packages.sprwcga)(recoveredValue1)).spr_u2031_;
            boolean recoveredValue7 = (recoveredValue6 instanceof com.spire.presentation.packages.sprfnfa);
            if ((recoveredValue7 ? 1 : 0) == 0) {
               java.lang.Object recoveredValue8 = ((com.spire.presentation.packages.sprwcga)(recoveredValue1)).spr_u2031_;
               boolean recoveredValue9 = (recoveredValue8 instanceof com.spire.presentation.packages.sprzyfa);
               if ((recoveredValue9 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.spreqfa recoveredValue11 = new com.spire.presentation.packages.spreqfa((int)(arg0));
                  this.spr_u251A__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprpofa)(recoveredValue11));
                  return;
               } else {
                  ((com.spire.presentation.packages.sprutfa)(this)).spr_u00B6_ = arg0;
                  com.spire.presentation.packages.spreqfa recoveredValue13 = new com.spire.presentation.packages.spreqfa((int)(arg0));
                  this.spr_u251A__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprpofa)(recoveredValue13));
                  return;
               }
            } else {
               ((com.spire.presentation.packages.sprutfa)(this)).spr_u201D_ = arg0;
               com.spire.presentation.packages.spreqfa recoveredValue15 = new com.spire.presentation.packages.spreqfa((int)(arg0));
               this.spr_u251A__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprpofa)(recoveredValue15));
               return;
            }
         } else {
            ((com.spire.presentation.packages.sprutfa)(this)).spr_u2018_ = arg0;
            com.spire.presentation.packages.spreqfa recoveredValue17 = new com.spire.presentation.packages.spreqfa((int)(arg0));
            this.spr_u251A__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprpofa)(recoveredValue17));
            return;
         }
      } else {
         ((com.spire.presentation.packages.sprutfa)(this)).spr_u2018_ = arg0;
         com.spire.presentation.packages.spreqfa recoveredValue19 = new com.spire.presentation.packages.spreqfa((int)(arg0));
         this.spr_u251A__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprpofa)(recoveredValue19));
         return;
      }
   }

   public com.spire.presentation.packages.spriqfa spr_u251A__u222D_() {
      com.spire.presentation.packages.spriqfa recoveredValue10 = new com.spire.presentation.packages.spriqfa((com.spire.presentation.packages.sprwtfa)((this.spr_u203C_)), (com.spire.presentation.packages.sprqufa)((this.spr_u2018_)), (com.spire.presentation.packages.sprpofa[])(((com.spire.presentation.packages.sprpofa[])(((com.spire.presentation.packages.sprpofa[])((((java.util.ArrayList)((this.spr_u00B6_))).toArray((java.lang.Object[])((new com.spire.presentation.packages.sprpofa[(((java.util.ArrayList)((this.spr_u00B6_))).size())]))))))))));
      return (com.spire.presentation.packages.spriqfa)(recoveredValue10);
   }

   @Override
   public int spr_u258C__u2021__uFEFF__u2014_/* $VF was: spr▌‡﻿— */() {
      return this.spr_u00B6_.size();
   }

   @Override
   public void spr_u2532__u2021__uFEFF__u2014_/* $VF was: spr┲‡﻿— */(int i) {
      this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new sprhrfa((short)i));
   }

   @Override
   public void spr_u2447__u2020__uFEFF__u2014_/* $VF was: spr⑇†﻿— */(int i, int j) {
   }

   @Override
   public void spr_u2243__u00AC_() {
      com.spire.presentation.packages.sprfnfa recoveredValue0 = com.spire.presentation.packages.sprfnfa.spr_u201D_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprplfa)(this)).spr_u253D__u2021__uFEFF__u2014_((java.lang.Object)(recoveredValue0));
      int recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.spreqfa recoveredValue4 = new com.spire.presentation.packages.spreqfa((int)(recoveredValue2));
      this.spr_u251A__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprpofa)(recoveredValue4));
      java.awt.Shape recoveredValue5 = ((com.spire.presentation.packages.sprplfa)(this)).spr_u201D_;
      java.awt.Point[][] recoveredValue6 = com.spire.presentation.packages.sprplfa.spr_u2584__u2021__uFEFF__u2014_((java.awt.Shape)(recoveredValue5));
      ((com.spire.presentation.packages.sprplfa)(this)).spr_u253C__u2020__uFEFF__u2014_((java.awt.Point[][])(recoveredValue6));
      com.spire.presentation.packages.spreqfa recoveredValue9 = new com.spire.presentation.packages.spreqfa((int)((((com.spire.presentation.packages.sprutfa)(this)).spr_u201D_)));
      this.spr_u251A__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprpofa)(recoveredValue9));
      ((com.spire.presentation.packages.sprplfa)(this)).spr_u2449__u2020__uFEFF__u2014_((int)(recoveredValue2));
      return;
   }

   @Override
   public void spr_u00A9__u2020__uFEFF__u2014_/* $VF was: spr©†﻿— */(sprqlfa sprqlfa, int i) {
      int j = this.spr_u253D__u2021__uFEFF__u2014_/* $VF was: spr┽‡﻿— */(sprqlfa);
      this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new spruvfa(j, i));
      this.spr_u2449__u2020__uFEFF__u2014_/* $VF was: spr⑉†﻿— */(j);
   }

   @Override
   public void spr_u2508__u2020__uFEFF__u2014_(java.awt.Rectangle arg0, int arg1) {
      com.spire.presentation.packages.spreqfa recoveredValue1 = new com.spire.presentation.packages.spreqfa((int)(arg1));
      this.spr_u251A__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprpofa)(recoveredValue1));
      com.spire.presentation.packages.sprfnfa recoveredValue2 = com.spire.presentation.packages.sprfnfa.spr_u201D_;
      int recoveredValue3 = ((com.spire.presentation.packages.sprplfa)(this)).spr_u253D__u2021__uFEFF__u2014_((java.lang.Object)(recoveredValue2));
      int recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.spreqfa recoveredValue6 = new com.spire.presentation.packages.spreqfa((int)(recoveredValue4));
      this.spr_u251A__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprpofa)(recoveredValue6));
      com.spire.presentation.packages.sprttfa recoveredValue8 = new com.spire.presentation.packages.sprttfa((java.awt.Rectangle)(arg0));
      this.spr_u251A__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprpofa)(recoveredValue8));
      int recoveredValue9 = ((com.spire.presentation.packages.sprutfa)(this)).spr_u201D_;
      if (recoveredValue9 <= 0) {
         ((com.spire.presentation.packages.sprplfa)(this)).spr_u2449__u2020__uFEFF__u2014_((int)(recoveredValue4));
         int recoveredValue10 = ((com.spire.presentation.packages.sprutfa)(this)).spr_u2018_;
         if (recoveredValue10 <= 0) {
            ((com.spire.presentation.packages.sprplfa)(this)).spr_u2449__u2020__uFEFF__u2014_((int)(arg1));
            return;
         } else {
            com.spire.presentation.packages.spreqfa recoveredValue13 = new com.spire.presentation.packages.spreqfa((int)((((com.spire.presentation.packages.sprutfa)(this)).spr_u2018_)));
            this.spr_u251A__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprpofa)(recoveredValue13));
            ((com.spire.presentation.packages.sprplfa)(this)).spr_u2449__u2020__uFEFF__u2014_((int)(arg1));
            return;
         }
      } else {
         com.spire.presentation.packages.spreqfa recoveredValue16 = new com.spire.presentation.packages.spreqfa((int)((((com.spire.presentation.packages.sprutfa)(this)).spr_u201D_)));
         this.spr_u251A__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprpofa)(recoveredValue16));
         ((com.spire.presentation.packages.sprplfa)(this)).spr_u2449__u2020__uFEFF__u2014_((int)(recoveredValue4));
         int recoveredValue17 = ((com.spire.presentation.packages.sprutfa)(this)).spr_u2018_;
         if (recoveredValue17 <= 0) {
            ((com.spire.presentation.packages.sprplfa)(this)).spr_u2449__u2020__uFEFF__u2014_((int)(arg1));
            return;
         } else {
            com.spire.presentation.packages.spreqfa recoveredValue20 = new com.spire.presentation.packages.spreqfa((int)((((com.spire.presentation.packages.sprutfa)(this)).spr_u2018_)));
            this.spr_u251A__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprpofa)(recoveredValue20));
            ((com.spire.presentation.packages.sprplfa)(this)).spr_u2449__u2020__uFEFF__u2014_((int)(arg1));
            return;
         }
      }
   }

   @Override
   public void spr_u2506__u2021__uFEFF__u2014_/* $VF was: spr┆‡﻿— */(Point[][] apoint) {
      int i;
      for (int j = i = 0; j < apoint.length; j = i) {
         this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new sprsvfa(apoint[i++]));
      }
   }

   @Override
   public void spr_u258C__u2513_/* $VF was: spr▌┓ */() {
      this.spr_u251A__u2020__uFEFF__u2014_/* $VF was: spr┚†﻿— */(new sprxkfa());
      this.spr_u2018_.spr_u201C_ = (short)(this.spr_u2019_.size() + 1);
      super.spr_u258C__u2513_/* $VF was: spr▌┓ */();
   }

   private void spr_u251A__u2020__uFEFF__u2014_(sprpofa value) {
      this.spr_u00B6_.add(value);
   }

   private java.awt.Point[][] spr_u25A8__u2021__uFEFF__u2014_(java.awt.Shape arg0) {
      java.util.ArrayList recoveredValue1 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue2 = recoveredValue1;
      java.util.ArrayList recoveredValue4 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue5 = recoveredValue4;
      java.awt.geom.PathIterator recoveredValue6 = ((java.awt.Shape)(arg0)).getPathIterator((java.awt.geom.AffineTransform)(null), (double)(4.0D));
      java.awt.geom.PathIterator recoveredValue7 = recoveredValue6;
      java.awt.geom.PathIterator recoveredValue8 = (java.awt.geom.PathIterator)(recoveredValue6);
      looprecoveredValue9: while (true) {
         boolean recoveredValue10 = ((java.awt.geom.PathIterator)(recoveredValue8)).isDone();
         if ((recoveredValue10 ? 1 : 0) != 0) {
            int recoveredValue11 = ((java.util.ArrayList)(recoveredValue5)).size();
            if (recoveredValue11 <= 1) {
               int recoveredValue12 = ((java.util.ArrayList)(recoveredValue2)).size();
               java.awt.Point[][] recoveredValue13 = new java.awt.Point[recoveredValue12][];
               java.lang.Object[] recoveredValue14 = ((java.util.ArrayList)(recoveredValue2)).toArray((java.lang.Object[])(recoveredValue13));
               java.awt.Point[][] recoveredValue15 = (java.awt.Point[][])((java.lang.Object)(recoveredValue14));
               java.awt.Point[][] recoveredValue16 = (java.awt.Point[][])((java.lang.Object)(recoveredValue15));
               return (java.awt.Point[][])(recoveredValue16);
            } else {
               int recoveredValue17 = ((java.util.ArrayList)(recoveredValue5)).size();
               java.awt.Point[] recoveredValue18 = new java.awt.Point[recoveredValue17];
               java.lang.Object[] recoveredValue19 = ((java.util.ArrayList)(recoveredValue5)).toArray((java.lang.Object[])(recoveredValue18));
               boolean recoveredValue20 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue19));
               int recoveredValue21 = ((java.util.ArrayList)(recoveredValue2)).size();
               java.awt.Point[][] recoveredValue22 = new java.awt.Point[recoveredValue21][];
               java.lang.Object[] recoveredValue23 = ((java.util.ArrayList)(recoveredValue2)).toArray((java.lang.Object[])(recoveredValue22));
               java.awt.Point[][] recoveredValue24 = (java.awt.Point[][])((java.lang.Object)(recoveredValue23));
               java.awt.Point[][] recoveredValue25 = (java.awt.Point[][])((java.lang.Object)(recoveredValue24));
               return (java.awt.Point[][])(recoveredValue25);
            }
         } else {
            float[] recoveredValue26 = new float[6];
            float[] recoveredValue27 = recoveredValue26;
            int recoveredValue28 = ((java.awt.geom.PathIterator)(recoveredValue7)).currentSegment((float[])(recoveredValue27));
            switch (recoveredValue28) {
               case 0: {
               java.util.ArrayList recoveredValue29 = (java.util.ArrayList)(recoveredValue5);
               looprecoveredValue30: while (true) {
                  if (0 != 0) {
                     java.util.ArrayList recoveredValue31 = (java.util.ArrayList)(recoveredValue29);
                     recoveredValue29 = recoveredValue31;
                     continue looprecoveredValue30;
                  } else {
                     int recoveredValue32 = ((java.util.ArrayList)(recoveredValue29)).size();
                     if (recoveredValue32 <= 1) {
                        java.awt.Point recoveredValue38 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue27[0]))))), (int)((java.lang.Math.round((float)((recoveredValue27[1]))))));
                        boolean recoveredValue39 = ((java.util.ArrayList)(recoveredValue5)).add((java.lang.Object)(recoveredValue38));
                        ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                        java.awt.geom.PathIterator recoveredValue40 = (java.awt.geom.PathIterator)(recoveredValue7);
                        recoveredValue8 = recoveredValue40;
                        continue looprecoveredValue9;
                     } else {
                        int recoveredValue41 = ((java.util.ArrayList)(recoveredValue5)).size();
                        java.awt.Point[] recoveredValue42 = new java.awt.Point[recoveredValue41];
                        java.lang.Object[] recoveredValue43 = ((java.util.ArrayList)(recoveredValue5)).toArray((java.lang.Object[])(recoveredValue42));
                        boolean recoveredValue44 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue43));
                        ((java.util.ArrayList)(recoveredValue5)).clear();
                        java.awt.Point recoveredValue50 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue27[0]))))), (int)((java.lang.Math.round((float)((recoveredValue27[1]))))));
                        boolean recoveredValue51 = ((java.util.ArrayList)(recoveredValue5)).add((java.lang.Object)(recoveredValue50));
                        ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                        java.awt.geom.PathIterator recoveredValue52 = (java.awt.geom.PathIterator)(recoveredValue7);
                        recoveredValue8 = recoveredValue52;
                        continue looprecoveredValue9;
                     }
                  }
               }
               }
               case 1: {
               java.awt.Point recoveredValue58 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue27[0]))))), (int)((java.lang.Math.round((float)((recoveredValue27[1]))))));
               boolean recoveredValue59 = ((java.util.ArrayList)(recoveredValue5)).add((java.lang.Object)(recoveredValue58));
               ((java.awt.geom.PathIterator)(recoveredValue7)).next();
               java.awt.geom.PathIterator recoveredValue60 = (java.awt.geom.PathIterator)(recoveredValue7);
               recoveredValue8 = recoveredValue60;
               continue looprecoveredValue9;
               }
               case 2: case 3: default: {
               ((java.awt.geom.PathIterator)(recoveredValue7)).next();
               java.awt.geom.PathIterator recoveredValue61 = (java.awt.geom.PathIterator)(recoveredValue7);
               recoveredValue8 = recoveredValue61;
               continue looprecoveredValue9;
               }
               case 4: {
               int recoveredValue62 = ((java.util.ArrayList)(recoveredValue5)).size();
               if (recoveredValue62 <= 1) {
                  ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                  java.awt.geom.PathIterator recoveredValue63 = (java.awt.geom.PathIterator)(recoveredValue7);
                  recoveredValue8 = recoveredValue63;
                  continue looprecoveredValue9;
               } else {
                  java.lang.Object recoveredValue64 = ((java.util.ArrayList)(recoveredValue5)).get((int)(0));
                  int recoveredValue65 = ((java.util.ArrayList)(recoveredValue5)).size();
                  int recoveredValue66 = (recoveredValue65 - 1);
                  java.lang.Object recoveredValue67 = ((java.util.ArrayList)(recoveredValue5)).get((int)(recoveredValue66));
                  boolean recoveredValue68 = ((java.lang.Object)(recoveredValue64)).equals((java.lang.Object)(recoveredValue67));
                  if ((recoveredValue68 ? 1 : 0) != 0) {
                     ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                     java.awt.geom.PathIterator recoveredValue69 = (java.awt.geom.PathIterator)(recoveredValue7);
                     recoveredValue8 = recoveredValue69;
                     continue looprecoveredValue9;
                  } else {
                     java.lang.Object recoveredValue70 = ((java.util.ArrayList)(recoveredValue5)).get((int)(0));
                     boolean recoveredValue71 = ((java.util.ArrayList)(recoveredValue5)).add((java.lang.Object)(recoveredValue70));
                     ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                     java.awt.geom.PathIterator recoveredValue72 = (java.awt.geom.PathIterator)(recoveredValue7);
                     recoveredValue8 = recoveredValue72;
                     continue looprecoveredValue9;
                  }
               }
               }
            }
         }
      }
   }

   private static java.awt.Point[][] spr_u2584__u2021__uFEFF__u2014_(java.awt.Shape arg0) {
      java.util.ArrayList recoveredValue1 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue2 = recoveredValue1;
      java.util.ArrayList recoveredValue4 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue5 = recoveredValue4;
      java.awt.geom.PathIterator recoveredValue6 = ((java.awt.Shape)(arg0)).getPathIterator((java.awt.geom.AffineTransform)(null), (double)(1.0D));
      java.awt.geom.PathIterator recoveredValue7 = recoveredValue6;
      java.awt.geom.PathIterator recoveredValue8 = (java.awt.geom.PathIterator)(recoveredValue6);
      looprecoveredValue9: while (true) {
         boolean recoveredValue10 = ((java.awt.geom.PathIterator)(recoveredValue8)).isDone();
         if ((recoveredValue10 ? 1 : 0) != 0) {
            int recoveredValue11 = ((java.util.ArrayList)(recoveredValue5)).size();
            if (recoveredValue11 <= 2) {
               int recoveredValue12 = ((java.util.ArrayList)(recoveredValue2)).size();
               java.awt.Point[][] recoveredValue13 = new java.awt.Point[recoveredValue12][];
               java.lang.Object[] recoveredValue14 = ((java.util.ArrayList)(recoveredValue2)).toArray((java.lang.Object[])(recoveredValue13));
               java.awt.Point[][] recoveredValue15 = (java.awt.Point[][])((java.lang.Object)(recoveredValue14));
               java.awt.Point[][] recoveredValue16 = (java.awt.Point[][])((java.lang.Object)(recoveredValue15));
               return (java.awt.Point[][])(recoveredValue16);
            } else {
               java.lang.Object recoveredValue17 = ((java.util.ArrayList)(recoveredValue5)).get((int)(0));
               int recoveredValue18 = ((java.util.ArrayList)(recoveredValue5)).size();
               int recoveredValue19 = (recoveredValue18 - 1);
               java.lang.Object recoveredValue20 = ((java.util.ArrayList)(recoveredValue5)).get((int)(recoveredValue19));
               boolean recoveredValue21 = ((java.lang.Object)(recoveredValue17)).equals((java.lang.Object)(recoveredValue20));
               if ((recoveredValue21 ? 1 : 0) == 0) {
                  int recoveredValue22 = ((java.util.ArrayList)(recoveredValue2)).size();
                  java.awt.Point[][] recoveredValue23 = new java.awt.Point[recoveredValue22][];
                  java.lang.Object[] recoveredValue24 = ((java.util.ArrayList)(recoveredValue2)).toArray((java.lang.Object[])(recoveredValue23));
                  java.awt.Point[][] recoveredValue25 = (java.awt.Point[][])((java.lang.Object)(recoveredValue24));
                  java.awt.Point[][] recoveredValue26 = (java.awt.Point[][])((java.lang.Object)(recoveredValue25));
                  return (java.awt.Point[][])(recoveredValue26);
               } else {
                  int recoveredValue27 = ((java.util.ArrayList)(recoveredValue5)).size();
                  int recoveredValue28 = (recoveredValue27 - 1);
                  java.lang.Object recoveredValue29 = ((java.util.ArrayList)(recoveredValue5)).remove((int)(recoveredValue28));
                  int recoveredValue30 = ((java.util.ArrayList)(recoveredValue5)).size();
                  java.awt.Point[] recoveredValue31 = new java.awt.Point[recoveredValue30];
                  java.lang.Object[] recoveredValue32 = ((java.util.ArrayList)(recoveredValue5)).toArray((java.lang.Object[])(recoveredValue31));
                  boolean recoveredValue33 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue32));
                  int recoveredValue34 = ((java.util.ArrayList)(recoveredValue2)).size();
                  java.awt.Point[][] recoveredValue35 = new java.awt.Point[recoveredValue34][];
                  java.lang.Object[] recoveredValue36 = ((java.util.ArrayList)(recoveredValue2)).toArray((java.lang.Object[])(recoveredValue35));
                  java.awt.Point[][] recoveredValue37 = (java.awt.Point[][])((java.lang.Object)(recoveredValue36));
                  java.awt.Point[][] recoveredValue38 = (java.awt.Point[][])((java.lang.Object)(recoveredValue37));
                  return (java.awt.Point[][])(recoveredValue38);
               }
            }
         } else {
            float[] recoveredValue39 = new float[6];
            float[] recoveredValue40 = recoveredValue39;
            int recoveredValue41 = ((java.awt.geom.PathIterator)(recoveredValue7)).currentSegment((float[])(recoveredValue40));
            switch (recoveredValue41) {
               case 0: {
               java.util.ArrayList recoveredValue42 = (java.util.ArrayList)(recoveredValue5);
               looprecoveredValue43: while (true) {
                  if (0 != 0) {
                     java.util.ArrayList recoveredValue44 = (java.util.ArrayList)(recoveredValue42);
                     recoveredValue42 = recoveredValue44;
                     continue looprecoveredValue43;
                  } else {
                     int recoveredValue45 = ((java.util.ArrayList)(recoveredValue42)).size();
                     if (recoveredValue45 <= 2) {
                        ((java.util.ArrayList)(recoveredValue5)).clear();
                        java.awt.Point recoveredValue51 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue40[0]))))), (int)((java.lang.Math.round((float)((recoveredValue40[1]))))));
                        boolean recoveredValue52 = ((java.util.ArrayList)(recoveredValue5)).add((java.lang.Object)(recoveredValue51));
                        ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                        java.awt.geom.PathIterator recoveredValue53 = (java.awt.geom.PathIterator)(recoveredValue7);
                        recoveredValue8 = recoveredValue53;
                        continue looprecoveredValue9;
                     } else {
                        java.lang.Object recoveredValue54 = ((java.util.ArrayList)(recoveredValue5)).get((int)(0));
                        int recoveredValue55 = ((java.util.ArrayList)(recoveredValue5)).size();
                        int recoveredValue56 = (recoveredValue55 - 1);
                        java.lang.Object recoveredValue57 = ((java.util.ArrayList)(recoveredValue5)).get((int)(recoveredValue56));
                        boolean recoveredValue58 = ((java.lang.Object)(recoveredValue54)).equals((java.lang.Object)(recoveredValue57));
                        if ((recoveredValue58 ? 1 : 0) == 0) {
                           ((java.util.ArrayList)(recoveredValue5)).clear();
                           java.awt.Point recoveredValue64 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue40[0]))))), (int)((java.lang.Math.round((float)((recoveredValue40[1]))))));
                           boolean recoveredValue65 = ((java.util.ArrayList)(recoveredValue5)).add((java.lang.Object)(recoveredValue64));
                           ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                           java.awt.geom.PathIterator recoveredValue66 = (java.awt.geom.PathIterator)(recoveredValue7);
                           recoveredValue8 = recoveredValue66;
                           continue looprecoveredValue9;
                        } else {
                           int recoveredValue67 = ((java.util.ArrayList)(recoveredValue5)).size();
                           int recoveredValue68 = (recoveredValue67 - 1);
                           java.lang.Object recoveredValue69 = ((java.util.ArrayList)(recoveredValue5)).remove((int)(recoveredValue68));
                           int recoveredValue70 = ((java.util.ArrayList)(recoveredValue5)).size();
                           java.awt.Point[] recoveredValue71 = new java.awt.Point[recoveredValue70];
                           java.lang.Object[] recoveredValue72 = ((java.util.ArrayList)(recoveredValue5)).toArray((java.lang.Object[])(recoveredValue71));
                           boolean recoveredValue73 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue72));
                           ((java.util.ArrayList)(recoveredValue5)).clear();
                           java.awt.Point recoveredValue79 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue40[0]))))), (int)((java.lang.Math.round((float)((recoveredValue40[1]))))));
                           boolean recoveredValue80 = ((java.util.ArrayList)(recoveredValue5)).add((java.lang.Object)(recoveredValue79));
                           ((java.awt.geom.PathIterator)(recoveredValue7)).next();
                           java.awt.geom.PathIterator recoveredValue81 = (java.awt.geom.PathIterator)(recoveredValue7);
                           recoveredValue8 = recoveredValue81;
                           continue looprecoveredValue9;
                        }
                     }
                  }
               }
               }
               case 1: {
               java.awt.Point recoveredValue87 = new java.awt.Point((int)((java.lang.Math.round((float)((recoveredValue40[0]))))), (int)((java.lang.Math.round((float)((recoveredValue40[1]))))));
               boolean recoveredValue88 = ((java.util.ArrayList)(recoveredValue5)).add((java.lang.Object)(recoveredValue87));
               ((java.awt.geom.PathIterator)(recoveredValue7)).next();
               java.awt.geom.PathIterator recoveredValue89 = (java.awt.geom.PathIterator)(recoveredValue7);
               recoveredValue8 = recoveredValue89;
               continue looprecoveredValue9;
               }
               case 2: case 3: default: {
               ((java.awt.geom.PathIterator)(recoveredValue7)).next();
               java.awt.geom.PathIterator recoveredValue90 = (java.awt.geom.PathIterator)(recoveredValue7);
               recoveredValue8 = recoveredValue90;
               continue looprecoveredValue9;
               }
               case 4: {
               int recoveredValue91 = ((java.util.ArrayList)(recoveredValue5)).size();
               java.awt.Point[] recoveredValue92 = new java.awt.Point[recoveredValue91];
               java.lang.Object[] recoveredValue93 = ((java.util.ArrayList)(recoveredValue5)).toArray((java.lang.Object[])(recoveredValue92));
               boolean recoveredValue94 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue93));
               ((java.util.ArrayList)(recoveredValue5)).clear();
               ((java.awt.geom.PathIterator)(recoveredValue7)).next();
               java.awt.geom.PathIterator recoveredValue95 = (java.awt.geom.PathIterator)(recoveredValue7);
               recoveredValue8 = recoveredValue95;
               continue looprecoveredValue9;
               }
            }
         }
      }
   }

   private static com.spire.presentation.packages.sprqlfa spr_u2508__u2021__uFEFF__u2014_(java.awt.Shape arg0) {
      java.util.ArrayList recoveredValue1 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue2 = recoveredValue1;
      java.util.TreeSet recoveredValue4 = new java.util.TreeSet();
      java.util.TreeSet recoveredValue5 = recoveredValue4;
      java.util.TreeSet recoveredValue7 = new java.util.TreeSet();
      java.util.TreeSet recoveredValue8 = recoveredValue7;
      java.awt.Rectangle recoveredValue9 = ((java.awt.Shape)(arg0)).getBounds();
      java.awt.Rectangle recoveredValue10 = recoveredValue9;
      int recoveredValue11 = ((java.awt.Rectangle)(recoveredValue10)).width;
      int recoveredValue12 = java.lang.Math.min((int)(256), (int)(recoveredValue11));
      int recoveredValue13 = recoveredValue12;
      int recoveredValue14 = ((java.awt.Rectangle)(recoveredValue10)).height;
      int recoveredValue15 = java.lang.Math.min((int)(256), (int)(recoveredValue14));
      int recoveredValue16 = recoveredValue15;
      if (recoveredValue13 == 0) {
         com.spire.presentation.packages.sprqlfa recoveredValue20 = new com.spire.presentation.packages.sprqlfa((java.awt.Rectangle)((new java.awt.Rectangle((int)(0), (int)(0), (int)(0), (int)(0)))));
         return (com.spire.presentation.packages.sprqlfa)(recoveredValue20);
      } else {
         if (!(recoveredValue16 != 0)) {
            com.spire.presentation.packages.sprqlfa recoveredValue24 = new com.spire.presentation.packages.sprqlfa((java.awt.Rectangle)((new java.awt.Rectangle((int)(0), (int)(0), (int)(0), (int)(0)))));
            return (com.spire.presentation.packages.sprqlfa)(recoveredValue24);
         }
         int recoveredValue25 = ((java.awt.Rectangle)(recoveredValue10)).y;
         int recoveredValue26 = recoveredValue25;
         int recoveredValue27 = 0;
         int recoveredValue28 = 0;
         int recoveredValue29 = 1;
         int recoveredValue30 = (int)(recoveredValue26);
         int recoveredValue31 = (int)(recoveredValue29);
         int recoveredValue32 = (int)(1);
         looprecoveredValue33: while (true) {
            if (recoveredValue32 > recoveredValue16) {
               com.spire.presentation.packages.sprqlfa recoveredValue40 = new com.spire.presentation.packages.sprqlfa((java.awt.Rectangle[])(((java.awt.Rectangle[])((java.lang.Object)(((java.awt.Rectangle[])((java.lang.Object)((((java.util.ArrayList)(recoveredValue2)).toArray((java.lang.Object[])((new java.awt.Rectangle[(((java.util.ArrayList)(recoveredValue2)).size())]))))))))))));
               return (com.spire.presentation.packages.sprqlfa)(recoveredValue40);
            } else {
               int recoveredValue41 = ((java.awt.Rectangle)(recoveredValue10)).y;
               long recoveredValue42 = (long)(recoveredValue41);
               int recoveredValue43 = ((java.awt.Rectangle)(recoveredValue10)).height;
               long recoveredValue44 = (long)(recoveredValue43);
               long recoveredValue45 = (long)(recoveredValue31);
               long recoveredValue46 = (recoveredValue44 * recoveredValue45);
               long recoveredValue47 = (long)(recoveredValue16);
               long recoveredValue48 = (recoveredValue46 / recoveredValue47);
               long recoveredValue49 = (recoveredValue42 + recoveredValue48);
               int recoveredValue50 = (int)(recoveredValue49);
               int recoveredValue51 = recoveredValue50;
               int recoveredValue52 = ((java.awt.Rectangle)(recoveredValue10)).x;
               int recoveredValue53 = recoveredValue52;
               int recoveredValue54 = -2147483648;
               float recoveredValue55 = (float)(recoveredValue30);
               float recoveredValue56 = (float)(recoveredValue51);
               float recoveredValue57 = (recoveredValue55 + recoveredValue56);
               float recoveredValue58 = (recoveredValue57 / 2.0F);
               float recoveredValue59 = recoveredValue58;
               int recoveredValue60 = 1;
               int recoveredValue61 = (int)(recoveredValue53);
               int recoveredValue62 = (int)(recoveredValue54);
               int recoveredValue63 = (int)(recoveredValue60);
               int recoveredValue64 = (int)(1);
               looprecoveredValue65: while (true) {
                  if (recoveredValue64 > recoveredValue13) {
                     joinrecoveredValue66: {
               if (recoveredValue62 == -2147483648) {
                        
                        break joinrecoveredValue66;
                     } else {
                        java.awt.Rectangle recoveredValue74 = new java.awt.Rectangle((int)(recoveredValue62), (int)(recoveredValue30), (int)((((((((java.awt.Rectangle)(recoveredValue10)).x) + (((java.awt.Rectangle)(recoveredValue10)).width))) - recoveredValue62))), (int)(((recoveredValue51 - recoveredValue30))));
                        boolean recoveredValue75 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue74));
                        
                        break joinrecoveredValue66;
                     }
                     }
                     if (recoveredValue27 >= recoveredValue28) {
                        int recoveredValue77 = recoveredValue31 + (1);
                        int recoveredValue78 = recoveredValue51;
                        int recoveredValue79 = (int)(recoveredValue78);
                        int recoveredValue80 = (int)(recoveredValue77);
                        int recoveredValue81 = (int)(recoveredValue77);
                        recoveredValue30 = recoveredValue79;
                        recoveredValue31 = recoveredValue80;
                        recoveredValue32 = recoveredValue81;
                        continue looprecoveredValue33;
                     } else {
                        int recoveredValue82 = (recoveredValue28 - recoveredValue27);
                        int recoveredValue83 = ((java.util.ArrayList)(recoveredValue2)).size();
                        int recoveredValue84 = (recoveredValue83 - recoveredValue28);
                        if (recoveredValue82 != recoveredValue84) {
                           int recoveredValue85 = recoveredValue31 + (1);
                           int recoveredValue86 = recoveredValue51;
                           int recoveredValue87 = (int)(recoveredValue86);
                           int recoveredValue88 = (int)(recoveredValue85);
                           int recoveredValue89 = (int)(recoveredValue85);
                           recoveredValue30 = recoveredValue87;
                           recoveredValue31 = recoveredValue88;
                           recoveredValue32 = recoveredValue89;
                           continue looprecoveredValue33;
                        } else {
                           int recoveredValue90 = (recoveredValue28 - recoveredValue27);
                           int recoveredValue91 = recoveredValue90;
                           int recoveredValue92 = 0;
                           int recoveredValue93 = 0;
                           int recoveredValue94 = (int)(recoveredValue92);
                           int recoveredValue95 = (int)(recoveredValue93);
                           int recoveredValue96 = (int)(0);
                           looprecoveredValue97: while (true) {
                              if (recoveredValue96 >= recoveredValue91) {
                                 if (recoveredValue94 != 0) {
                                    int recoveredValue98 = recoveredValue31 + (1);
                                    int recoveredValue99 = recoveredValue51;
                                    int recoveredValue100 = (int)(recoveredValue99);
                                    int recoveredValue101 = (int)(recoveredValue98);
                                    int recoveredValue102 = (int)(recoveredValue98);
                                    recoveredValue30 = recoveredValue100;
                                    recoveredValue31 = recoveredValue101;
                                    recoveredValue32 = recoveredValue102;
                                    continue looprecoveredValue33;
                                 } else {
                                    int recoveredValue103 = (int)(recoveredValue28);
                                    looprecoveredValue104: while (true) {
                                       int recoveredValue105 = ((java.util.ArrayList)(recoveredValue2)).size();
                                       if (recoveredValue103 >= recoveredValue105) {
                                          int recoveredValue106 = recoveredValue27;
                                          int recoveredValue107 = (int)(recoveredValue106);
                                          int recoveredValue108 = (int)(recoveredValue27);
                                          looprecoveredValue109: while (true) {
                                             if (recoveredValue108 >= recoveredValue28) {
                                                int recoveredValue110 = recoveredValue31 + (1);
                                                int recoveredValue111 = recoveredValue51;
                                                int recoveredValue112 = (int)(recoveredValue111);
                                                int recoveredValue113 = (int)(recoveredValue110);
                                                int recoveredValue114 = (int)(recoveredValue110);
                                                recoveredValue30 = recoveredValue112;
                                                recoveredValue31 = recoveredValue113;
                                                recoveredValue32 = recoveredValue114;
                                                continue looprecoveredValue33;
                                             } else {
                                                java.lang.Object recoveredValue115 = ((java.util.ArrayList)(recoveredValue2)).get((int)(recoveredValue107));
                                                java.awt.Rectangle recoveredValue116 = (java.awt.Rectangle)((java.lang.Object)(recoveredValue115));
                                                java.awt.Rectangle recoveredValue117 = recoveredValue116;
                                                int recoveredValue118 = recoveredValue107 + (1);
                                                int recoveredValue119 = ((java.awt.Rectangle)(recoveredValue117)).y;
                                                int recoveredValue120 = (recoveredValue51 - recoveredValue119);
                                                ((java.awt.Rectangle)(recoveredValue117)).height = recoveredValue120;
                                                int recoveredValue121 = (int)(recoveredValue118);
                                                int recoveredValue122 = (int)(recoveredValue118);
                                                recoveredValue107 = recoveredValue121;
                                                recoveredValue108 = recoveredValue122;
                                                continue looprecoveredValue109;
                                             }
                                          }
                                       } else {
                                          int recoveredValue123 = ((java.util.ArrayList)(recoveredValue2)).size();
                                          int recoveredValue124 = (recoveredValue123 - 1);
                                          java.lang.Object recoveredValue125 = ((java.util.ArrayList)(recoveredValue2)).remove((int)(recoveredValue124));
                                          int recoveredValue126 = (int)(recoveredValue28);
                                          recoveredValue103 = recoveredValue126;
                                          continue looprecoveredValue104;
                                       }
                                    }
                                 }
                              } else {
                                 int recoveredValue127 = (recoveredValue27 + recoveredValue95);
                                 java.lang.Object recoveredValue128 = ((java.util.ArrayList)(recoveredValue2)).get((int)(recoveredValue127));
                                 java.awt.Rectangle recoveredValue129 = (java.awt.Rectangle)((java.lang.Object)(recoveredValue128));
                                 java.awt.Rectangle recoveredValue130 = recoveredValue129;
                                 int recoveredValue131 = (recoveredValue28 + recoveredValue95);
                                 java.lang.Object recoveredValue132 = ((java.util.ArrayList)(recoveredValue2)).get((int)(recoveredValue131));
                                 java.awt.Rectangle recoveredValue133 = (java.awt.Rectangle)((java.lang.Object)(recoveredValue132));
                                 java.awt.Rectangle recoveredValue134 = recoveredValue133;
                                 int recoveredValue135 = ((java.awt.Rectangle)(recoveredValue130)).x;
                                 int recoveredValue136 = ((java.awt.Rectangle)(recoveredValue134)).x;
                                 if (recoveredValue135 != recoveredValue136) {
                                    int recoveredValue137 = 1;
                                    if (1 != 0) {
                                       int recoveredValue138 = recoveredValue31 + (1);
                                       int recoveredValue139 = recoveredValue51;
                                       int recoveredValue140 = (int)(recoveredValue139);
                                       int recoveredValue141 = (int)(recoveredValue138);
                                       int recoveredValue142 = (int)(recoveredValue138);
                                       recoveredValue30 = recoveredValue140;
                                       recoveredValue31 = recoveredValue141;
                                       recoveredValue32 = recoveredValue142;
                                       continue looprecoveredValue33;
                                    } else {
                                       int recoveredValue143 = (int)(recoveredValue28);
                                       looprecoveredValue144: while (true) {
                                          int recoveredValue145 = ((java.util.ArrayList)(recoveredValue2)).size();
                                          if (recoveredValue143 >= recoveredValue145) {
                                             int recoveredValue146 = recoveredValue27;
                                             int recoveredValue147 = (int)(recoveredValue146);
                                             int recoveredValue148 = (int)(recoveredValue27);
                                             looprecoveredValue149: while (true) {
                                                if (recoveredValue148 >= recoveredValue28) {
                                                   int recoveredValue150 = recoveredValue31 + (1);
                                                   int recoveredValue151 = recoveredValue51;
                                                   int recoveredValue152 = (int)(recoveredValue151);
                                                   int recoveredValue153 = (int)(recoveredValue150);
                                                   int recoveredValue154 = (int)(recoveredValue150);
                                                   recoveredValue30 = recoveredValue152;
                                                   recoveredValue31 = recoveredValue153;
                                                   recoveredValue32 = recoveredValue154;
                                                   continue looprecoveredValue33;
                                                } else {
                                                   java.lang.Object recoveredValue155 = ((java.util.ArrayList)(recoveredValue2)).get((int)(recoveredValue147));
                                                   java.awt.Rectangle recoveredValue156 = (java.awt.Rectangle)((java.lang.Object)(recoveredValue155));
                                                   java.awt.Rectangle recoveredValue157 = recoveredValue156;
                                                   int recoveredValue158 = recoveredValue147 + (1);
                                                   int recoveredValue159 = ((java.awt.Rectangle)(recoveredValue157)).y;
                                                   int recoveredValue160 = (recoveredValue51 - recoveredValue159);
                                                   ((java.awt.Rectangle)(recoveredValue157)).height = recoveredValue160;
                                                   int recoveredValue161 = (int)(recoveredValue158);
                                                   int recoveredValue162 = (int)(recoveredValue158);
                                                   recoveredValue147 = recoveredValue161;
                                                   recoveredValue148 = recoveredValue162;
                                                   continue looprecoveredValue149;
                                                }
                                             }
                                          } else {
                                             int recoveredValue163 = ((java.util.ArrayList)(recoveredValue2)).size();
                                             int recoveredValue164 = (recoveredValue163 - 1);
                                             java.lang.Object recoveredValue165 = ((java.util.ArrayList)(recoveredValue2)).remove((int)(recoveredValue164));
                                             int recoveredValue166 = (int)(recoveredValue28);
                                             recoveredValue143 = recoveredValue166;
                                             continue looprecoveredValue144;
                                          }
                                       }
                                    }
                                 } else {
                                    int recoveredValue167 = ((java.awt.Rectangle)(recoveredValue130)).width;
                                    int recoveredValue168 = ((java.awt.Rectangle)(recoveredValue134)).width;
                                    if (recoveredValue167 == recoveredValue168) {
                                       int recoveredValue169 = recoveredValue95 + (1);
                                       int recoveredValue170 = (int)(recoveredValue94);
                                       int recoveredValue171 = (int)(recoveredValue169);
                                       int recoveredValue172 = (int)(recoveredValue169);
                                       recoveredValue94 = recoveredValue170;
                                       recoveredValue95 = recoveredValue171;
                                       recoveredValue96 = recoveredValue172;
                                       continue looprecoveredValue97;
                                    } else {
                                       int recoveredValue173 = 1;
                                       if (1 != 0) {
                                          int recoveredValue174 = recoveredValue31 + (1);
                                          int recoveredValue175 = recoveredValue51;
                                          int recoveredValue176 = (int)(recoveredValue175);
                                          int recoveredValue177 = (int)(recoveredValue174);
                                          int recoveredValue178 = (int)(recoveredValue174);
                                          recoveredValue30 = recoveredValue176;
                                          recoveredValue31 = recoveredValue177;
                                          recoveredValue32 = recoveredValue178;
                                          continue looprecoveredValue33;
                                       } else {
                                          int recoveredValue179 = (int)(recoveredValue28);
                                          looprecoveredValue180: while (true) {
                                             int recoveredValue181 = ((java.util.ArrayList)(recoveredValue2)).size();
                                             if (recoveredValue179 >= recoveredValue181) {
                                                int recoveredValue182 = recoveredValue27;
                                                int recoveredValue183 = (int)(recoveredValue182);
                                                int recoveredValue184 = (int)(recoveredValue27);
                                                looprecoveredValue185: while (true) {
                                                   if (recoveredValue184 >= recoveredValue28) {
                                                      int recoveredValue186 = recoveredValue31 + (1);
                                                      int recoveredValue187 = recoveredValue51;
                                                      int recoveredValue188 = (int)(recoveredValue187);
                                                      int recoveredValue189 = (int)(recoveredValue186);
                                                      int recoveredValue190 = (int)(recoveredValue186);
                                                      recoveredValue30 = recoveredValue188;
                                                      recoveredValue31 = recoveredValue189;
                                                      recoveredValue32 = recoveredValue190;
                                                      continue looprecoveredValue33;
                                                   } else {
                                                      java.lang.Object recoveredValue191 = ((java.util.ArrayList)(recoveredValue2)).get((int)(recoveredValue183));
                                                      java.awt.Rectangle recoveredValue192 = (java.awt.Rectangle)((java.lang.Object)(recoveredValue191));
                                                      java.awt.Rectangle recoveredValue193 = recoveredValue192;
                                                      int recoveredValue194 = recoveredValue183 + (1);
                                                      int recoveredValue195 = ((java.awt.Rectangle)(recoveredValue193)).y;
                                                      int recoveredValue196 = (recoveredValue51 - recoveredValue195);
                                                      ((java.awt.Rectangle)(recoveredValue193)).height = recoveredValue196;
                                                      int recoveredValue197 = (int)(recoveredValue194);
                                                      int recoveredValue198 = (int)(recoveredValue194);
                                                      recoveredValue183 = recoveredValue197;
                                                      recoveredValue184 = recoveredValue198;
                                                      continue looprecoveredValue185;
                                                   }
                                                }
                                             } else {
                                                int recoveredValue199 = ((java.util.ArrayList)(recoveredValue2)).size();
                                                int recoveredValue200 = (recoveredValue199 - 1);
                                                java.lang.Object recoveredValue201 = ((java.util.ArrayList)(recoveredValue2)).remove((int)(recoveredValue200));
                                                int recoveredValue202 = (int)(recoveredValue28);
                                                recoveredValue179 = recoveredValue202;
                                                continue looprecoveredValue180;
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     int recoveredValue203 = ((java.awt.Rectangle)(recoveredValue10)).x;
                     long recoveredValue204 = (long)(recoveredValue203);
                     int recoveredValue205 = ((java.awt.Rectangle)(recoveredValue10)).width;
                     long recoveredValue206 = (long)(recoveredValue205);
                     long recoveredValue207 = (long)(recoveredValue63);
                     long recoveredValue208 = (recoveredValue206 * recoveredValue207);
                     long recoveredValue209 = (long)(recoveredValue13);
                     long recoveredValue210 = (recoveredValue208 / recoveredValue209);
                     long recoveredValue211 = (recoveredValue204 + recoveredValue210);
                     int recoveredValue212 = (int)(recoveredValue211);
                     int recoveredValue213 = recoveredValue212;
                     float recoveredValue214 = (float)(recoveredValue61);
                     float recoveredValue215 = (float)(recoveredValue213);
                     float recoveredValue216 = (recoveredValue214 + recoveredValue215);
                     float recoveredValue217 = (recoveredValue216 / 2.0F);
                     float recoveredValue218 = recoveredValue217;
                     double recoveredValue219 = (double)(recoveredValue217);
                     double recoveredValue220 = (double)(recoveredValue59);
                     boolean recoveredValue221 = ((java.awt.Shape)(arg0)).contains((double)(recoveredValue219), (double)(recoveredValue220));
                     int recoveredValue237;
                     joinrecoveredValue222: {
               if ((recoveredValue221 ? 1 : 0) == 0) {
                        int recoveredValue232;
                        joinrecoveredValue223: {
                  if (recoveredValue62 == -2147483648) {
                           recoveredValue232 = (int)(recoveredValue62);
                           break joinrecoveredValue223;
                        } else {
                           java.awt.Rectangle recoveredValue228 = new java.awt.Rectangle((int)(recoveredValue62), (int)(recoveredValue30), (int)(((recoveredValue213 - recoveredValue62))), (int)(((recoveredValue51 - recoveredValue30))));
                           boolean recoveredValue229 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue228));
                           int recoveredValue230 = -2147483648;
                           recoveredValue232 = (int)(recoveredValue230);
                           break joinrecoveredValue223;
                        }
                        }
                        recoveredValue237 = (int)(recoveredValue232);
                        break joinrecoveredValue222;
                     } else {
                        if (recoveredValue62 != -2147483648) {
                           recoveredValue237 = (int)(recoveredValue62);
                           break joinrecoveredValue222;
                        } else {
                           int recoveredValue235 = recoveredValue61;
                           recoveredValue237 = (int)(recoveredValue235);
                           break joinrecoveredValue222;
                        }
                     }
                     }
                     int recoveredValue238 = recoveredValue213;
                     int recoveredValue239 = recoveredValue63 + (1);
                     int recoveredValue240 = (int)(recoveredValue238);
                     int recoveredValue241 = (int)(recoveredValue237);
                     int recoveredValue242 = (int)(recoveredValue239);
                     int recoveredValue243 = (int)(recoveredValue239);
                     recoveredValue61 = recoveredValue240;
                     recoveredValue62 = recoveredValue241;
                     recoveredValue63 = recoveredValue242;
                     recoveredValue64 = recoveredValue243;
                     continue looprecoveredValue65;
                  }
               }
            }
         }
      }
   }
}
