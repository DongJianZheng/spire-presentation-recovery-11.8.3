package com.spire.presentation;

import com.spire.presentation.packages.sprqvaa;
import com.spire.presentation.packages.sprssja;

public final class TabDataEx implements Comparable {
   private TabAlignmentType spr_u201D_;
   private double spr_u2031_;

   public TabDataEx(TabStop tabstop) {
      this.spr_u201D_ = tabstop.getAlignment();
      this.spr_u2031_ = tabstop.getPosition();
   }

   public TabAlignmentType getAlignment() {
      return this.spr_u201D_;
   }

   public double getPosition() {
      return this.spr_u2031_;
   }

   @Override
   public int compareTo(Object object) {
      return sprssja.spr_uFE34__u233E__uFEFF__u2014_/* $VF was: spr︴⌾﻿— */(this.getPosition(), ((sprqvaa)object).spr_u25A6_/* $VF was: spr▦ */());
   }
}
