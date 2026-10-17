package com.spire.presentation.charts.entity;

import com.spire.presentation.PptObject;
import com.spire.presentation.charts.ChartMarkerType;
import com.spire.presentation.charts.IChartGridLine;
import com.spire.presentation.drawing.EffectDag;
import com.spire.presentation.drawing.ExtensionList;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FormatThreeD;
import com.spire.presentation.packages.sprdfca;
import com.spire.presentation.packages.sprdvba;
import com.spire.presentation.packages.sprecz;
import com.spire.presentation.packages.sprflba;
import com.spire.presentation.packages.sprfpz;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprjtba;
import com.spire.presentation.packages.sprkzba;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprqpba;
import com.spire.presentation.packages.sprwfca;
import com.spire.presentation.packages.sprxdca;
import com.spire.presentation.packages.sprxrba;
import java.lang.reflect.InvocationTargetException;

public class ChartDataPoint extends PptObject {
   private ChartEffectFormat spr_u2022_;
   private boolean spr_u00AE_;
   public ChartMarkerType spr_u00A9_;
   private int spr_u2019_;
   private int spr_u00B6_;
   private ChartSeriesDataFormat spr_u201C_;
   public sprflba spr_u2018_;
   private ExtensionList spr_u2020_ = new ExtensionList();
   public boolean spr_u2026_;
   public int spr_u203C_;
   public ChartEffectFormat spr_u201D_;
   private boolean spr_u2031_;

   public void spr_u257E__u3020_/* $VF was: spr╾〠 */(sprjtba sprjtba, sprfpz sprfpz) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      sprwfca sprwfca = new sprwfca();
      if (this.spr_u2022_ != null) {
         String s = "http://schemas.openxmlformats.org/drawingml/2006/chart";
         String s1 = sprfpz.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u233E__u253B_/* $VF was: spr⌾┻ */(s);
         sprwfca.spr_u2019_ = (sprecz)sprfpz.createElement(s1, "spPr", s);
         sprwfca.spr_u2019_.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
         this.spr_u2022_.spr_u2520__u3020_/* $VF was: spr┠〠 */(sprwfca.spr_u2019_);
         if (sprwfca.spr_u2019_.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() == 0) {
            sprwfca.spr_u2019_ = null;
         }
      }

      if (this.spr_u2018_ != null) {
         sprwfca.spr_u2031_ = this.spr_u2018_;
      }

      if (this.spr_u00B6_ != 0) {
         sprwfca.spr_u201C_ = new sprxdca();
         sprwfca.spr_u201C_.spr_u2031_ = this.spr_u00B6_;
      }

      if (this.spr_u201D_ != null) {
         String s2 = "http://schemas.openxmlformats.org/drawingml/2006/chart";
         String s3 = sprfpz.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u233E__u253B_/* $VF was: spr⌾┻ */(s2);
         if (sprwfca.spr_u2018_ == null) {
            sprwfca.spr_u2018_ = new sprxrba();
         }

         sprwfca.spr_u2018_.spr_u203C_ = (sprecz)sprfpz.createElement(s3, "spPr", s2);
         sprwfca.spr_u2018_.spr_u203C_.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
         this.spr_u201D_.spr_u2520__u3020_/* $VF was: spr┠〠 */(sprwfca.spr_u2018_.spr_u203C_);
      }

      if (this.spr_u00A9_ != ChartMarkerType.UN_DEFINED) {
         if (sprwfca.spr_u2018_ == null) {
            sprwfca.spr_u2018_ = new sprxrba();
         }

         sprwfca.spr_u2018_.spr_u201D_ = new sprqpba();
         sprwfca.spr_u2018_.spr_u201D_.spr_u201D_ = this.spr_u00A9_;
      }

      if (this.spr_u203C_ != 0) {
         if (sprwfca.spr_u2018_ == null) {
            sprwfca.spr_u2018_ = new sprxrba();
         }

         sprwfca.spr_u2018_.spr_u2026_ = new sprdvba();
         sprwfca.spr_u2018_.spr_u2026_.spr_u2031_ = this.spr_u203C_;
      }

      sprwfca.spr_u00A9_ = new sprdfca();
      sprwfca.spr_u00A9_.spr_u201D_ = this.getIndex();
      sprwfca.spr_u201D_ = new sprkzba();
      sprwfca.spr_u201D_.spr_u201D_ = this.spr_u2031_;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprjtba.spr_u2031_, sprwfca);
   }

   public ChartDataPoint(ChartSeriesDataFormat chartseriesdataformat) {
      this.spr_u00AE_ = true;
      this.spr_u00B6_ = 0;
      this.spr_u2031_ = true;
      this.spr_u00A9_ = ChartMarkerType.UN_DEFINED;
      if (chartseriesdataformat != null) {
         this.spr_u201C_ = chartseriesdataformat;
      }
   }

   public void setSetAsTotal(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   public int getDistance() {
      return this.spr_u00B6_;
   }

   public void isBubble3D(boolean i) {
      this.spr_u00AE_ = (boolean)i;
   }

   public void setMarkerStyle(ChartMarkerType chartmarkertype) {
      this.spr_u00A9_ = chartmarkertype;
   }

   public FormatThreeD getEffect3D() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getEffect3D();
   }

   public boolean spr_u232B__u3020_/* $VF was: spr⌫〠 */() {
      return this.spr_u2026_;
   }

   public EffectDag getEffect() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getEffect();
   }

   public boolean getInvertIfNegative() {
      return this.spr_u2031_;
   }

   public int getMarkerSize() {
      return this.spr_u203C_ == 0 ? this.spr_u201C_.getMarkerSize() : this.spr_u203C_;
   }

   public void setInvertIfNegative(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public ChartEffectFormat spr_u215A__u3020_/* $VF was: spr⅚〠 */() {
      if (this.spr_u2022_ == null) {
         try {
            this.spr_u2022_ = new ChartEffectFormat(null, this.spr_u201C_ == null ? null : this.spr_u201C_.spr_u244A_);
         } catch (Exception exception) {
            exception.printStackTrace();
            return this.spr_u2022_;
         }

         return this.spr_u2022_;
      } else {
         return this.spr_u2022_;
      }
   }

   public void setDistance(int i) {
      this.spr_u00B6_ = i;
   }

   public void spr_u250C__u3020_/* $VF was: spr┌〠 */(sprjtba sprjtba, sprfpz sprfpz) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      sprwfca sprwfca = new sprwfca();
      if (this.spr_u2022_ != null) {
         String s = "http://schemas.microsoft.com/office/drawing/2014/chartex";
         String s1 = sprfpz.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u233E__u253B_/* $VF was: spr⌾┻ */(s);
         sprwfca.spr_u2019_ = (sprhfr)sprfpz.createElement(s1, "spPr", s);
         sprwfca.spr_u2019_.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
         this.spr_u2022_.spr_u2520__u3020_/* $VF was: spr┠〠 */(sprwfca.spr_u2019_);
         if (sprwfca.spr_u2019_.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() == 0) {
            sprwfca.spr_u2019_ = null;
         }
      }

      if (this.spr_u00B6_ != 0) {
         sprwfca.spr_u201C_ = new sprxdca();
         sprwfca.spr_u201C_.spr_u2031_ = this.spr_u00B6_;
      }

      sprwfca.spr_u00A9_ = new sprdfca();
      sprwfca.spr_u00A9_.spr_u201D_ = this.getIndex();
      sprwfca.spr_u201D_ = new sprkzba();
      sprwfca.spr_u201D_.spr_u201D_ = this.spr_u2031_;
      sprjtba.spr_u2031_.add(sprwfca);
   }

   public void spr_u2591__u3020_/* $VF was: spr░〠 */(ChartEffectFormat charteffectformat) {
      this.spr_u2022_ = charteffectformat;
   }

   public ChartDataPoint(ChartSeriesDataFormat chartseriesdataformat, sprwfca sprwfca) {
      this.spr_u00AE_ = true;
      this.spr_u00B6_ = 0;
      this.spr_u2031_ = true;
      this.spr_u00A9_ = ChartMarkerType.UN_DEFINED;
      this.spr_u201C_ = chartseriesdataformat;
      this.spr_u2019_ = sprwfca.spr_u00A9_.spr_u201D_;
      if (sprwfca.spr_u2020_ != null) {
         this.spr_u00AE_ = sprwfca.spr_u2020_.spr_u2031_;
      }

      if (sprwfca.spr_u201C_ != null) {
         this.spr_u00B6_ = sprwfca.spr_u201C_.spr_u2031_;
      }

      if (sprwfca.spr_u201D_ != null) {
         this.spr_u2031_ = sprwfca.spr_u201D_.spr_u201D_;
      }

      if (sprwfca.spr_u2031_ != null) {
         this.spr_u2018_ = sprwfca.spr_u2031_;
      }

      try {
         this.spr_u2022_ = new ChartEffectFormat(sprwfca.spr_u2019_, this.spr_u201C_.spr_u244A_);
         if (sprwfca.spr_u2018_ != null) {
            this.spr_u201D_ = new ChartEffectFormat(sprwfca.spr_u2018_.spr_u203C_, this.spr_u201C_.spr_u244A_);
            if (sprwfca.spr_u2018_.spr_u2026_ != null) {
               this.spr_u203C_ = sprwfca.spr_u2018_.spr_u2026_.spr_u2031_;
            }

            if (sprwfca.spr_u2018_.spr_u201D_ != null) {
               this.spr_u00A9_ = sprwfca.spr_u2018_.spr_u201D_.spr_u201D_;
               return;
            }
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public void setMarkerSize(int i) {
      this.spr_u203C_ = i;
   }

   public FillFormat getFill() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getFill();
   }

   public IChartGridLine getLine() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getLine();
   }

   public ChartEffectFormat getMarkerFill() {
      try {
         if (this.spr_u201D_ == null) {
            this.spr_u201D_ = new ChartEffectFormat(null, this.spr_u201C_ == null ? null : this.spr_u201C_.spr_u244A_);
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }

      return this.spr_u201D_;
   }

   public void setIndex(int i) {
      this.spr_u2019_ = i;
   }

   public int getIndex() {
      return this.spr_u2019_;
   }

   public boolean isBubble3D() {
      return this.spr_u00AE_;
   }

   public ChartMarkerType getMarkerStyle() {
      return this.spr_u00A9_ == ChartMarkerType.UN_DEFINED ? this.spr_u201C_.getMarkerStyle() : this.spr_u00A9_;
   }
}
