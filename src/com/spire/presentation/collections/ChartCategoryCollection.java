package com.spire.presentation.collections;

import com.spire.presentation.charts.ChartType;
import com.spire.presentation.charts.entity.CellRange;
import com.spire.presentation.charts.entity.ChartCategory;
import com.spire.presentation.packages.sprebca;
import com.spire.presentation.packages.sprisq;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprzpf;
import java.util.Iterator;

public class ChartCategoryCollection extends sprisq {
   public String spr_u203C_;
   private int spr_u201D_ = 1;
   private sprebca spr_u2031_;

   public void remove(ChartCategory chartcategory) {
      this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().spr_u2527__u00AC_/* $VF was: spr┧¬ */(chartcategory);
   }

   public int indexOf(ChartCategory chartcategory) {
      return this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().indexOf(chartcategory);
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

   @Override
   public void clear() {
      super.clear();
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

   @Override
   public void removeAt(int i) {
      super.removeAt(i);
   }

   public int spr_u252C__u3020_/* $VF was: spr┬〠 */(ChartCategory chartcategory) {
      return this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().spr_u3028__u00AC_/* $VF was: spr〨¬ */(chartcategory);
   }

   public ChartCategoryCollection(sprebca sprebca) {
      this.spr_u203C_ = "";
      this.spr_u2031_ = sprebca;
   }

   public int append(CellRange cellrange) {
      Iterator iterator = this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().iterator();

      while (iterator.hasNext()) {
         ChartCategory a;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(
            (a = (ChartCategory)iterator.next()).getDataRange().spr_u21C7__u3020_/* $VF was: spr⇇〠 */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(),
            cellrange.spr_u21C7__u3020_/* $VF was: spr⇇〠 */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()
         )) {
            a.spr_u2020__u3027_/* $VF was: spr†〧 */(cellrange.spr_u21C7__u3020_/* $VF was: spr⇇〠 */());
            return this.indexOf(a);
         }
      }

      ChartCategory chartcategory1 = new ChartCategory(this.spr_u2031_);
      chartcategory1.spr_u2020__u3027_/* $VF was: spr†〧 */(cellrange.spr_u21C7__u3020_/* $VF was: spr⇇〠 */());
      return this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().spr_u3028__u00AC_/* $VF was: spr〨¬ */(chartcategory1);
   }

   public int spr_u2517__u3020_/* $VF was: spr┗〠 */() {
      return this.spr_u201D_;
   }

   public void spr_u2538__u3020_/* $VF was: spr┸〠 */(int i) {
      this.spr_u201D_ = i;
   }

   public int append(float f) {
      return this.append(f);
   }

   public CellRanges getCategoryLabels() {
      CellRanges cellranges = new CellRanges();
      Iterator a;
      Iterator iterator1 = a = this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().iterator();

      while (iterator1.hasNext()) {
         ChartCategory ax = (ChartCategory)a.next();
         iterator1 = a;
         cellranges.add(new CellRange(ax.spr_u21C7__u3020_/* $VF was: spr⇇〠 */()));
      }

      return cellranges;
   }

   @Override
   public int size() {
      return this.spr_u2546__u2506_/* $VF was: spr╆┆ */().size();
   }

   public int append(String s) {
      return this.append(s);
   }

   public ChartCategory get(int i) {
      return (ChartCategory)this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }

   public void setCategoryLabels(CellRanges cellranges) {
      if (cellranges == null) {
         throw new IllegalArgumentException(sprzpf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001az-~>t+b\u0015z;~5hyx8uyu6oyy<;7n5ww"));
      }

      this.clear();
      Iterator a;
      Iterator iterator1 = a = cellranges.iterator();

      while (iterator1.hasNext()) {
         CellRange ax = (CellRange)a.next();
         iterator1 = a;
         this.append(ax);
      }

      if (this.spr_u2031_.hasLegend()
         && this.spr_u2031_.getChartLegend() != null
         && (
            this.spr_u2031_.getType() == ChartType.PIE
               || this.spr_u2031_.getType() == ChartType.PIE_3_D
               || this.spr_u2031_.getType() == ChartType.PIE_3_D_EXPLODED
               || this.spr_u2031_.getType() == ChartType.PIE_BAR
               || this.spr_u2031_.getType() == ChartType.PIE_EXPLODED
               || this.spr_u2031_.getType() == ChartType.PIE_OF_PIE
               || this.spr_u2031_.getType() == ChartType.DOUGHNUT
               || this.spr_u2031_.getType() == ChartType.DOUGHNUT_EXPLODED
         )) {
         this.spr_u2031_.getChartLegend().setEntrys(cellranges);
      }
   }

   public int append(Object object) throws Exception {
      ChartCategory chartcategory = new ChartCategory(this.spr_u2031_);
      CellRange a = this.spr_u2031_.spr_u2532__u3028_/* $VF was: spr┲〨 */().spr_u2551__u3020_/* $VF was: spr║〠 */().spr_u2529__u3027_/* $VF was: spr┩〧 */();
      a.setValue(object);
      chartcategory.spr_u2020__u3027_/* $VF was: spr†〧 */(a.spr_u21C7__u3020_/* $VF was: spr⇇〠 */());
      return this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().spr_u3028__u00AC_/* $VF was: spr〨¬ */(chartcategory);
   }
}
