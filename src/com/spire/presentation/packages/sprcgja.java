package com.spire.presentation.packages;

import java.awt.Rectangle;
import java.awt.Shape;
import java.awt.geom.AffineTransform;
import java.awt.geom.PathIterator;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

public abstract class sprcgja implements Shape, sprxt {
   private Shape spr_u2031_;

   @Override
   public boolean contains(Point2D point2d) {
      return this.spr_u2582__u2520_/* $VF was: spr▂┠ */().contains(point2d);
   }

   @Override
   public boolean intersects(Rectangle2D rectangle2d) {
      return this.spr_u2582__u2520_/* $VF was: spr▂┠ */().intersects(rectangle2d);
   }

   @Override
   public boolean contains(double d0, double d1) {
      return this.spr_u2582__u2520_/* $VF was: spr▂┠ */().contains(d0, d1);
   }

   @Override
   public void dispose() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
   }

   @Override
   public PathIterator getPathIterator(AffineTransform affinetransform, double d0) {
      return this.spr_u2582__u2520_/* $VF was: spr▂┠ */().getPathIterator(affinetransform, d0);
   }

   @Override
   public boolean contains(double d0, double d1, double d2, double d3) {
      return this.spr_u2582__u2520_/* $VF was: spr▂┠ */().contains(d0, d1, d2, d3);
   }

   public void spr_u2042__u232D__uFEFF__u2014_/* $VF was: spr⁂⌭﻿— */(Shape shape) {
      this.spr_u2031_ = shape;
   }

   @Override
   public PathIterator getPathIterator(AffineTransform affinetransform) {
      return this.spr_u2582__u2520_/* $VF was: spr▂┠ */().getPathIterator(affinetransform);
   }

   @Override
   public Rectangle getBounds() {
      return this.spr_u2582__u2520_/* $VF was: spr▂┠ */().getBounds();
   }

   public Shape spr_u2582__u2520_/* $VF was: spr▂┠ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean contains(Rectangle2D rectangle2d) {
      return this.spr_u2582__u2520_/* $VF was: spr▂┠ */().contains(rectangle2d);
   }

   @Override
   public Rectangle2D getBounds2D() {
      return this.spr_u2582__u2520_/* $VF was: spr▂┠ */().getBounds2D();
   }

   public sprcgja(Shape shape) {
      this.spr_u2031_ = shape;
   }

   @Override
   public boolean intersects(double d0, double d1, double d2, double d3) {
      return this.spr_u2582__u2520_/* $VF was: spr▂┠ */().intersects(d0, d1, d2, d3);
   }


   private /* synthetic */ void spr_u257A__u2502_(boolean arg0) {
    }
}
