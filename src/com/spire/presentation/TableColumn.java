package com.spire.presentation;

import com.spire.presentation.packages.sprdgca;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprssja;
import com.spire.presentation.packages.sprsxba;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprxbca;

public final class TableColumn extends CellCollection {
   public static final double spr_u2031_ = 16.4;

   public void adjustColumnByTextWidth() {
      sprdgca a = this.spr_u2020_;
      int i = this.get(0).getFirstColumnIndex();
      sprsxba[][] asprsxba = a.spr_u2247__u2153_/* $VF was: spr≇⅓ */();
      double d0 = 17.489055118110237;
      double d1 = 15.40984251968504;

      int ax;
      for (int i1 = ax = 0; i1 < this.getCount(); i1 = ++ax) {
         Cell axx;
         if ((axx = this.get(ax)).spr_u2042_ == null) {
            if (axx.getTextFrame() != null && !"".equals(axx.getTextFrame().getText())) {
               sprxbca sprxbca = (sprxbca)axx.getTextFrame();

               try {
                  sprxbca.spr_u25A8__u3028_/* $VF was: spr▨〨 */(Float.MAX_VALUE, Float.MAX_VALUE, asprsxba[ax][i], null);
                  double d3;
                  if ((d3 = sprxbca.spr_u2326_.spr_u322D__u20DF__u2013_/* $VF was: spr㈭⃟– */() + axx.getMarginLeft() + axx.getMarginRight()) > d0) {
                     d0 = d3;
                  }
               } catch (Exception exception) {
               }
            }

            if (axx.spr_u00AE_ > 1) {
               ax += axx.spr_u2031_ - 1;
            }
         } else {
            Cell axxx = axx.spr_u2042_;
            if (axx.spr_u2042_.getTextFrame() != null && !"".equals(axxx.getTextFrame().getText())) {
               sprxbca sprxbca = (sprxbca)axx.getTextFrame();

               try {
                  sprxbca.spr_u25A8__u3028_/* $VF was: spr▨〨 */(Float.MAX_VALUE, Float.MAX_VALUE, asprsxba[axxx.getFirstRowIndex()][axxx.getFirstColumnIndex()], null);
                  double d2 = sprxbca.spr_u2326_.spr_u322D__u20DF__u2013_/* $VF was: spr㈭⃟– */();

                  int axxxx;
                  for (int l = axxxx = axxx.getFirstColumnIndex(); l < axxx.getFirstColumnIndex() + axx.spr_u2031_; l = ++axxxx) {
                     if (axxxx != i) {
                        d2 -= a.getColumnsList().get(axxxx).getWidth();
                     }
                  }

                  if ((d2 = d2 + axxx.getMarginRight() + axxx.getMarginLeft()) > d0) {
                     d0 = d2;
                  }
               } catch (Exception exception1) {
               }
            }

            if (axxx.spr_u2031_ > 1) {
               ax += axx.spr_u2031_ - 1;
            }
         }
      }

      try {
         this.setWidth(d0);
      } catch (DocumentEditException documenteditexception) {
      }
   }

   @Override
   public int spr_u201D__u3028_/* $VF was: spr”〨 */(int i) {
      Cell a;
      if ((a = this.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(i)).spr_u252C__u2157_/* $VF was: spr┬⅗ */() != null) {
         a = a.spr_u252C__u2157_/* $VF was: spr┬⅗ */();
         i = this.spr_u2589__u3028_/* $VF was: spr▉〨 */(a.spr_u250B__u2157_/* $VF was: spr┋⅗ */());
      }

      return i + a.getRowSpan() < this.spr_u203C_.size() ? i + a.getRowSpan() : this.spr_u203C_.size() - 1;
   }

   public TableColumn(sprdgca sprdgca, double d0) {
      super(sprdgca);
      this.spr_u201D_ = d0;
   }

   @Override
   public sprtca iterator() {
      return this.spr_u203C_.iterator();
   }

   @Override
   public int spr_u2589__u3028_/* $VF was: spr▉〨 */(double d0) {
      int i = 0;
      int j = this.getCount() + 1;

      while (i < j) {
         int k = (i + j) / 2;
         if (((Cell)this.spr_u203C_.get(k)).spr_u250B__u2157_/* $VF was: spr┋⅗ */() < d0) {
            i = k + 1;
         } else {
            j = k;
         }
      }

      if (i > this.getCount()) {
         i = this.getCount();
      }

      return ((Cell)this.spr_u203C_.get(i)).spr_u250B__u2157_/* $VF was: spr┋⅗ */() >= d0 ? i : this.getCount();
   }

   public double spr_u2533__u3028_/* $VF was: spr┳〨 */(int i) {
      return this.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(i).spr_u250B__u2157_/* $VF was: spr┋⅗ */();
   }

   public double getWidth() {
      TableRow tablerow = (TableRow)this.spr_u2020_.getTableRows().spr_u2031_.get(0);
      return tablerow.spr_u2533__u3028_/* $VF was: spr┳〨 */(tablerow.spr_u2589__u3028_/* $VF was: spr▉〨 */(this.spr_u201D_) + 1) - this.spr_u201D_;
   }

   public TableColumn(sprdgca sprdgca) {
      super(sprdgca);
   }

   public void setWidth(double d0) throws DocumentEditException {
      if (!(d0 <= 3.937007874015748E-5) && !sprssja.spr_u2544__u233C__uFEFF__u2014_/* $VF was: spr╄⌼﻿— */(d0)) {
         d0 = sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(d0 * 12700.0) / 12700.0;
         TableRow a;
         int i = (a = (TableRow)this.spr_u2020_.getTableRows().spr_u2031_.get(0)).spr_u2589__u3028_/* $VF was: spr▉〨 */(this.spr_u201D_);
         double ax;
         if (!(Math.abs(ax = d0 - (a.spr_u2533__u3028_/* $VF was: spr┳〨 */(i + 1) - this.spr_u201D_)) < 3.937007874015748E-5)) {
            int j = this.spr_u2020_.getColumnsList().getCount() + 1;

            int axx;
            for (int l = axx = i + 1; l < j; l = axx) {
               TableColumn tablecolumn1 = (TableColumn)this.spr_u2020_.getColumnsList().spr_u2031_.get(axx);
               axx++;
               tablecolumn1.spr_u201D_ += ax;
            }

            this.spr_u2020_.spr_u2541__u2153_/* $VF was: spr╁⅓ */();
         }
      } else {
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = d0;
         throw new DocumentEditException(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */("{0}", aobject));
      }
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
   }
}
