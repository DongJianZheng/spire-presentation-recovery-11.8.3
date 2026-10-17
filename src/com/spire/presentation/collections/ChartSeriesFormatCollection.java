package com.spire.presentation.collections;

import com.spire.presentation.charts.ChartMarkerType;
import com.spire.presentation.charts.ChartType;
import com.spire.presentation.charts.entity.CellRange;
import com.spire.presentation.charts.entity.ChartSeriesDataFormat;
import com.spire.presentation.packages.sprebca;
import com.spire.presentation.packages.sprhrc;
import com.spire.presentation.packages.sprisq;
import com.spire.presentation.packages.sprwkh;
import com.spire.presentation.packages.sprwvn;
import java.util.Iterator;

public class ChartSeriesFormatCollection extends sprisq {
   private sprebca spr_u2031_;

   public void remove(ChartSeriesDataFormat chartseriesdataformat) {
      this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().spr_u2527__u00AC_/* $VF was: spr┧¬ */(chartseriesdataformat);
   }

   @Override
   public int getCapacity() {
      com.spire.presentation.packages.sprwvn recoveredValue0 = ((com.spire.presentation.packages.sprisq)(this)).spr_u2031_;
      if (recoveredValue0 != null) {
         com.spire.presentation.packages.sprwvn recoveredValue1 = ((com.spire.presentation.packages.sprisq)(this)).spr_u2031_;
         int recoveredValue2 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1)).spr_u232D__u2507_();
         return (int)(recoveredValue2);
      } else {
         com.spire.presentation.packages.sprwvn recoveredValue4 = new com.spire.presentation.packages.sprwvn();
         ((com.spire.presentation.packages.sprisq)(this)).spr_u2031_ = recoveredValue4;
         com.spire.presentation.packages.sprwvn recoveredValue5 = ((com.spire.presentation.packages.sprisq)(this)).spr_u2031_;
         int recoveredValue6 = ((com.spire.presentation.packages.sprwvn)(recoveredValue5)).spr_u232D__u2507_();
         return (int)(recoveredValue6);
      }
   }

   public ChartSeriesFormatCollection(sprebca sprebca) {
      this.spr_u2031_ = sprebca;
   }

   public int spr_u2514__u3020_/* $VF was: spr└〠 */(CellRange cellrange, ChartType charttype) throws Exception {
      Iterator iterator = this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().iterator();

      while (iterator.hasNext()) {
         Object a;
         if (((ChartSeriesDataFormat)(a = iterator.next())).spr_u222D_.spr_u201D_.size() == 1 && ((ChartSeriesDataFormat)a).spr_u222D_.get(0).equals(cellrange)) {
            return this.indexOf(a);
         }
      }

      ChartSeriesDataFormat chartseriesdataformat = new ChartSeriesDataFormat(this.spr_u2031_, null, charttype);
      if (charttype != null && !charttype.toString().contains(sprhrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018M\u0007G\u0010^\u0006"))) {
         chartseriesdataformat.setMarkerStyle(ChartMarkerType.NONE);
      }

      if (chartseriesdataformat.getDataLabels() == null) {
         chartseriesdataformat.spr_u2444__u3027_/* $VF was: spr⑄〧 */(new ChartDataLabelCollection(chartseriesdataformat));
      }

      chartseriesdataformat.spr_u222D_.spr_u2031_ = this.spr_u2031_;
      chartseriesdataformat.spr_u2031_.spr_u2031_ = this.spr_u2031_;
      chartseriesdataformat.spr_u00A7_.spr_u2031_ = this.spr_u2031_;
      chartseriesdataformat.spr_u21A1_.spr_u2031_ = this.spr_u2031_;
      chartseriesdataformat.spr_u2042_.spr_u2031_ = this.spr_u2031_;
      chartseriesdataformat.getNamedRange().add(cellrange);
      return this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().spr_u3028__u00AC_/* $VF was: spr〨¬ */(chartseriesdataformat);
   }

   public int append(CellRange cellrange) throws Exception {
      return this.spr_u2514__u3020_/* $VF was: spr└〠 */(cellrange, this.spr_u2031_.getType());
   }

   @Override
   public void removeAt(int i) {
      super.removeAt(i);
   }

   public int indexOf(ChartSeriesDataFormat chartseriesdataformat) {
      return this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().indexOf(chartseriesdataformat);
   }

   @Override
   public void setCapacity(int arg0) {
      com.spire.presentation.packages.sprwvn recoveredValue0 = ((com.spire.presentation.packages.sprisq)(this)).spr_u2031_;
      if (recoveredValue0 != null) {
         com.spire.presentation.packages.sprwvn recoveredValue1 = ((com.spire.presentation.packages.sprisq)(this)).spr_u2031_;
         ((com.spire.presentation.packages.sprwvn)(recoveredValue1)).spr_u233E__u2507_((int)(arg0));
         return;
      } else {
         com.spire.presentation.packages.sprwvn recoveredValue3 = new com.spire.presentation.packages.sprwvn();
         ((com.spire.presentation.packages.sprisq)(this)).spr_u2031_ = recoveredValue3;
         com.spire.presentation.packages.sprwvn recoveredValue4 = ((com.spire.presentation.packages.sprisq)(this)).spr_u2031_;
         ((com.spire.presentation.packages.sprwvn)(recoveredValue4)).spr_u233E__u2507_((int)(arg0));
         return;
      }
   }

   public int append(Object object) throws Exception {
      return this.spr_u2156__u3020_/* $VF was: spr⅖〠 */(object, this.spr_u2031_.getType());
   }

   public int append(String s) throws Exception {
      return this.spr_u2156__u3020_/* $VF was: spr⅖〠 */(s, this.spr_u2031_.getType());
   }

   public int spr_u2544__u3020_/* $VF was: spr╄〠 */(ChartSeriesDataFormat chartseriesdataformat) {
      return this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().spr_u3028__u00AC_/* $VF was: spr〨¬ */(chartseriesdataformat);
   }

   @Override
   public void clear() {
      super.clear();
   }

   public ChartSeriesDataFormat get(int i) {
      return (ChartSeriesDataFormat)this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }

   public CellRanges getSeriesLabel() {
      CellRanges cellranges = new CellRanges();
      Iterator iterator = this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().iterator();

      while (iterator.hasNext()) {
         Object a;
         if (((ChartSeriesDataFormat)(a = iterator.next())).spr_u222D_.spr_u201D_.size() == 1) {
            cellranges.add(((ChartSeriesDataFormat)a).spr_u222D_.get(0));
         }
      }

      return cellranges;
   }

   public int append(float f) throws Exception {
      return this.spr_u2156__u3020_/* $VF was: spr⅖〠 */(f, this.spr_u2031_.getType());
   }

   @Override
   public int size() {
      return this.spr_u2546__u2506_/* $VF was: spr╆┆ */().size();
   }

   public void setSeriesLabel(CellRanges cellranges) throws Exception {
      if (cellranges == null) {
         throw new IllegalArgumentException(sprwkh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eO4[=]xM9@x@7ZxL=\u000e6[4B"));
      }

      this.clear();
      Iterator a;
      Iterator iterator1 = a = cellranges.iterator();

      while (iterator1.hasNext()) {
         CellRange ax = (CellRange)a.next();
         iterator1 = a;
         this.append(ax);
      }

      if (this.spr_u2031_.getType() == ChartType.PARETO) {
         ChartSeriesDataFormat chartseriesdataformat = new ChartSeriesDataFormat(this.spr_u2031_, null, this.spr_u2031_.getType());
         chartseriesdataformat.spr_u233B_ = "paretoLine";
         this.spr_u2544__u3020_/* $VF was: spr╄〠 */(chartseriesdataformat);
      }

      if (this.spr_u2031_.hasLegend()
         && this.spr_u2031_.getChartLegend() != null
         && this.spr_u2031_.getType() != ChartType.PIE
         && this.spr_u2031_.getType() != ChartType.PIE_3_D
         && this.spr_u2031_.getType() != ChartType.PIE_3_D_EXPLODED
         && this.spr_u2031_.getType() != ChartType.PIE_BAR
         && this.spr_u2031_.getType() != ChartType.PIE_EXPLODED
         && this.spr_u2031_.getType() != ChartType.PIE_OF_PIE
         && this.spr_u2031_.getType() != ChartType.DOUGHNUT
         && this.spr_u2031_.getType() != ChartType.DOUGHNUT_EXPLODED) {
         this.spr_u2031_.getChartLegend().setEntrys(cellranges);
      }
   }

   public int spr_u2156__u3020_/* $VF was: spr⅖〠 */(Object object, ChartType charttype) throws Exception {
      CellRange a = this.spr_u2031_.spr_u2532__u3028_/* $VF was: spr┲〨 */().spr_u2551__u3020_/* $VF was: spr║〠 */().spr_u2529__u3027_/* $VF was: spr┩〧 */();
      a.setValue(object);
      return this.spr_u2514__u3020_/* $VF was: spr└〠 */(a, charttype);
   }
}
