package com.spire.presentation.charts.entity;

import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprigba;
import com.spire.presentation.packages.sprknba;
import com.spire.presentation.packages.sprolba;

public class CellRange {
   private sprolba spr_u2031_;

   public String getWorksheetName() {
      return this.spr_u25CD__u3020_/* $VF was: spr◍〠 */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
   }

   public int getWorksheetIndex() {
      return this.spr_u25CD__u3020_/* $VF was: spr◍〠 */().spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */();
   }

   public void spr_u00AE__u3004_/* $VF was: spr®〄 */(String s) {
      this.spr_u2031_.spr_u00AE__u3004_/* $VF was: spr®〄 */(s);
   }

   public void setNumberValue(double d0) {
      this.spr_u2031_.spr_u258E__u250F_/* $VF was: spr▎┏ */(d0);
   }

   public void setText(String s) {
      this.spr_u2031_.spr_u25CD__u2506_/* $VF was: spr◍┆ */(s);
      this.spr_u2031_.spr_u253B__u3004_/* $VF was: spr┻〄 */().spr_u00B6_ = true;
      this.spr_u2031_.spr_u00AE_ = true;
   }

   public boolean equals(CellRange cellrange1) {
      return this.spr_u21C7__u3020_/* $VF was: spr⇇〠 */().equals(cellrange1.spr_u21C7__u3020_/* $VF was: spr⇇〠 */());
   }

   public double getNumberValue() {
      return this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */() instanceof Double ? (Double)this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */() : 0.0;
   }

   public int getRow() {
      return this.spr_u2031_.spr_u21AE__u2541_/* $VF was: spr↮╁ */();
   }

   public sprolba spr_u21C7__u3020_/* $VF was: spr⇇〠 */() {
      return this.spr_u2031_;
   }

   public String getText() {
      return this.spr_u2031_.spr_u21AE__u250E_/* $VF was: spr↮┎ */();
   }

   public CellRange(sprolba sprolba) {
      this.spr_u2031_ = sprolba;
   }

   @Override
   public boolean equals(Object object) {
      sprolba a;
      if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprolba.class)) != null) {
         return this.spr_u21C7__u3020_/* $VF was: spr⇇〠 */().equals(a);
      }

      CellRange ax;
      return (ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, CellRange.class)) != null ? this.equals(ax.spr_u21C7__u3020_/* $VF was: spr⇇〠 */()) : super.equals(object);
   }

   public sprknba spr_u25CD__u3020_/* $VF was: spr◍〠 */() {
      return new sprknba(this.spr_u2031_.spr_u253B__u3004_/* $VF was: spr┻〄 */());
   }

   public Object getValue() {
      return this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
   }

   public int getColumn() {
      return this.spr_u2031_.spr_u250E__u2540_/* $VF was: spr┎╀ */();
   }

   public void setValue(Object object) {
      if (this.spr_u2031_.spr_u2583_/* $VF was: spr▃ */() == sprigba.spr_u203C_
         && this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */() != ""
         && (object instanceof Double || object instanceof Integer || object instanceof Float)) {
         object = object.toString();
      }

      CellRange cellrange1;
      label30: {
         label29:
         if (this.spr_u2031_.spr_u2583_/* $VF was: spr▃ */() == sprigba.spr_u201D_ && this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */() != "" && object instanceof String && object != "") {
            try {
               object = Float.parseFloat(object.toString());
            } catch (NumberFormatException numberformatexception) {
               break label29;
            }

            cellrange1 = this;
            break label30;
         }

         cellrange1 = this;
      }

      cellrange1.spr_u2031_.spr_u246B__u2507_/* $VF was: spr⑫┇ */(object);
      this.spr_u2031_.spr_u253B__u3004_/* $VF was: spr┻〄 */().spr_u00B6_ = true;
      this.spr_u2031_.spr_u00AE_ = true;
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }
}
