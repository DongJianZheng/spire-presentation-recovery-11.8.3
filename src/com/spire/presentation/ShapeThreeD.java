package com.spire.presentation;

import com.spire.presentation.drawing.BevelColorType;
import com.spire.presentation.drawing.ColorFormat;

public class ShapeThreeD {
   public double spr_u2019_;
   public ShapeBevelStyle spr_u00B6_;
   public ColorFormat spr_u201C_;
   public ShapeBevelStyle spr_u2018_ = new ShapeBevelStyle(true);
   public double spr_u2020_;
   public BevelColorType spr_u2026_;
   public ColorFormat spr_u203C_;
   public double spr_u201D_;
   public PresetMaterialType spr_u2031_;

   public void setContourWidth(double d0) {
      this.spr_u201D_ = d0;
   }

   public double getDepth() {
      return this.spr_u2019_;
   }

   public void setPresetMaterial(PresetMaterialType presetmaterialtype) {
      this.spr_u2031_ = presetmaterialtype;
   }

   public double getExtrusionHeight() {
      return this.spr_u2020_;
   }

   public ColorFormat getExtrusionColor() {
      return this.spr_u201C_;
   }

   public ColorFormat getContourColor() {
      return this.spr_u203C_;
   }

   public PresetMaterialType getPresetMaterial() {
      return this.spr_u2031_;
   }

   public void setContourColor(ColorFormat colorformat) {
      this.spr_u203C_ = colorformat;
   }

   public void setExtrusionColor(ColorFormat colorformat) {
      this.spr_u201C_ = colorformat;
   }

   public void setDepth(double d0) {
      this.spr_u2019_ = d0;
   }

   public ShapeBevelStyle getBottomBevel() {
      return this.spr_u00B6_;
   }

   public void setBevelColorMode(BevelColorType bevelcolortype) {
      this.spr_u2026_ = bevelcolortype;
   }

   public void setExtrusionHeight(double d0) {
      this.spr_u2020_ = d0;
   }

   public double getContourWidth() {
      return this.spr_u201D_;
   }

   public ShapeBevelStyle getTopBevel() {
      return this.spr_u2018_;
   }

   public BevelColorType getBevelColorMode() {
      return this.spr_u2026_;
   }

   public ShapeThreeD() throws Exception {
      this.spr_u00B6_ = new ShapeBevelStyle(false);
      this.spr_u203C_ = new ColorFormat(null);
      this.spr_u201C_ = new ColorFormat(null);
      this.spr_u2026_ = BevelColorType.CONTOUR;
      this.spr_u2031_ = PresetMaterialType.NONE;
   }
}
