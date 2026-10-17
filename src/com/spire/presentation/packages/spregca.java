package com.spire.presentation.packages;

import com.spire.presentation.charts.IChartGridLine;
import com.spire.presentation.charts.IErrorBarsFormat;
import com.spire.presentation.charts.entity.ChartEffectFormat;
import com.spire.presentation.charts.entity.ChartSeriesDataFormat;
import com.spire.presentation.drawing.FillFormatType;
import java.lang.reflect.InvocationTargetException;

public class spregca implements IErrorBarsFormat {
   public sprwyba spr_u2021_;
   public static String spr_u2022_ = "errBars";
   public sprzyba spr_u00AE_;
   private ChartSeriesDataFormat spr_u00A9_;
   public sprblba spr_u2019_;
   private ChartEffectFormat spr_u00B6_;
   public sprecz spr_u201C_;
   public sprvoba spr_u2018_;
   public sprqwba spr_u2020_;
   private sprebca spr_u2026_;
   public sprvoba spr_u203C_;
   public sprrgca spr_u201D_;
   public sprhfr spr_u2031_;

   @Override
   public int getErrorBarSimType() {
      if (this.spr_u2020_ == null) {
         this.spr_u2020_ = new sprqwba();
      }

      return this.spr_u2020_.spr_u201D_;
   }

   @Override
   public IChartGridLine getLine() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getLine();
   }

   @Override
   public void setErrorBarSimType(int i) {
      if (this.spr_u2020_ == null) {
         this.spr_u2020_ = new sprqwba();
      }

      this.spr_u2020_.spr_u201D_ = i;
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprqwba.spr_u203C_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2020_ = new sprqwba();
         this.spr_u2020_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprwyba.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2021_ = new sprwyba();
         this.spr_u2021_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprzyba.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u00AE_ = new sprzyba();
         this.spr_u00AE_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      this.spr_u2031_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("extLst", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprblba.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2019_ = new sprblba();
         this.spr_u2019_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      this.spr_u201C_ = (sprecz)sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("spPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u00B6_ = new ChartEffectFormat();
      if (this.spr_u201C_ != null) {
         this.spr_u00B6_.spr_u2520__u3020_/* $VF was: spr┠〠 */(this.spr_u201C_);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprrgca.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u201D_ = new sprrgca();
         this.spr_u201D_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprvoba.spr_u2020_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u203C_ = new sprvoba();
         this.spr_u203C_.spr_u25A5__u2539_/* $VF was: spr▥┹ */(sprhfr, sprvoba.spr_u2020_);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprvoba.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2018_ = new sprvoba();
         this.spr_u2018_.spr_u25A5__u2539_/* $VF was: spr▥┹ */(sprhfr, sprvoba.spr_u2031_);
      }
   }

   @Override
   public float getMinusVal() {
      if (this.spr_u2018_ == null) {
         this.spr_u2018_ = new sprvoba();
      }

      sprvsba sprvsba = (sprvsba)this.spr_u2018_.spr_u203C_.spr_u2031_.get(0);
      float f = 0.0F;

      try {
         return Float.parseFloat(sprvsba.spr_u2026_.spr_u201D__u253B_/* $VF was: spr”┻ */());
      } catch (NumberFormatException numberformatexception) {
         numberformatexception.printStackTrace();
         return f;
      }
   }

   @Override
   public float getErrorBarVal() {
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = new sprrgca();
      }

      return this.spr_u201D_.spr_u201D_;
   }

   @Override
   public boolean getErrorBarNoEndCap() {
      if (this.spr_u2019_ == null) {
         this.spr_u2019_ = new sprblba();
      }

      return this.spr_u2019_.spr_u201D_;
   }

   public ChartEffectFormat spr_u215A__u3020_/* $VF was: spr⅚〠 */() {
      if (this.spr_u00B6_ == null) {
         this.spr_u00B6_ = new ChartEffectFormat(null, this.spr_u00A9_ == null ? null : this.spr_u00A9_.spr_u244A_);
      }

      return this.spr_u00B6_;
   }

   public boolean spr_u2023__u2018_/* $VF was: spr‣‘ */() {
      if (this.spr_u2021_ == null) {
         this.spr_u2021_ = new sprwyba();
      }

      return this.spr_u2021_.spr_u203C_ != sprfbca.spr_u2026_.spr_u2540_/* $VF was: spr╀ */();
   }

   public spregca() {
   }

   public void spr_u2535__u3020_/* $VF was: spr┵〠 */(ChartSeriesDataFormat chartseriesdataformat, boolean i) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      this.spr_u00A9_ = chartseriesdataformat;
      if (this.spr_u00A9_ != null && this.spr_u00B6_.getLine().getFillType() != FillFormatType.UN_DEFINED && this.spr_u00B6_.getLine().getFillType() != FillFormatType.NONE) {
         String s;
         String a;
         spregca spregca;
         label30: {
            s = "http://schemas.openxmlformats.org/drawingml/2006/chart";
            a = this.spr_u00A9_.spr_u244A_.spr_uFEFF__u2014_.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u233E__u253B_/* $VF was: spr⌾┻ */(s);
            if (this.spr_u00A9_.spr_u2019_ != null && this.spr_u00A9_.spr_u2019_.spr_u2023__u2018_/* $VF was: spr‣‘ */() == i) {
               if (this.spr_u00B6_.spr_u2158__u2539_/* $VF was: spr⅘┹ */()) {
                  this.spr_u00A9_.spr_u2019_.spr_u201C_ = (sprecz)this.spr_u00A9_.spr_u244A_.spr_uFEFF__u2014_.createElement(a, "spPr", s);
                  this.spr_u00A9_.spr_u2019_.spr_u201C_.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
                  spregca = this;
                  this.spr_u00B6_.spr_u2520__u3020_/* $VF was: spr┠〠 */(this.spr_u00A9_.spr_u2019_.spr_u201C_);
                  break label30;
               }

               this.spr_u00A9_.spr_u2019_.spr_u201C_ = null;
            }

            spregca = this;
         }

         if (spregca.spr_u00A9_.spr_u2326_ != null && this.spr_u00A9_.spr_u2326_.spr_u2023__u2018_/* $VF was: spr‣‘ */() == i) {
            if (this.spr_u00B6_.spr_u2158__u2539_/* $VF was: spr⅘┹ */()) {
               this.spr_u00A9_.spr_u2326_.spr_u201C_ = (sprecz)this.spr_u00A9_.spr_u244A_.spr_uFEFF__u2014_.createElement(a, "spPr", s);
               this.spr_u00A9_.spr_u2326_.spr_u201C_.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
               this.spr_u00B6_.spr_u2520__u3020_/* $VF was: spr┠〠 */(this.spr_u00A9_.spr_u2326_.spr_u201C_);
               return;
            }

            this.spr_u00A9_.spr_u2326_.spr_u201C_ = null;
         }
      }
   }

   @Override
   public void setErrorBarNoEndCap(boolean i) {
      if (this.spr_u2019_ == null) {
         this.spr_u2019_ = new sprblba();
      }

      this.spr_u2019_.spr_u201D_ = (boolean)i;
   }

   @Override
   public void setMinusVal(float f) {
      if (this.spr_u2018_ == null) {
         this.spr_u2018_ = new sprvoba();
         this.spr_u2018_.spr_u203C_ = new sprqtba();
         sprvsba sprvsba = new sprvsba();
         sprvsba.spr_u2031_ = 0;
         sprvsba.spr_u2020_ = "General";
         spregca spregcax;
         if (!Float.isNaN(f) && f != 0.0F) {
            sprvsba.spr_u203C_ = String.valueOf(f);
            spregcax = this;
         } else {
            sprvsba.spr_u203C_ = "1";
            spregcax = this;
         }

         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(spregcax.spr_u2018_.spr_u203C_.spr_u2031_, sprvsba);
      } else {
         this.spr_u2018_.spr_u203C_.spr_u2031_.clear();
         sprvsba a = new sprvsba();
         a.spr_u2031_ = 0;
         a.spr_u2020_ = "General";
         spregca spregca;
         if (!Float.isNaN(f) && f != 0.0F) {
            a.spr_u203C_ = String.valueOf(f);
            spregca = this;
         } else {
            a.spr_u203C_ = "1";
            spregca = this;
         }

         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(spregca.spr_u2018_.spr_u203C_.spr_u2031_, a);
      }
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u2022_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u2021_ != null) {
         this.spr_u2021_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2020_ != null) {
         this.spr_u2020_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u00AE_ != null) {
         this.spr_u00AE_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2019_ != null) {
         this.spr_u2019_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2018_ != null) {
         this.spr_u2018_.spr_u251C__u3020_/* $VF was: spr├〠 */(sprhfr, sprvoba.spr_u2031_);
      }

      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u251C__u3020_/* $VF was: spr├〠 */(sprhfr, sprvoba.spr_u2020_);
      }

      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u201C_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u201C_);
      }

      if (this.spr_u2031_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2031_);
      }
   }

   public void spr_u2591__u3020_/* $VF was: spr░〠 */(ChartEffectFormat charteffectformat) {
      this.spr_u00B6_ = charteffectformat;
   }

   @Override
   public void setErrorBarVal(float f) {
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = new sprrgca();
      }

      if (f > 0.0F) {
         this.spr_u201D_.spr_u201D_ = f;
      } else {
         this.spr_u201D_.spr_u201D_ = 1.0F;
      }
   }

   @Override
   public int getErrorBarvType() {
      if (this.spr_u00AE_ == null) {
         this.spr_u00AE_ = new sprzyba();
      }

      return this.spr_u00AE_.spr_u201D_;
   }

   public spregca(ChartSeriesDataFormat chartseriesdataformat) throws Exception {
      this.spr_u00B6_ = new ChartEffectFormat(this.spr_u201C_, chartseriesdataformat.spr_u244A_);
      this.spr_u00A9_ = chartseriesdataformat;
   }

   @Override
   public void setPlusVal(float f) {
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = new sprvoba();
         this.spr_u203C_.spr_u203C_ = new sprqtba();
         sprvsba sprvsba = new sprvsba();
         sprvsba.spr_u2031_ = 0;
         sprvsba.spr_u2020_ = "General";
         spregca spregcax;
         if (!Float.isNaN(f) && f != 0.0F) {
            sprvsba.spr_u203C_ = String.valueOf(f);
            spregcax = this;
         } else {
            sprvsba.spr_u203C_ = "1";
            spregcax = this;
         }

         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(spregcax.spr_u203C_.spr_u203C_.spr_u2031_, sprvsba);
      } else {
         this.spr_u203C_.spr_u203C_.spr_u2031_.clear();
         sprvsba a = new sprvsba();
         a.spr_u2031_ = 0;
         a.spr_u2020_ = "General";
         spregca spregca;
         if (!Float.isNaN(f) && f != 0.0F) {
            a.spr_u203C_ = String.valueOf(f);
            spregca = this;
         } else {
            a.spr_u203C_ = "1";
            spregca = this;
         }

         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(spregca.spr_u203C_.spr_u203C_.spr_u2031_, a);
      }
   }

   @Override
   public float getPlusVal() {
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = new sprvoba();
      }

      sprvsba sprvsba = (sprvsba)this.spr_u203C_.spr_u203C_.spr_u2031_.get(0);
      float f = 0.0F;

      try {
         return Float.parseFloat(sprvsba.spr_u2026_.spr_u201D__u253B_/* $VF was: spr”┻ */());
      } catch (NumberFormatException numberformatexception) {
         numberformatexception.printStackTrace();
         return f;
      }
   }

   @Override
   public void setErrorBarvType(int i) {
      if (this.spr_u00AE_ == null) {
         this.spr_u00AE_ = new sprzyba();
      }

      this.spr_u00AE_.spr_u201D_ = i;
   }

   public void spr_u2026__u2018_/* $VF was: spr…‘ */(boolean i) {
      if (this.spr_u2021_ == null) {
         this.spr_u2021_ = new sprwyba();
      }

      if (i) {
         this.spr_u2021_.spr_u203C_ = sprfbca.spr_u201D_.spr_u2540_/* $VF was: spr╀ */();
      } else {
         this.spr_u2021_.spr_u203C_ = sprfbca.spr_u2026_.spr_u2540_/* $VF was: spr╀ */();
      }
   }
}
