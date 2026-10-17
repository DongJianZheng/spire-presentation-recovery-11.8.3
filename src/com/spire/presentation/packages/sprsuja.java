package com.spire.presentation.packages;

import java.awt.geom.Point2D;
import java.awt.geom.Point2D.Float;

@sprrsa
public class sprsuja {
   static { spr_u201D_ = !sprsuja.class.desiredAssertionStatus(); }

   private Point2D spr_u2031_;

   public static final boolean spr_u201D_;

   private boolean spr_u2585__u232E__uFEFF__u2014_(sprsuja value) {
      return value.spr_u2546__uFEFF__u2014_() == this.spr_u2546__uFEFF__u2014_() && value.spr_u3181_() == this.spr_u3181_();
   }

   @sprgta(spr_u25A5__u2019_ = false)
   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      return this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() == 0.0 && this.spr_u3181_() == 0.0;
   }

   @Override
   public Object clone() {
      return this.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   public static sprsuja spr_u2528__u232E__uFEFF__u2014_/* $VF was: spr┨⌮﻿— */(sprsuja sprsuja) {
      if (sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() == 0.0F && sprsuja.spr_u3181_() == 0.0F) {
         return new sprsuja();
      }

      double d0 = 1.0 / Math.sqrt(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprsuja.spr_u3181_() * sprsuja.spr_u3181_());
      return new sprsuja((float)(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * d0), (float)(sprsuja.spr_u3181_() * d0));
   }

   public sprsuja(float f, float f1) {
      this.spr_u2031_ = new Float(f, f1);
   }

   public static sprsuja[] spr_u2533__u2339__uFEFF__u2014_/* $VF was: spr┳⌹﻿— */(Point2D[] apoint2d) {
      sprsuja[] asprsuja1 = new sprsuja[apoint2d.length];
      boolean flag = true;
      sprsuja[] asprsuja = asprsuja1;

      int i;
      for (int j = i = 0; j < apoint2d.length; j = i) {
         int k = i;
         sprsuja sprsuja = spr_u2550__u232E__uFEFF__u2014_/* $VF was: spr═⌮﻿— */(apoint2d[i]);
         i++;
         asprsuja[k] = sprsuja;
      }

      return asprsuja;
   }

   public float spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return (float)this.spr_u2031_.getX();
   }

   public sprsuja() {
      this.spr_u2031_ = new Float(0.0F, 0.0F);
   }

   public sprsuja spr_u250A__u2522_/* $VF was: spr┊┢ */(sprsuja sprsuja) {
      return new sprsuja(this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), this.spr_u3181_() + sprsuja.spr_u3181_());
   }

   public sprsuja spr_u215C__u2530_/* $VF was: spr⅜┰ */() {
      sprsuja sprsuja = new sprsuja();
      this.spr_u251F__u232E__uFEFF__u2014_/* $VF was: spr┟⌮﻿— */(sprsuja);
      return sprsuja;
   }

   public sprgvja spr_u222F__u232E__uFEFF__u2014_/* $VF was: spr∯⌮﻿— */() {
      return new sprgvja((int)this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), (int)this.spr_u3181_());
   }

   public void spr_u2514__u253F_/* $VF was: spr└┿ */(float f) {
      this.spr_u2031_.setLocation(this.spr_u2031_.getX(), f);
   }

   public static sprsuja spr_u251B__u232E__uFEFF__u2014_/* $VF was: spr┛⌮﻿— */(sprsuja sprsuja, sprphja sprphja) {
      return new sprsuja(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprsuja.spr_u3181_() - sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
   }

      public static boolean spr_u224B__u232E__uFEFF__u2014_(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprsuja arg1) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue1 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
      int recoveredValue2 = (recoveredValue0 > recoveredValue1 ? 1 : recoveredValue0 == recoveredValue1 ? 0 : -1);
      if (recoveredValue2 != 0) {
         return ((0 & 1) != 0);
      } else {
         float recoveredValue3 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
         float recoveredValue4 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
         int recoveredValue5 = (recoveredValue3 > recoveredValue4 ? 1 : recoveredValue3 == recoveredValue4 ? 0 : -1);
         if (!(recoveredValue5 != 0)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
   }


      public static double spr_u254B__u232E__uFEFF__u2014_(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprsuja arg1) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue1 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue2 = (recoveredValue0 * recoveredValue1);
      float recoveredValue3 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
      float recoveredValue4 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
      float recoveredValue5 = (recoveredValue3 * recoveredValue4);
      float recoveredValue6 = (recoveredValue2 + recoveredValue5);
      double recoveredValue7 = (double)(recoveredValue6);
      return (double)(recoveredValue7);
   }


   public static sprsuja spr_u2550__u232E__uFEFF__u2014_/* $VF was: spr═⌮﻿— */(Point2D point2d) {
      return point2d == null ? new sprsuja(0.0F, 0.0F) : new sprsuja(point2d);
   }

   public static sprsuja spr_u2518__u25A0_/* $VF was: spr┘■ */() {
      return new sprsuja();
   }

   public double spr_u2122__u2524_/* $VF was: spr™┤ */() {
      return this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + this.spr_u3181_() * this.spr_u3181_();
   }

   public static Point2D spr_u2544__u232E__uFEFF__u2014_/* $VF was: spr╄⌮﻿— */(sprsuja sprsuja) {
      return sprsuja == null ? null : sprsuja.spr_u2031_;
   }

      public static boolean spr_u2339__u232E__uFEFF__u2014_(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprsuja arg1) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue1 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
      int recoveredValue2 = (recoveredValue0 > recoveredValue1 ? 1 : recoveredValue0 == recoveredValue1 ? 0 : -1);
      if (recoveredValue2 != 0) {
         return ((1 & 1) != 0);
      } else {
         float recoveredValue3 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
         float recoveredValue4 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
         int recoveredValue5 = (recoveredValue3 > recoveredValue4 ? 1 : recoveredValue3 == recoveredValue4 ? 0 : -1);
         if (!(recoveredValue5 == 0)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
   }


   public sprgvja spr_u2554__u232E__uFEFF__u2014_/* $VF was: spr╔⌮﻿— */() {
      return new sprgvja(Math.round(this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()), Math.round(this.spr_u3181_()));
   }

   public static sprsuja[] spr_u25D1__u2046__uFEFF__u2014_/* $VF was: spr◑⁆﻿— */(sprgvja[] asprgvja) {
      if (asprgvja == null) {
         return null;
      }

      if (asprgvja.length == 0) {
         sprsuja[] asprsuja1 = new sprsuja[0];
         boolean flag = true;
         return asprsuja1;
      }

      sprsuja[] asprsuja2 = new sprsuja[asprgvja.length];
      boolean flag1 = true;
      sprsuja[] asprsuja = asprsuja2;

      int i;
      for (int j = i = 0; j < asprgvja.length; j = i) {
         int k = i;
         sprsuja sprsuja = spr_u2536__u2046__uFEFF__u2014_/* $VF was: spr┶⁆﻿— */(asprgvja[i]);
         i++;
         asprsuja[k] = sprsuja;
      }

      return asprsuja;
   }

   @Override
   public boolean equals(Object object) {
      if (!spr_u201D_ && object == null) {
         throw new AssertionError();
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(null, object)) {
         return false;
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(this, object)) {
         return true;
      } else {
         return !(object instanceof sprsuja) ? false : this.spr_u2585__u232E__uFEFF__u2014_/* $VF was: spr▅⌮﻿— */((sprsuja)object);
      }
   }

   public static sprsuja spr_u2476__u2339__uFEFF__u2014_/* $VF was: spr⑶⌹﻿— */(sprsuja sprsuja, sprlfja sprlfja) {
      return new sprsuja(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprsuja.spr_u3181_() + sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
   }

   public static sprsuja spr_u2536__u2046__uFEFF__u2014_/* $VF was: spr┶⁆﻿— */(sprgvja sprgvja) {
      return new sprsuja(sprgvja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgvja.spr_u3181_());
   }

   public sprsuja(Point2D point2d) {
      this.spr_u2031_ = point2d;
   }

   public sprsuja spr_u2507__u232E__uFEFF__u2014_/* $VF was: spr┇⌮﻿— */(sprsuja sprsuja) {
      return new sprsuja(this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), this.spr_u3181_() - sprsuja.spr_u3181_());
   }

   public static Point2D[] spr_u2530__u232E__uFEFF__u2014_/* $VF was: spr┰⌮﻿— */(sprsuja[] asprsuja) {
      Point2D[] afloat1 = new Point2D.Float[asprsuja.length];
      boolean flag = true;
      Point2D[] afloat = afloat1;

      int i;
      for (int j = i = 0; j < asprsuja.length; j = i) {
         int k = i;
         Point2D point2d = spr_u2544__u232E__uFEFF__u2014_/* $VF was: spr╄⌮﻿— */(asprsuja[i]);
         i++;
         afloat[k] = point2d;
      }

      return afloat;
   }

   @Override
   public int hashCode() {
      return (int)this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() ^ (int)this.spr_u3181_();
   }

   public static sprsuja spr_u246B__u2339__uFEFF__u2014_/* $VF was: spr⑫⌹﻿— */(sprsuja sprsuja, sprlfja sprlfja) {
      return new sprsuja(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprsuja.spr_u3181_() + sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
   }

      public static boolean spr_u2503__u232E__uFEFF__u2014_(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprsuja arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprsuja)(arg0)).equals((java.lang.Object)(arg1));
      return recoveredValue0;
   }


   public static sprsuja spr_u2579__u232E__uFEFF__u2014_/* $VF was: spr╹⌮﻿— */(sprsuja sprsuja, sprphja sprphja) {
      return new sprsuja(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprsuja.spr_u3181_() + sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
   }

   public void spr_u25A0__u253F_/* $VF was: spr■┿ */(float f) {
      this.spr_u2031_.setLocation(f, this.spr_u2031_.getY());
   }

   public void spr_u251F__u232E__uFEFF__u2014_/* $VF was: spr┟⌮﻿— */(sprsuja sprsuja) {
      sprsuja.spr_u25A0__u253F_/* $VF was: spr■┿ */(this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
      sprsuja.spr_u2514__u253F_/* $VF was: spr└┿ */(this.spr_u3181_());
   }

   public static sprsuja spr_u2158__u232E__uFEFF__u2014_/* $VF was: spr⅘⌮﻿— */(sprsuja sprsuja, sprlfja sprlfja) {
      return new sprsuja(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprsuja.spr_u3181_() - sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
   }

   public sprsuja spr_u25A4__u232E__uFEFF__u2014_/* $VF was: spr▤⌮﻿— */(float f) {
      return new sprsuja(this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * f, this.spr_u3181_() * f);
   }

   @Override
   public String toString() {
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = sprpaia.spr_u251C__u222B__uFEFF__u2014_/* $VF was: spr├∫﻿— */(this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
      aobject[1] = sprpaia.spr_u251C__u222B__uFEFF__u2014_/* $VF was: spr├∫﻿— */(this.spr_u3181_(), sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
      return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */("{{X={0}, Y={1}}}", aobject);
   }

   public sprsuja spr_u232B__u232E__uFEFF__u2014_/* $VF was: spr⌫⌮﻿— */(float f) {
      return new sprsuja(this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() / f, this.spr_u3181_() / f);
   }

   public float spr_u3181_() {
      return (float)this.spr_u2031_.getY();
   }

   public static sprsuja spr_u2521__u232E__uFEFF__u2014_/* $VF was: spr┡⌮﻿— */(sprsuja sprsuja, sprlfja sprlfja) {
      return new sprsuja(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprsuja.spr_u3181_() - sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
   }
}
