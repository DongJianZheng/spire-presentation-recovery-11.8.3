package com.spire.presentation;

import com.spire.presentation.packages.sprgeja;
import com.spire.presentation.packages.sprhfr;
import java.awt.geom.Rectangle2D;
import java.lang.reflect.InvocationTargetException;

public class RelativeRectangle {
   private float spr_u2026_;
   private float spr_u203C_;
   private float spr_u201D_;
   private float spr_u2031_ = 0.0F;

   public RelativeRectangle transform(RelativeRectangle relativerectangle1) {
      return new RelativeRectangle(
         relativerectangle1.getX() + this.spr_u2031_ * relativerectangle1.getWidth(),
         relativerectangle1.getY() + this.spr_u203C_ * relativerectangle1.getHeight(),
         this.spr_u2026_ * relativerectangle1.getWidth(),
         this.spr_u201D_ * relativerectangle1.getHeight()
      );
   }

   public float getWidth() {
      return this.spr_u2026_;
   }

   public float getY() {
      return this.spr_u203C_;
   }

   public void setTop(float f) {
      this.spr_u203C_ = f;
   }

   public float getX() {
      return this.spr_u2031_;
   }

   public void setLeft(float f) {
      this.spr_u2031_ = f;
   }

   public void setWidth(float f) {
      this.spr_u2026_ = f;
   }

   public boolean spr_u2546__u2153_/* $VF was: spr╆⅓ */() {
      return this.spr_u2031_ != 0.0F || this.spr_u203C_ != 0.0F || this.spr_u201D_ != 1.0F || this.spr_u2026_ != 1.0F;
   }

   public void setHeight(float f) {
      this.spr_u201D_ = f;
   }

   public static RelativeRectangle spr_u2530__u2153_/* $VF was: spr┰⅓ */(float f, float f1, float f2, float f3) {
      return new RelativeRectangle(f, f1, f2 - f, f3 - f1);
   }

   public void setX(float f) {
      this.spr_u2031_ = f;
   }

   public float getTop() {
      return this.spr_u203C_;
   }

   public void spr_u25D0__u253B_/* $VF was: spr◐┻ */(sprhfr sprhfr, String s) {
      String s1 = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, s1)) != null) {
         this.spr_u2031_ = sprhfrx.spr_u2511__u253B_/* $VF was: spr┑┻ */("l", "", 0.0F) / 100.0F;
         this.spr_u203C_ = sprhfrx.spr_u2511__u253B_/* $VF was: spr┑┻ */("t", "", 0.0F) / 100.0F;
         this.spr_u2026_ = 1.0F - sprhfrx.spr_u2511__u253B_/* $VF was: spr┑┻ */("r", "", 0.0F) / 100.0F - this.spr_u2031_;
         this.spr_u201D_ = 1.0F - sprhfrx.spr_u2511__u253B_/* $VF was: spr┑┻ */("b", "", 0.0F) / 100.0F - this.spr_u203C_;
      } else {
         this.spr_u2031_ = this.spr_u203C_ = 0.0F;
         this.spr_u2026_ = this.spr_u201D_ = 1.0F;
      }
   }

   public Rectangle2D transform(Rectangle2D rectangle2d) {
      return sprgeja.spr_u257D__u232E__uFEFF__u2014_/* $VF was: spr╽⌮﻿— */(this.spr_u25A4__u250C_/* $VF was: spr▤┌ */(sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d)));
   }

   public sprgeja spr_u25A4__u250C_/* $VF was: spr▤┌ */(sprgeja sprgeja) {
      return new sprgeja(
         sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + this.spr_u2031_ * sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
         sprgeja.spr_u3181_() + this.spr_u203C_ * sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
         this.spr_u2026_ * sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
         this.spr_u201D_ * sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
      );
   }

   public RelativeRectangle(RelativeRectangle relativerectangle1) {
      this.spr_u203C_ = 0.0F;
      this.spr_u201D_ = 1.0F;
      this.spr_u2026_ = 1.0F;
      this.spr_u2526__u2153_/* $VF was: spr┦⅓ */(relativerectangle1);
   }

   public void spr_u2153__u253B_/* $VF was: spr⅓┻ */(sprhfr sprhfr, String s) {
      String s1 = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr sprhfrx = null;

      label19: {
         try {
            sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, s1);
         } catch (IllegalAccessException illegalaccessexception) {
            sprhfrx = sprhfrx;
            illegalaccessexception.printStackTrace();
            break label19;
         } catch (InvocationTargetException invocationtargetexception) {
            sprhfrx = sprhfrx;
            invocationtargetexception.printStackTrace();
            break label19;
         } catch (InstantiationException instantiationexception) {
            sprhfrx = sprhfrx;
            instantiationexception.printStackTrace();
            break label19;
         }

         sprhfrx = sprhfrx;
      }

      sprhfrx.spr_u2013__u253C_/* $VF was: spr–┼ */("l", "", this.spr_u2031_ * 100.0F, 0.0F);
      sprhfrx.spr_u2013__u253C_/* $VF was: spr–┼ */("t", "", this.spr_u203C_ * 100.0F, 0.0F);
      sprhfrx.spr_u2013__u253C_/* $VF was: spr–┼ */("r", "", (1.0F - this.spr_u2026_ - this.spr_u2031_) * 100.0F, 0.0F);
      sprhfrx.spr_u2013__u253C_/* $VF was: spr–┼ */("b", "", (1.0F - this.spr_u201D_ - this.spr_u203C_) * 100.0F, 0.0F);
   }

   public float getBottom() {
      return this.spr_u203C_ + this.spr_u201D_;
   }

   public float getRight() {
      return this.spr_u2031_ + this.spr_u2026_;
   }

   public RelativeRectangle(float f, float f1, float f2, float f3) {
      this.spr_u203C_ = 0.0F;
      this.spr_u201D_ = 1.0F;
      this.spr_u2026_ = 1.0F;
      this.spr_u2031_ = f;
      this.spr_u203C_ = f1;
      this.spr_u2026_ = f2;
      this.spr_u201D_ = f3;
   }

   public float getLeft() {
      return this.spr_u2031_;
   }

   public void setBottom(float f) {
      this.spr_u201D_ = f - this.spr_u203C_;
   }

   public float getHeight() {
      return this.spr_u201D_;
   }

   public void setRight(float f) {
      this.spr_u2026_ = f - this.spr_u2031_;
   }

   public void setY(float f) {
      this.spr_u203C_ = f;
   }

   public RelativeRectangle() {
      this.spr_u203C_ = 0.0F;
      this.spr_u201D_ = 1.0F;
      this.spr_u2026_ = 1.0F;
   }

   public void spr_u2526__u2153_/* $VF was: spr┦⅓ */(RelativeRectangle relativerectangle1) {
      this.spr_u2031_ = relativerectangle1.spr_u2031_;
      this.spr_u203C_ = relativerectangle1.spr_u203C_;
      this.spr_u2026_ = relativerectangle1.spr_u2026_;
      this.spr_u201D_ = relativerectangle1.spr_u201D_;
   }
}
