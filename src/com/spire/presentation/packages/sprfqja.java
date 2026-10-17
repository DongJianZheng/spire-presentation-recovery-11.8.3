package com.spire.presentation.packages;

import java.awt.geom.AffineTransform;
import java.awt.geom.NoninvertibleTransformException;
import java.awt.geom.Point2D.Float;

public final class sprfqja implements sprxt {
   public final AffineTransform spr_u201D_;
   public static final sprfqja spr_u2031_ = new sprfqja();

   public void spr_uFE34__u233B__uFEFF__u2014_/* $VF was: spr︴⌻﻿— */(sprgvja[] asprgvja) {
      this.spr_u222E__u233B__uFEFF__u2014_/* $VF was: spr∮⌻﻿— */(asprgvja);
   }

   public void spr_u3181__u233B__uFEFF__u2014_/* $VF was: sprㆁ⌻﻿— */(float f, float f1) {
      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().shear(f, f1);
   }

   @Override
   public void dispose() {
   }

   public sprfqja() {
      this(new AffineTransform());
   }

   public void spr_u2444__u2520_/* $VF was: spr⑄┠ */(float f, float f1, int i) {
      this.spr_u2557__u233B__uFEFF__u2014_/* $VF was: spr╗⌻﻿— */(AffineTransform.getTranslateInstance(f, f1), i);
   }

   public sprfqja(AffineTransform affinetransform) {
      this.spr_u201D_ = affinetransform;
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().setToIdentity();
   }

   public void spr_u250D__u2520_/* $VF was: spr┍┠ */(float f, sprsuja sprsuja, int i) {
      this.spr_u2557__u233B__uFEFF__u2014_/* $VF was: spr╗⌻﻿— */(AffineTransform.getRotateInstance(Math.toRadians(f), sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsuja.spr_u3181_()), i);
   }

   public sprfqja(sprpeja sprpeja, sprgvja[] asprgvja) {
      if (asprgvja == null) {
         throw new sprkyja(sprlcd.spr_u2156__u201C_/* $VF was: spr⅖“ */("*2\u0010&\u0019s\u00135\\t\f?\u001b#\b [s\u001f2\u0012=\u0013'\\1\u0019s\u0012&\u0010?"));
      }

      if (asprgvja.length != 3) {
         throw new sprquha(sprqyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("jdPpY%Sc\u001c\"Li[uHv\u001b%Uv\u001clRs]iUa"));
      }

      double d0 = asprgvja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - asprgvja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      double d1 = asprgvja[1].spr_u3181_() - asprgvja[0].spr_u3181_();
      double d2 = asprgvja[2].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - asprgvja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      double d3 = asprgvja[2].spr_u3181_() - asprgvja[0].spr_u3181_();
      this.spr_u201D_ = new AffineTransform(
         d0 / sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
         d1 / sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
         d2 / sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
         d3 / sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
         asprgvja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
         asprgvja[0].spr_u3181_()
      );
      this.spr_u201D_.translate(-sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), -sprpeja.spr_u3181_());
   }

   public AffineTransform spr_u21A0__u00AC_/* $VF was: spr↠¬ */() {
      return this.spr_u201D_;
   }

   public sprfqja(sprgeja sprgeja, sprsuja[] asprsuja) {
      if (asprsuja == null) {
         throw new sprkyja(sprlcd.spr_u2156__u201C_/* $VF was: spr⅖“ */("*2\u0010&\u0019s\u00135\\t\f?\u001b#\b [s\u001f2\u0012=\u0013'\\1\u0019s\u0012&\u0010?"));
      }

      if (asprsuja.length != 3) {
         throw new sprquha(sprqyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("jdPpY%Sc\u001c\"Li[uHv\u001b%Uv\u001clRs]iUa"));
      }

      double d0 = asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      double d1 = asprsuja[1].spr_u3181_() - asprsuja[0].spr_u3181_();
      double d2 = asprsuja[2].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      double d3 = asprsuja[2].spr_u3181_() - asprsuja[0].spr_u3181_();
      this.spr_u201D_ = new AffineTransform(
         d0 / sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
         d1 / sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
         d2 / sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
         d3 / sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
         asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
         asprsuja[0].spr_u3181_()
      );
      this.spr_u201D_.translate(-sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), -sprgeja.spr_u3181_());
   }

   public void spr_u222E__u233B__uFEFF__u2014_/* $VF was: spr∮⌻﻿— */(sprgvja[] asprgvja) {
      if (asprgvja == null) {
         throw new sprkyja(sprlcd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\u001d?\t6\\<\u001as[#\b [s\u001f2\u0012=\u0013'\\1\u0019s\u0012&\u0010?"));
      }

      if (asprgvja.length < 1) {
         throw new sprquha(sprqyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("DNbIhYkH%\u001buHv\u001b%Uv\u001clRs]iUa"));
      }

      Float f = new Float();

      int i;
      for (int j = i = 0; j < asprgvja.length; j = i) {
         f.setLocation(asprgvja[i].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), asprgvja[i].spr_u3181_());
         this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().deltaTransform(f, f);
         asprgvja[i].spr_u253E__u2122_/* $VF was: spr┾™ */((int)f.getX());
         sprgvja sprgvja = asprgvja[i];
         i++;
         sprgvja.spr_u2122__u00A7_/* $VF was: spr™§ */((int)f.getY());
      }
   }

   public void spr_u250A__u233C__uFEFF__u2014_/* $VF was: spr┊⌼﻿— */(sprsuja[] asprsuja) {
      if (asprsuja == null) {
         throw new sprkyja(sprlcd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\u001d?\t6\\<\u001as[#\b [s\u001f2\u0012=\u0013'\\1\u0019s\u0012&\u0010?"));
      }

      if (asprsuja.length < 1) {
         throw new sprquha(sprqyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("DNbIhYkH%\u001buHv\u001b%Uv\u001clRs]iUa"));
      }

      Float f = new Float();

      int i;
      for (int j = i = 0; j < asprsuja.length; j = i) {
         f.setLocation(asprsuja[i].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), asprsuja[i].spr_u3181_());
         this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().deltaTransform(f, f);
         asprsuja[i].spr_u25A0__u253F_/* $VF was: spr■┿ */((float)f.getX());
         sprsuja sprsuja = asprsuja[i];
         i++;
         sprsuja.spr_u2514__u253F_/* $VF was: spr└┿ */((float)f.getY());
      }
   }

   @Override
   public String toString() {
      return this.spr_u201D_.toString();
   }

   public float[] spr_u2247__u00A9_/* $VF was: spr≇© */() {
      float[] afloat = new float[6];
      boolean flag = true;
      afloat[0] = (float)this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().getScaleX();
      afloat[1] = (float)this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().getShearY();
      afloat[2] = (float)this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().getShearX();
      afloat[3] = (float)this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().getScaleY();
      afloat[4] = (float)this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().getTranslateX();
      afloat[5] = (float)this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().getTranslateY();
      return afloat;
   }

   public void spr_u2525__u2515_/* $VF was: spr┥┕ */(sprsuja[] asprsuja) {
      if (asprsuja == null) {
         throw new sprkyja(sprlcd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\u001d?\t6\\<\u001as[#\b [s\u001f2\u0012=\u0013'\\1\u0019s\u0012&\u0010?"));
      }

      if (asprsuja.length < 1) {
         throw new sprquha(sprqyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("DNbIhYkH%\u001buHv\u001b%Uv\u001clRs]iUa"));
      }

      Float f = new Float();

      int i;
      for (int j = i = 0; j < asprsuja.length; j = i) {
         f.setLocation(asprsuja[i].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), asprsuja[i].spr_u3181_());
         this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().transform(f, f);
         asprsuja[i].spr_u25A0__u253F_/* $VF was: spr■┿ */((float)f.getX());
         sprsuja sprsuja = asprsuja[i];
         i++;
         sprsuja.spr_u2514__u253F_/* $VF was: spr└┿ */((float)f.getY());
      }
   }

   public void spr_uFE34__u2520_/* $VF was: spr︴┠ */(float f) {
      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().rotate(Math.toRadians(f));
   }

   public float spr_u257A__u00B6_/* $VF was: spr╺¶ */() {
      return (float)this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().getTranslateX();
   }

   public boolean spr_uFE3B__u25A4_/* $VF was: spr︻▤ */() {
      return this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().getDeterminant() != 0.0;
   }

   @Override
   public boolean equals(Object object) {
      sprfqja sprfqja;
      return (sprfqja = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprfqja.class)) == null
         ? false
         : this.spr_u201D_.getScaleX() == sprfqja.spr_u201D_.getScaleX()
            && this.spr_u201D_.getShearY() == sprfqja.spr_u201D_.getShearY()
            && this.spr_u201D_.getShearX() == sprfqja.spr_u201D_.getShearX()
            && this.spr_u201D_.getScaleY() == sprfqja.spr_u201D_.getScaleY()
            && this.spr_u201D_.getTranslateX() == sprfqja.spr_u201D_.getTranslateX()
            && this.spr_u201D_.getTranslateY() == sprfqja.spr_u201D_.getTranslateY();
   }

   public void spr_u00A9__u233C__uFEFF__u2014_/* $VF was: spr©⌼﻿— */(float f, float f1, int i) {
      this.spr_u2557__u233B__uFEFF__u2014_/* $VF was: spr╗⌻﻿— */(AffineTransform.getShearInstance(f, f1), i);
   }

   public static void spr_u3028__u233B__uFEFF__u2014_/* $VF was: spr〨⌻﻿— */(AffineTransform affinetransform, AffineTransform affinetransform1, int i) {
      switch (i) {
         case 0:

            affinetransform.concatenate(affinetransform1);
            return;
         case 1:
            affinetransform.preConcatenate(affinetransform1);
            return;
         default:
            throw new sprquha(sprlcd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\u001d?\t6\\<\u001as[<\u000e7\u0019![s\u0015 \\:\u0012%\u001d?\u00157"));
      }
   }

   public float spr_u25A7__u00A7_/* $VF was: spr▧§ */() {
      return (float)this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().getTranslateY();
   }

   public void spr_u250F__u233B__uFEFF__u2014_/* $VF was: spr┏⌻﻿— */(sprfqja sprfqja) {
      this.spr_u00B6__u233B__uFEFF__u2014_/* $VF was: spr¶⌻﻿— */(sprfqja, 0);
   }

   public sprfqja spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprfqja((AffineTransform)this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().clone());
   }

   public void spr_u00B6__u233B__uFEFF__u2014_/* $VF was: spr¶⌻﻿— */(sprfqja sprfqja, int i) {
      if (sprfqja == null) {
         throw new sprkyja(sprqyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("jdPpY%Sc\u001c\"QdHwU}\u001b%_dRkSq\u001cgY%RpPi"));
      }

      this.spr_u2557__u233B__uFEFF__u2014_/* $VF was: spr╗⌻﻿— */(sprfqja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */(), i);
   }

   public static AffineTransform spr_u2593__u233B__uFEFF__u2014_/* $VF was: spr▓⌻﻿— */(sprfqja sprfqja) {
      return sprfqja == null ? null : sprfqja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */();
   }

   public void spr_u2518__u25A4_/* $VF was: spr┘▤ */(sprgvja[] asprgvja) {
      if (asprgvja == null) {
         throw new sprkyja(sprlcd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\u001d?\t6\\<\u001as[#\b [s\u001f2\u0012=\u0013'\\1\u0019s\u0012&\u0010?"));
      }

      if (asprgvja.length < 1) {
         throw new sprquha(sprqyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("DNbIhYkH%\u001buHv\u001b%Uv\u001clRs]iUa"));
      }

      Float f = new Float();

      int i;
      for (int j = i = 0; j < asprgvja.length; j = i) {
         f.setLocation(asprgvja[i].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), asprgvja[i].spr_u3181_());
         this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().transform(f, f);
         asprgvja[i].spr_u253E__u2122_/* $VF was: spr┾™ */((int)Math.round(f.getX()));
         sprgvja sprgvja = asprgvja[i];
         double d0 = f.getY();
         i++;
         sprgvja.spr_u2122__u00A7_/* $VF was: spr™§ */((int)Math.round(d0));
      }
   }

   public void spr_u252F__u00A9_/* $VF was: spr┯© */(float f, float f1) {
      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().translate(f, f1);
   }

   public void spr_u233A_/* $VF was: spr⌺ */() {
      try {
         this.spr_u201D_.setTransform(this.spr_u201D_.createInverse());
      } catch (NoninvertibleTransformException noninvertibletransformexception) {
         throw new sprquha(noninvertibletransformexception.getMessage(), noninvertibletransformexception);
      }
   }

   public sprfqja(float f, float f1, float f2, float f3, float f4, float f5) {
      this(new AffineTransform(f, f1, f2, f3, f4, f5));
   }

   public static sprfqja spr_u2505__u233B__uFEFF__u2014_/* $VF was: spr┅⌻﻿— */(AffineTransform affinetransform) {
      return affinetransform == null ? null : new sprfqja(affinetransform);
   }

   public void spr_u2327__u2520_/* $VF was: spr⌧┠ */(float f, int i) {
      this.spr_u2557__u233B__uFEFF__u2014_/* $VF was: spr╗⌻﻿— */(AffineTransform.getRotateInstance(Math.toRadians(f)), i);
   }

   public void spr_u2545__u2527_/* $VF was: spr╅┧ */(float f, float f1, int i) {
      this.spr_u2557__u233B__uFEFF__u2014_/* $VF was: spr╗⌻﻿— */(AffineTransform.getScaleInstance(f, f1), i);
   }

   @Override
   public int hashCode() {
      return this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().hashCode();
   }

   public boolean spr_u2555__u2527_/* $VF was: spr╕┧ */() {
      return sprycga.spr_u252C__u2046__uFEFF__u2014_/* $VF was: spr┬⁆﻿— */(this);
   }

   public void spr_u2022__u233C__uFEFF__u2014_/* $VF was: spr•⌼﻿— */(sprsuja sprsuja) {
      if (sprsuja == null) {
         throw new sprkyja(sprlcd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\u001d?\t6\\<\u001as[#\b [s\u001f2\u0012=\u0013'\\1\u0019s\u0012&\u0010?"));
      }

      Float f = new Float();
      f.setLocation(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsuja.spr_u3181_());
      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().transform(f, f);
      sprsuja.spr_u25A0__u253F_/* $VF was: spr■┿ */((float)f.getX());
      sprsuja.spr_u2514__u253F_/* $VF was: spr└┿ */((float)f.getY());
   }

   public void spr_u203C__u2520_/* $VF was: spr‼┠ */(float f, sprsuja sprsuja) {
      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().rotate(Math.toRadians(f), sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsuja.spr_u3181_());
   }

   public void spr_u2539__u2520_/* $VF was: spr┹┠ */(float f, float f1) {
      this.spr_u2545__u2527_/* $VF was: spr╅┧ */(f, f1, 0);
   }

   public void spr_u2583__u233B__uFEFF__u2014_/* $VF was: spr▃⌻﻿— */(sprfqja sprfqja) {
      sprfqja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().setTransform(this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */());
   }

   private void spr_u2557__u233B__uFEFF__u2014_(AffineTransform arg0, int arg1) {
      spr_u3028__u233B__uFEFF__u2014_(this.spr_u21A0__u00AC_(), arg0, arg1);
   }
}
