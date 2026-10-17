package com.spire.presentation.charts.entity;

import com.spire.presentation.LineDashStyleType;
import com.spire.presentation.PptObject;
import com.spire.presentation.TextLineFormat;
import com.spire.presentation.TextLineStyle;
import com.spire.presentation.charts.IChartGridLine;
import com.spire.presentation.drawing.EffectDag;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.drawing.FormatThreeD;
import com.spire.presentation.packages.sprebca;
import com.spire.presentation.packages.sprgfr;
import com.spire.presentation.packages.sprhfr;
import java.lang.reflect.InvocationTargetException;

public class ChartEffectFormat extends PptObject implements IChartEffectFormat {
   private FormatThreeD spr_u2026_;
   private TextLineFormat spr_u203C_;
   private FillFormat spr_u201D_ = new FillFormat(null);
   private EffectDag spr_u2031_;

   public void spr_u2520__u3020_/* $VF was: spr┠〠 */(sprhfr sprhfr) {
      try {
         this.spr_u201D_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
         this.spr_u203C_.spr_u2153__u253B_/* $VF was: spr⅓┻ */(sprhfr, "ln");
         this.spr_u2031_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
         this.spr_u2026_.spr_u2512__u253A_/* $VF was: spr┒┺ */(sprhfr, true);
      } catch (IllegalAccessException illegalaccessexception) {
         illegalaccessexception.printStackTrace();
      } catch (InvocationTargetException invocationtargetexception) {
         invocationtargetexception.printStackTrace();
      } catch (InstantiationException instantiationexception) {
         instantiationexception.printStackTrace();
      }
   }

   @Override
   public EffectDag getEffect() {
      return this.spr_u2031_;
   }

   @Override
   public FormatThreeD getEffect3D() {
      return this.spr_u2026_;
   }

   public boolean spr_u2158__u2539_/* $VF was: spr⅘┹ */() {
      return this.spr_u201D_.getFillType() != FillFormatType.UN_DEFINED
         || this.spr_u203C_.getStyle() != TextLineStyle.NONE
         || this.spr_u203C_.getDashStyle() != LineDashStyleType.NONE
         || this.spr_u203C_.getFillFormat().getFillType() != FillFormatType.UN_DEFINED
         || this.spr_u2031_.spr_u2158__u2539_/* $VF was: spr⅘┹ */()
         || this.spr_u2026_.spr_u00AC__u253A_/* $VF was: spr¬┺ */(true);
   }

   public ChartEffectFormat(sprhfr sprhfr, sprebca sprebca) {
      this.spr_u203C_ = new TextLineFormat(null);
      this.spr_u2031_ = new EffectDag(null);
      this.spr_u2026_ = new FormatThreeD(null);
      this.spr_u201D_ = new FillFormat(sprebca);
      if (sprhfr != null) {
         this.spr_u201D_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
         this.spr_u203C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("ln", "http://schemas.openxmlformats.org/drawingml/2006/main"));
         this.spr_u2031_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
         this.spr_u2026_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      } else {
         try {
            this.spr_u203C_.getFillFormat().getSolidFillColor().spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u203C_);
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }
   }

   @Override
   public IChartGridLine getLine() {
      return this.spr_u203C_;
   }

   @Override
   public FillFormat getFill() {
      return this.spr_u201D_;
   }

   public ChartEffectFormat() {
      this.spr_u203C_ = new TextLineFormat(null);
      this.spr_u2031_ = new EffectDag(null);
      this.spr_u2026_ = new FormatThreeD(null);
   }
}
