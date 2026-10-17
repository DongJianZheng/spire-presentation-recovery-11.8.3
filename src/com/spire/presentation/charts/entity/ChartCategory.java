package com.spire.presentation.charts.entity;

import com.spire.presentation.PptObject;
import com.spire.presentation.packages.sprebca;
import com.spire.presentation.packages.sprolba;

public class ChartCategory extends PptObject {
   private sprebca spr_u2026_;
   private int spr_u203C_ = 1;
   public boolean spr_u201D_ = false;
   private sprolba spr_u2031_;

   public void spr_u2020__u3027_/* $VF was: spr†〧 */(sprolba sprolba) {
      this.spr_u2031_ = sprolba;
   }

   public ChartCategory(sprebca sprebca) {
      this.spr_u2026_ = sprebca;
   }

   public int spr_u203C__u2508_/* $VF was: spr‼┈ */() {
      return this.spr_u203C_;
   }

   public void spr_u2546__u2510_/* $VF was: spr╆┐ */(int i) {
      this.spr_u203C_ = i;
   }

   public CellRange getDataRange() {
      return new CellRange(this.spr_u2031_);
   }

   public void setDataRange(CellRange cellrange) {
      this.spr_u2031_ = cellrange.spr_u21C7__u3020_/* $VF was: spr⇇〠 */();
   }

   public sprolba spr_u21C7__u3020_/* $VF was: spr⇇〠 */() {
      return this.spr_u2031_;
   }
}
