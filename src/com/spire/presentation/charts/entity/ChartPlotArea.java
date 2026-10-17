package com.spire.presentation.charts.entity;

import com.spire.presentation.charts.IChartGridLine;
import com.spire.presentation.drawing.EffectDag;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FormatThreeD;
import com.spire.presentation.packages.sprebca;
import com.spire.presentation.packages.sprecz;
import com.spire.presentation.packages.sprgpba;
import com.spire.presentation.packages.sprhhca;
import com.spire.presentation.packages.sprptba;
import com.spire.presentation.packages.sprqeca;
import java.lang.reflect.InvocationTargetException;

public class ChartPlotArea {
   private float spr_u2018_;
   public ChartEffectFormat spr_u2020_;
   private float spr_u2026_ = Float.NaN;
   private float spr_u203C_;
   public sprebca spr_u201D_;
   private float spr_u2031_ = Float.NaN;

   public float getTop() {
      return this.spr_u2031_;
   }

   public ChartEffectFormat spr_u215A__u3020_/* $VF was: spr⅚〠 */() {
      return this.spr_u2020_;
   }

   public void spr_u2109__u3020_/* $VF was: spr℉〠 */(sprgpba sprgpba) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      if (sprgpba.spr_u203C_ == null) {
         sprgpba.spr_u203C_ = new sprqeca();
      }

      if (!Float.isNaN(this.spr_u2026_) || !Float.isNaN(this.spr_u2031_) || !Float.isNaN(this.spr_u203C_) || !Float.isNaN(this.spr_u2018_)) {
         if (sprgpba.spr_u203C_.spr_u201D_ == null) {
            sprgpba.spr_u203C_.spr_u201D_ = new sprptba();
         }

         sprgpba.spr_u203C_.spr_u201D_.spr_u00AE_ = sprhhca.spr_u203C_;
         sprgpba.spr_u203C_.spr_u201D_.spr_u00B6_ = sprhhca.spr_u203C_;
      }

      try {
         if (!Float.isNaN(this.spr_u2026_)) {
            sprgpba.spr_u203C_.spr_u201D_.spr_u201C_.spr_u203C_ = !Float.isNaN(this.spr_u201D_.getWidth()) && this.spr_u201D_.getWidth() != 0.0F
               ? this.spr_u2026_ / this.spr_u201D_.spr_u25A5__u253E_/* $VF was: spr▥┾ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */()
               : 0.0F;
         }

         if (!Float.isNaN(this.spr_u2031_)) {
            sprgpba.spr_u203C_.spr_u201D_.spr_u2019_.spr_u203C_ = !Float.isNaN(this.spr_u201D_.getHeight()) && this.spr_u201D_.getHeight() != 0.0F
               ? this.spr_u2031_ / this.spr_u201D_.spr_u25A5__u253E_/* $VF was: spr▥┾ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
               : 0.0F;
         }

         if (!Float.isNaN(this.spr_u203C_)) {
            sprgpba.spr_u203C_.spr_u201D_.spr_u00A9_.spr_u203C_ = !Float.isNaN(this.spr_u201D_.getWidth()) && this.spr_u201D_.getWidth() != 0.0F
               ? this.spr_u203C_ / this.spr_u201D_.spr_u25A5__u253E_/* $VF was: spr▥┾ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */()
               : 1.0F;
         }

         if (!Float.isNaN(this.spr_u2018_)) {
            sprgpba.spr_u203C_.spr_u201D_.spr_u2018_.spr_u203C_ = !Float.isNaN(this.spr_u201D_.getHeight()) && this.spr_u201D_.getHeight() != 0.0F
               ? this.spr_u2018_ / this.spr_u201D_.spr_u25A5__u253E_/* $VF was: spr▥┾ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
               : 1.0F;
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }

      if (this.spr_u2020_.spr_u2158__u2539_/* $VF was: spr⅘┹ */()) {
         String s = "http://schemas.openxmlformats.org/drawingml/2006/chart";
         String s1 = this.spr_u201D_.spr_uFEFF__u2014_.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u233E__u253B_/* $VF was: spr⌾┻ */(s);
         sprgpba.spr_u00B6_ = (sprecz)this.spr_u201D_.spr_uFEFF__u2014_.createElement(s1, "spPr", s);
         sprgpba.spr_u00B6_.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
         this.spr_u2020_.spr_u2520__u3020_/* $VF was: spr┠〠 */(sprgpba.spr_u00B6_);
      } else {
         sprgpba.spr_u00B6_ = null;
      }
   }

   public float getLeft() {
      return this.spr_u2026_;
   }

   public float getHeight() {
      return this.spr_u2018_;
   }

   public FormatThreeD getEffect3D() {
      return this.spr_u2020_.getEffect3D();
   }

   public EffectDag getEffect() {
      return this.spr_u2020_.getEffect();
   }

   public void setHeight(float f) {
      this.spr_u2018_ = f;
   }

   public IChartGridLine getLine() {
      return this.spr_u2020_.getLine();
   }

   public void setLeft(float f) {
      this.spr_u2026_ = f;
   }

   public FillFormat getFill() {
      return this.spr_u2020_.getFill();
   }

   public void setTop(float f) {
      this.spr_u2031_ = f;
   }

   public ChartPlotArea(sprgpba sprgpba, sprebca sprebca) throws Exception {
      this.spr_u203C_ = Float.NaN;
      this.spr_u2018_ = Float.NaN;
      this.spr_u201D_ = sprebca;
      if (sprgpba.spr_u203C_ != null && sprgpba.spr_u203C_.spr_u201D_ != null) {
         this.spr_u203C_ = Float.isNaN(sprebca.spr_u25A5__u253E_/* $VF was: spr▥┾ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */())
            ? 0.0F
            : sprgpba.spr_u203C_.spr_u201D_.spr_u00A9_.spr_u203C_ * sprebca.spr_u25A5__u253E_/* $VF was: spr▥┾ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
         this.spr_u2018_ = Float.isNaN(sprebca.spr_u25A5__u253E_/* $VF was: spr▥┾ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */())
            ? 0.0F
            : sprgpba.spr_u203C_.spr_u201D_.spr_u2018_.spr_u203C_ * sprebca.spr_u25A5__u253E_/* $VF was: spr▥┾ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
         this.spr_u2026_ = Float.isNaN(sprebca.spr_u25A5__u253E_/* $VF was: spr▥┾ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */())
            ? 0.0F
            : sprgpba.spr_u203C_.spr_u201D_.spr_u201C_.spr_u203C_ * sprebca.spr_u25A5__u253E_/* $VF was: spr▥┾ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
         this.spr_u2031_ = Float.isNaN(sprebca.spr_u25A5__u253E_/* $VF was: spr▥┾ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */())
            ? 0.0F
            : sprgpba.spr_u203C_.spr_u201D_.spr_u2019_.spr_u203C_ * sprebca.spr_u25A5__u253E_/* $VF was: spr▥┾ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      }

      this.spr_u2020_ = new ChartEffectFormat(sprgpba.spr_u00B6_, this.spr_u201D_);
   }

   public float getWidth() {
      return this.spr_u203C_;
   }

   public void setWidth(float f) {
      this.spr_u203C_ = f;
   }
}
