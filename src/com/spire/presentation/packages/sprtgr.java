package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprtgr extends sprbgr implements sproq {
   private sprwvn spr_u2031_ = new sprwvn();

   public sprtgr() {
      this.spr_u201D_ = "ptLst";
   }

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) throws sprpvaa {
      sprhfr[] asprhfr;
      sprhfr[] asprhfr2 = asprhfr = sprhfr.spr_u2122__u253C_/* $VF was: spr™┼ */("pt", "http://schemas.openxmlformats.org/drawingml/2006/diagram");
      this.spr_u2031_.clear();
      if (asprhfr2.length != 0) {
         sprhfr[] a = asprhfr;
         int i = asprhfr.length;

         int ax;
         for (int k = ax = 0; k < i; k = ax) {
            sprhfr sprhfrx = a[ax];
            ax++;
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, new sprair(sprhfrx));
         }
      }
   }

   public sprair spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprair)this.spr_u2031_.get(i);
   }

   @Override
   public void spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() != 0) {
         Iterator a;
         Iterator iterator1 = a = this.iterator();

         while (iterator1.hasNext()) {
            sprair sprair = (sprair)a.next();
            sprhfr ax = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("pt", "http://schemas.openxmlformats.org/drawingml/2006/diagram");
            iterator1 = a;
            sprair.spr_u25A9__u253B_/* $VF was: spr▩┻ */(ax);
         }
      }
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }

   public int spr_u2522__u253F_/* $VF was: spr┢┿ */(sprair sprair) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, sprair);
   }
}
