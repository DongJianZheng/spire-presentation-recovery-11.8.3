package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprakr extends sprbgr implements sproq {
   private sprwvn spr_u2031_ = new sprwvn();

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }

   @Override
   public void spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() != 0) {
         sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("colorsDefHdrLst", "http://schemas.openxmlformats.org/drawingml/2006/diagram");
         Iterator a;
         Iterator iterator1 = a = this.iterator();

         while (iterator1.hasNext()) {
            sprrir sprrir = (sprrir)a.next();
            sprhfr ax = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(
               sprlxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y/V/H3~%\\\b^2"), "http://schemas.openxmlformats.org/drawingml/2006/diagram"
            );
            iterator1 = a;
            sprrir.spr_u25A9__u253B_/* $VF was: spr▩┻ */(ax);
         }
      }
   }

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) throws sprpvaa {
      sprhfr[] asprhfr;
      sprhfr[] asprhfr2 = asprhfr = sprhfr.spr_u2122__u253C_/* $VF was: spr™┼ */(
         sprmxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b|\u0004|\u001a`,v\u000e[\fa"), "http://schemas.openxmlformats.org/drawingml/2006/diagram"
      );
      this.spr_u2031_.clear();
      if (asprhfr2.length != 0) {
         sprhfr[] a = asprhfr;
         int i = asprhfr.length;

         int ax;
         for (int k = ax = 0; k < i; k = ax) {
            sprhfr sprhfrx = a[ax];
            ax++;
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, new sprrir(sprhfrx));
         }
      }
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public int spr_u2154__u253F_/* $VF was: spr⅔┿ */(sprrir sprrir) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, sprrir);
   }

   public sprrir spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprrir)this.spr_u2031_.get(i);
   }
}
