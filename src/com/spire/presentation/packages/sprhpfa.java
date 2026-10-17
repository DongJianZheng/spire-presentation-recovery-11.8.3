package com.spire.presentation.packages;

import java.awt.Color;
import java.awt.Font;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D.Float;

public final class sprhpfa {
   public String spr_u2018_;
   public float spr_u2020_;
   public float spr_u2026_;
   public Color spr_u203C_;
   public Font spr_u201D_;
   public AffineTransform spr_u2031_;

   public Float spr_u2154__u2550_/* $VF was: spr⅔═ */() {
      return new Float(this.spr_u2026_, this.spr_u2020_);
   }

   public Font spr_u250B__u00AC_/* $VF was: spr┋¬ */() {
      return this.spr_u201D_;
   }

   public AffineTransform spr_u203B__u2122_/* $VF was: spr※™ */() {
      return this.spr_u2031_ != null ? (AffineTransform)this.spr_u2031_.clone() : null;
   }

   public sprhpfa(float f, float f1, String s, Font font, Color color, AffineTransform affinetransform) {
      this.spr_u2026_ = f;
      this.spr_u2020_ = f1;
      this.spr_u2018_ = s;
      this.spr_u201D_ = font;
      this.spr_u203C_ = color;
      this.spr_u2031_ = affinetransform;
   }

   public String spr_u2523__u00AC_/* $VF was: spr┣¬ */() {
      return this.spr_u2018_;
   }

   public Color spr_u224C__u00B6_/* $VF was: spr≌¶ */() {
      return this.spr_u203C_;
   }
}
