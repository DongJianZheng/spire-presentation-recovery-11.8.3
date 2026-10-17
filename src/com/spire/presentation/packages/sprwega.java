package com.spire.presentation.packages;

import java.awt.Rectangle;
import java.awt.Shape;
import java.awt.geom.AffineTransform;
import java.awt.geom.GeneralPath;
import java.awt.geom.PathIterator;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

public class sprwega implements Shape, Cloneable {
   private GeneralPath spr_u2031_;

   public GeneralPath spr_u21A0__u00AC_/* $VF was: spr↠¬ */() {
      return this.spr_u2031_;
   }

   public Point2D spr_uFE3C__u2046__uFEFF__u2014_/* $VF was: spr︼⁆﻿— */() {
      return this.spr_u2031_.getCurrentPoint();
   }

   public void spr_u21C6__u2019_/* $VF was: spr⇆’ */(float f, float f1, float f2, float f3, float f4, float f5) {
      this.spr_u2031_.curveTo(f, f1, f2, f3, f4, f5);
   }

   @Override
   public boolean contains(double d0, double d1) {
      return this.spr_u2031_.contains(d0, d1);
   }

   @Override
   public boolean contains(Point2D point2d) {
      return this.spr_u2031_.contains(point2d);
   }

   @Override
   public PathIterator getPathIterator(AffineTransform affinetransform, double d0) {
      return this.spr_u2031_.getPathIterator(affinetransform, d0);
   }

   @Override
   public boolean intersects(Rectangle2D rectangle2d) {
      return this.spr_u2031_.intersects(rectangle2d);
   }

   public void spr_u2243__u00A9_/* $VF was: spr≃© */(float f, float f1) {
      this.spr_u2031_.lineTo(f, f1);
   }

   public Shape spr_u2026__u2046__uFEFF__u2014_/* $VF was: spr…⁆﻿— */(AffineTransform affinetransform) {
      return this.spr_u2031_.createTransformedShape(affinetransform);
   }

   public void spr_u25A4__u2046__uFEFF__u2014_/* $VF was: spr▤⁆﻿— */(int i) {
      this.spr_u2031_.setWindingRule(i);
   }

   public void spr_u257D__u2018_/* $VF was: spr╽‘ */(float f, float f1, float f2, float f3) {
      this.spr_u2031_.quadTo(f, f1, f2, f3);
   }

   public void spr_u2242__u2512_/* $VF was: spr≂┒ */(double d0, double d1) {
      this.spr_u2031_.moveTo((float)d0, (float)d1);
   }

   public sprwega(int i, int j) {
      this.spr_u2031_ = new GeneralPath(i, j);
   }

   public sprwega(int i) {
      this.spr_u2031_ = new GeneralPath(i);
   }

   public void spr_u250F__u2046__uFEFF__u2014_/* $VF was: spr┏⁆﻿— */(PathIterator pathiterator, boolean i) {
      this.spr_u2031_.append(pathiterator, (boolean)i);
   }

   @Override
   public boolean contains(double d0, double d1, double d2, double d3) {
      return this.spr_u2031_.contains(d0, d1, d2, d3);
   }

   public sprwega(GeneralPath generalpath) {
      this.spr_u2031_ = generalpath;
   }

   public void spr_u2509__u250F_/* $VF was: spr┉┏ */(double d0, double d1) {
      this.spr_u2031_.lineTo((float)d0, (float)d1);
   }

   @Override
   public Object clone() {
      return new sprwega((GeneralPath)this.spr_u2031_.clone());
   }

   public sprwega() {
      this.spr_u2031_ = new GeneralPath();
   }

   @Override
   public Rectangle getBounds() {
      return this.spr_u2031_.getBounds();
   }

   public void spr_u2022__u2046__uFEFF__u2014_/* $VF was: spr•⁆﻿— */(double d0, double d1, double d2, double d3, double d4, double d5) {
      this.spr_u2031_.curveTo((float)d0, (float)d1, (float)d2, (float)d3, (float)d4, (float)d5);
   }

   public sprwega(Shape shape) {
      this.spr_u2031_ = new GeneralPath(shape);
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_.reset();
   }

   @Override
   public boolean contains(Rectangle2D rectangle2d) {
      return this.spr_u2031_.contains(rectangle2d);
   }

   public void spr_u2109__u2020__uFEFF__u2014_/* $VF was: spr℉†﻿— */(double d0, double d1, double d2, double d3) {
      this.spr_u2031_.quadTo((float)d0, (float)d1, (float)d2, (float)d3);
   }

   public int spr_u257F__u2021__uFEFF__u2014_/* $VF was: spr╿‡﻿— */() {
      return this.spr_u2031_.getWindingRule();
   }

   @Override
   public Rectangle2D getBounds2D() {
      return this.spr_u2031_.getBounds2D();
   }

   @Override
   public PathIterator getPathIterator(AffineTransform affinetransform) {
      return this.spr_u2031_.getPathIterator(affinetransform);
   }

   public void spr_u252D__u2046__uFEFF__u2014_/* $VF was: spr┭⁆﻿— */(Shape shape, boolean i) {
      this.spr_u2031_.append(shape, (boolean)i);
   }

   public void spr_u252B__u00AE_/* $VF was: spr┫® */() {
      this.spr_u2031_.closePath();
   }

   public void spr_u250F__u2013_/* $VF was: spr┏– */(float f, float f1) {
      this.spr_u2031_.moveTo(f, f1);
   }

   @Override
   public boolean intersects(double d0, double d1, double d2, double d3) {
      return this.spr_u2031_.intersects(d0, d1, d2, d3);
   }

   public void spr_u251E__u2046__uFEFF__u2014_/* $VF was: spr┞⁆﻿— */(AffineTransform affinetransform) {
      this.spr_u2031_.transform(affinetransform);
   }
}
