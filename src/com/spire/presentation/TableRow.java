package com.spire.presentation;

import com.spire.presentation.packages.sprdgca;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprssja;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprvvja;

public final class TableRow extends CellCollection {
   public static final double spr_u203C_ = 9.2;
   private double spr_u2031_;

   @Override
   public sprtca iterator() {
      return super.spr_u203C_.iterator();
   }

   public TableRow(sprdgca sprdgca) {
      super(sprdgca);
   }

   public TableRow(sprdgca sprdgca, double d0, double d1) {
      super(sprdgca);
      this.spr_u201D_ = d0;
      this.spr_u2584__u3028_/* $VF was: spr▄〨 */(d1);
   }

   @Override
   public int spr_u201D__u3028_/* $VF was: spr”〨 */(int i) {
      Cell a;
      if ((a = this.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(i)).spr_u252C__u2157_/* $VF was: spr┬⅗ */() != null) {
         a = a.spr_u252C__u2157_/* $VF was: spr┬⅗ */();
         i = this.spr_u2589__u3028_/* $VF was: spr▉〨 */(a.spr_u2242__u2158_/* $VF was: spr≂⅘ */());
      }

      return i + a.getColSpan() < super.spr_u203C_.size() - 1 ? i + a.getColSpan() : super.spr_u203C_.size() - 1;
   }

   public double getHeight() throws Exception {
      this.spr_u2020_.spr_u06E9__u2540_/* $VF was: spr۩╀ */();
      TableColumn tablecolumn = (TableColumn)this.spr_u2020_.getColumnsList().spr_u2031_.get(0);
      return tablecolumn.spr_u2533__u3028_/* $VF was: spr┳〨 */(tablecolumn.spr_u2589__u3028_/* $VF was: spr▉〨 */(this.spr_u201D_) + 1) - this.spr_u201D_;
   }

   public double spr_u2587__u3027_/* $VF was: spr▇〧 */() throws Exception {
      TableColumn tablecolumn = (TableColumn)this.spr_u2020_.getColumnsList().spr_u2031_.get(0);
      return tablecolumn.spr_u2533__u3028_/* $VF was: spr┳〨 */(tablecolumn.spr_u2589__u3028_/* $VF was: spr▉〨 */(this.spr_u201D_) + 1) - this.spr_u201D_;
   }

   public void spr_u2579__u3027_/* $VF was: spr╹〧 */(double d0) {
      d0 = sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(d0 * 12700.0) / 12700.0;
      TableColumn a;
      int ax = (a = this.spr_u2020_.getColumnsList().get(0)).spr_u2589__u3028_/* $VF was: spr▉〨 */(this.spr_u201D_);
      this.spr_u2020_.spr_u21C7__u3028_/* $VF was: spr⇇〨 */(ax + 1, this.spr_u2031_ - d0);
      TableRow axx = a.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(ax + 1).spr_u322E__u20DE__u2157_/* $VF was: spr㈮⃞⅗ */();
      axx.spr_u201D_ = this.spr_u201D_ + this.spr_u2031_;
      this.spr_u2031_ = d0;

      int axxx;
      for (int k = axxx = 0; k < this.getCount(); k = axxx) {
         Cell cell = this.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(axxx);
         Cell cell1 = null;
         TableRow tablerow2;
         if (cell.spr_u252C__u2157_/* $VF was: spr┬⅗ */() == null) {
            cell1 = cell;
            tablerow2 = axx;
            cell1.spr_u00AE_++;
         } else {
            if ((cell1 = cell.spr_u252C__u2157_/* $VF was: spr┬⅗ */()).spr_u2155__u2157_/* $VF was: spr⅕⅗ */() == cell.spr_u2155__u2157_/* $VF was: spr⅕⅗ */()) {
               cell1.spr_u00AE_++;
            }

            tablerow2 = axx;
         }

         tablerow2.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(axxx++).spr_u2042_ = cell1;
      }
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
   }

   public void setHeight(double d0) {
      TableColumn a;
      int i = (a = (TableColumn)this.spr_u2020_.getColumnsList().spr_u2031_.get(0)).spr_u2589__u3028_/* $VF was: spr▉〨 */(this.spr_u201D_);
      double ax;
      if (!(
         Math.abs(ax = (d0 = sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(d0 * 12700.0) / 12700.0) - (a.spr_u2533__u3028_/* $VF was: spr┳〨 */(i + 1) - this.spr_u201D_))
            < 7.874015748031496E-5
      )) {
         int axx = this.spr_u2020_.getTableRows().getCount() + 1;
         this.spr_u2031_ = d0;

         int axxx;
         for (int l = axxx = i + 1; l < axx; l = axxx) {
            TableRow tablerow1 = (TableRow)this.spr_u2020_.getTableRows().spr_u2031_.get(axxx);
            axxx++;
            tablerow1.spr_u201D_ += ax;
         }

         this.spr_u2020_.spr_u257F__u3028_/* $VF was: spr╿〨 */(i, (float)ax);
      }
   }

   @Override
   public int spr_u2589__u3028_/* $VF was: spr▉〨 */(double d0) {
      int i = 0;
      int j = this.getCount();

      while (i < j) {
         int k = (i + j) / 2;
         if (((Cell)super.spr_u203C_.get(k)).spr_u2242__u2158_/* $VF was: spr≂⅘ */() < d0) {
            i = k + 1;
         } else {
            j = k;
         }
      }

      if (i > super.spr_u203C_.size() - 1) {
         i = super.spr_u203C_.size() - 1;
      }

      return ((Cell)super.spr_u203C_.get(i)).spr_u2242__u2158_/* $VF was: spr≂⅘ */() >= d0 ? i : -1;
   }

   public double spr_u2533__u3028_/* $VF was: spr┳〨 */(int i) {
      return this.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(i).spr_u2242__u2158_/* $VF was: spr≂⅘ */();
   }

   public void spr_u2584__u3028_/* $VF was: spr▄〨 */(double d0) {
      TableRow tablerow1;
      if (d0 >= 2.0 && !sprssja.spr_u2544__u233C__uFEFF__u2014_/* $VF was: spr╄⌼﻿— */(d0)) {
         tablerow1 = this;
         this.spr_u2031_ = d0;
      } else {
         tablerow1 = this;
         this.spr_u2031_ = 0.0;
      }

      tablerow1.spr_u2020_.spr_u2541__u2153_/* $VF was: spr╁⅓ */();
   }

   public double spr_u2019__u3028_/* $VF was: spr’〨 */() {
      return this.spr_u2031_;
   }
}
