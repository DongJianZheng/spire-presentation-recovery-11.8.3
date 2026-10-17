package com.spire.presentation.charts.entity;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.ITextFrameProperties;
import com.spire.presentation.charts.IChartGridLine;
import com.spire.presentation.drawing.EffectDag;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FormatThreeD;
import com.spire.presentation.packages.spraqba;
import com.spire.presentation.packages.sprduba;
import com.spire.presentation.packages.sprebca;
import com.spire.presentation.packages.sprecz;
import com.spire.presentation.packages.sprfpz;
import com.spire.presentation.packages.sprltba;
import com.spire.presentation.packages.sprncca;
import com.spire.presentation.packages.sprtnba;
import com.spire.presentation.packages.sprxbca;
import java.lang.reflect.InvocationTargetException;

public class ChartDataTable {
   public ChartEffectFormat spr_u2018_;
   public boolean spr_u2020_;
   public boolean spr_u2026_;
   public sprxbca spr_u203C_;
   public boolean spr_u201D_;
   public boolean spr_u2031_;

   public boolean hasBorders() {
      return this.spr_u2020_;
   }

   public boolean getShowLegendKey() {
      return this.spr_u2031_;
   }

   public void spr_u2519__u3027_/* $VF was: spr┙〧 */(sprncca sprncca, sprebca sprebca) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      if (this.spr_u2018_.spr_u2158__u2539_/* $VF was: spr⅘┹ */()) {
         sprfpz sprfpz = sprebca.spr_uFEFF__u2014_;
         String s = "http://schemas.openxmlformats.org/drawingml/2006/chart";
         String s1 = sprfpz.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u233E__u253B_/* $VF was: spr⌾┻ */(s);
         sprncca.spr_u201C_ = (sprecz)sprfpz.createElement(s1, "spPr", s);
         sprncca.spr_u201C_.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
         this.spr_u2018_.spr_u2520__u3020_/* $VF was: spr┠〠 */(sprncca.spr_u201C_);
      }

      sprncca.spr_u2018_ = new spraqba();
      sprncca.spr_u2018_.spr_u2031_ = this.spr_u201D_;
      sprncca.spr_u00B6_ = new sprltba();
      sprncca.spr_u00B6_.spr_u2031_ = this.spr_u2026_;
      sprncca.spr_u2020_ = new sprtnba();
      sprncca.spr_u2020_.spr_u201D_ = this.spr_u2020_;
      sprncca.spr_u2031_ = new sprduba();
      sprncca.spr_u2031_.spr_u201D_ = this.spr_u2031_;
      if (this.spr_u203C_ != null) {
         sprncca.spr_u2026_ = new sprxbca(null);

         try {
            sprncca.spr_u2026_.spr_u2578__u3027_/* $VF was: spr╸〧 */(this.spr_u203C_);
            return;
         } catch (DocumentEditException documenteditexception) {
            documenteditexception.printStackTrace();
         }
      }
   }

   public ChartDataTable(sprncca sprncca, sprebca sprebca) throws Exception {
      this.spr_u2018_ = new ChartEffectFormat(null, sprebca);
      if (sprncca != null) {
         if (sprncca.spr_u2018_ != null) {
            this.spr_u201D_ = sprncca.spr_u2018_.spr_u2031_;
         }

         if (sprncca.spr_u00B6_ != null) {
            this.spr_u2026_ = sprncca.spr_u00B6_.spr_u2031_;
         }

         if (sprncca.spr_u2031_ != null) {
            this.spr_u2031_ = sprncca.spr_u2031_.spr_u201D_;
         }

         if (sprncca.spr_u2020_ != null) {
            this.spr_u2020_ = sprncca.spr_u2020_.spr_u201D_;
         }

         if (sprncca.spr_u201C_ != null) {
            this.spr_u2018_ = new ChartEffectFormat(sprncca.spr_u201C_, sprebca);
         }

         if (sprncca.spr_u2026_ != null) {
            this.spr_u203C_ = new sprxbca(null);

            try {
               this.spr_u203C_.spr_u2578__u3027_/* $VF was: spr╸〧 */(sprncca.spr_u2026_);
               return;
            } catch (DocumentEditException documenteditexception) {
               documenteditexception.printStackTrace();
            }
         }
      }
   }

   public FillFormat getFill() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getFill();
   }

   public boolean hasVertBorder() {
      return this.spr_u2026_;
   }

   public IChartGridLine getLine() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getLine();
   }

   public FormatThreeD getEffect3D() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getEffect3D();
   }

   public void hasVertBorder(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   public ChartEffectFormat spr_u215A__u3020_/* $VF was: spr⅚〠 */() {
      return this.spr_u2018_;
   }

   public void setShowLegendKey(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public void hasBorders(boolean i) {
      this.spr_u2020_ = (boolean)i;
   }

   public EffectDag getEffect() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getEffect();
   }

   public void hasHorzBorder(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   public boolean hasHorzBorder() {
      return this.spr_u201D_;
   }

   public ITextFrameProperties getText() {
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = new sprxbca(null);
      }

      return this.spr_u203C_;
   }
}
