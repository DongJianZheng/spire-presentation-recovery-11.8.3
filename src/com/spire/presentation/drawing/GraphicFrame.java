package com.spire.presentation.drawing;

import com.spire.presentation.packages.sprgeja;
import java.awt.geom.Rectangle2D;

public class GraphicFrame {
   public float spr_u201C_;
   private boolean spr_u2018_;
   public float spr_u2020_;
   public float spr_u2026_;
   private boolean spr_u203C_;
   public float spr_u201D_;
   public float spr_u2031_;

   @Override
   public boolean equals(Object object) {
      return object instanceof GraphicFrame ? this.equals((GraphicFrame)object) : false;
   }

   public Rectangle2D getRectangle() {
      return sprgeja.spr_u257D__u232E__uFEFF__u2014_/* $VF was: spr╽⌮﻿— */(this.spr_u2524__u253A_/* $VF was: spr┤┺ */());
   }

   public float getWidth() {
      return this.spr_u2026_;
   }

   public boolean equals(GraphicFrame graphicframe1) {
      return this.spr_u203C_ == graphicframe1.spr_u203C_
         && this.spr_u2018_ == graphicframe1.spr_u2018_
         && Math.abs(this.spr_u2031_ - graphicframe1.spr_u2031_)
               + Math.abs(this.spr_u201D_ - graphicframe1.spr_u201D_)
               + Math.abs(this.spr_u2026_ - graphicframe1.spr_u2026_)
               + Math.abs(this.spr_u2020_ - graphicframe1.spr_u2020_)
               + Math.abs(spr_u251D__u253A_/* $VF was: spr┝┺ */(this.spr_u201C_) - spr_u251D__u253A_/* $VF was: spr┝┺ */(graphicframe1.spr_u201C_))
            < 0.001;
   }

   public void setRotation(float f) {
      this.spr_u201C_ = f;
   }

   @Override
   public int hashCode() {
      return this.hashCode();
   }

   public void spr_u2581__u2539_/* $VF was: spr▁┹ */(float f) {
      this.spr_u2020_ = f;
   }

   public float getRotation() {
      return this.spr_u201C_;
   }

   public float getCenterX() {
      return this.spr_u2031_ + this.spr_u2026_ / 2.0F;
   }

   public float getLeft() {
      return this.spr_u2031_;
   }

   public boolean isFlipX() {
      return this.spr_u203C_;
   }

   public boolean isFlipY() {
      return this.spr_u2018_;
   }

   public float getTop() {
      return this.spr_u201D_;
   }

   public float getHeight() {
      return this.spr_u2020_;
   }

   public GraphicFrame() {
   }

   public sprgeja spr_u2524__u253A_/* $VF was: spr┤┺ */() {
      return new sprgeja(this.spr_u2031_, this.spr_u201D_, this.spr_u2026_, this.spr_u2020_);
   }

   public void setWidth(float f) {
      this.spr_u2026_ = f;
   }

   public void isFlipX(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   public float getCenterY() {
      return this.spr_u201D_ + this.spr_u2020_ / 2.0F;
   }

   public GraphicFrame(float f, float f1, float f2, float f3, boolean i, boolean j, float f4) {
      this.spr_u2031_ = f;
      this.spr_u201D_ = f1;
      this.spr_u2026_ = f2;
      this.spr_u2020_ = f3;
      this.spr_u201C_ = f4;
      this.spr_u203C_ = (boolean)i;
      this.spr_u2018_ = (boolean)j;
   }

   public static float spr_u251D__u253A_/* $VF was: spr┝┺ */(double d0) {
      if (d0 < 0.0) {
         d0 += 360.0 + Math.floor(-d0 / 360.0) * 360.0;
      }

      double d1;
      return (float)(d1 = d0 % 360.0);
   }

   public void isFlipY(boolean i) {
      this.spr_u2018_ = (boolean)i;
   }

   public GraphicFrame(double d0, double d1, double d2, double d3, boolean i, boolean j, float f) {
      this((float)d0, (float)d1, (float)d2, (float)d3, (boolean)i, (boolean)j, f);
   }
}
