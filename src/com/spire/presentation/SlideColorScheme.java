package com.spire.presentation;

import com.spire.presentation.drawing.ColorScheme;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprpyq;
import com.spire.presentation.packages.sprzvy;
import java.lang.reflect.InvocationTargetException;

public class SlideColorScheme {
   private ColorScheme spr_u201D_;
   private sprpyq spr_u2031_;

   public void spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfr sprhfr, String s, String s1) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, s1);
      this.spr_u2527__u2539_/* $VF was: spr┧┹ */(sprhfrx);
   }

   public void spr_u250B__u2153_/* $VF was: spr┋⅓ */(sprzvy sprzvy) {
      this.spr_u201D_.spr_u2578__u253B_/* $VF was: spr╸┻ */(sprzvy, this.spr_u2031_);
   }

   public ColorScheme getColorScheme() {
      return this.spr_u201D_;
   }

   public SlideColorScheme(IActivePresentation iactivepresentation) {
      this.spr_u201D_ = new ColorScheme(iactivepresentation);
      this.spr_u2031_ = new sprpyq();
   }

   public sprpyq spr_u2528__u2587_/* $VF was: spr┨▇ */() {
      return this.spr_u2031_;
   }

   public String getName() {
      return this.spr_u201D_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
   }

   public void spr_u2527__u2539_/* $VF was: spr┧┹ */(sprhfr sprhfr) {
      String s = "http://schemas.openxmlformats.org/drawingml/2006/main";
      this.spr_u201D_.spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr, "clrScheme", s);
      this.spr_u2031_.spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr, "clrMap", s);
   }

   public void spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr sprhfr, String s, String s1) {
      sprhfr sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, s1);
      this.spr_u2527__u2539_/* $VF was: spr┧┹ */(sprhfrx);
   }
}
