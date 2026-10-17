package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprfhr extends sprbgr {
   public static final String spr_u2031_ = "http://schemas.openxmlformats.org/drawingml/2006/main";

   public sprfhr() {
      this.spr_u201D_ = "extLst";
   }

   @Override
   public void spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("ext", "http://schemas.openxmlformats.org/drawingml/2006/main");
      sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("uri", "http://schemas.microsoft.com/office/drawing/2008/diagram");

      Iterator ax;
      for (Iterator iterator1 = ax = this.spr_u203C_.iterator(); iterator1.hasNext(); iterator1 = ax) {
         sprbgr sprbgr = (sprbgr)ax.next();
         String axx = sprbgr.spr_u201D_;
         sprbgr.spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprhfrx.spr_u25A1__u253B_/* $VF was: spr□┻ */(axx, "http://schemas.microsoft.com/office/drawing/2008/diagram"));
      }
   }

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) {
      if (sprhfr.spr_u25CF__u253A_/* $VF was: spr●┺ */() != null
         && sprhfr.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() == 1
         && "ext".equals(sprhfr.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_uFE3B__uFE3C__uFEFF__u2014_/* $VF was: spr︻︼﻿— */(0).spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
         sprhfr = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprhfr.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_uFE3B__uFE3C__uFEFF__u2014_/* $VF was: spr︻︼﻿— */(0), sprhfr.class);
      }

      try {
         super.spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr);
      } catch (sprpvaa sprpvaa) {
         sprpvaa.printStackTrace();
      }
   }
}
