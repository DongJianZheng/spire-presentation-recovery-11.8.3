package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class sprvor extends sprbgr implements sprtca {
   private sprwvn spr_u2031_ = new sprwvn();

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) {
      sprhfr[] asprhfr;
      sprhfr[] asprhfr2 = asprhfr = sprhfr.spr_u2122__u253C_/* $VF was: spr™┼ */("cxn", "http://schemas.openxmlformats.org/drawingml/2006/diagram");
      this.spr_u2031_.clear();
      if (asprhfr2.length != 0) {
         sprhfr[] a = asprhfr;
         int i = asprhfr.length;

         int ax;
         for (int k = ax = 0; k < i; k = ax) {
            sprhfr sprhfrx = a[ax];
            ax++;
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, new sprkkr(sprhfrx));
         }
      }
   }

   @Override
   public Object next() {
      return null;
   }

   public com.spire.presentation.packages.sprkkr spr_u2121__u253E_(com.spire.presentation.packages.sprvgr arg0, com.spire.presentation.packages.sprair arg1, com.spire.presentation.packages.sprair arg2, java.lang.String arg3) {
      com.spire.presentation.packages.sprkkr recoveredValue2 = new com.spire.presentation.packages.sprkkr((com.spire.presentation.packages.sprvgr)(arg0), (java.lang.Class)((((java.lang.Object)(arg0)).getClass())));
      com.spire.presentation.packages.sprkkr recoveredValue3 = recoveredValue2;
      ((com.spire.presentation.packages.sprkkr)(recoveredValue3)).spr_u222E__u253F_((com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprvor)(this));
      ((com.spire.presentation.packages.sprkkr)(recoveredValue3)).spr_u2326__u2540_((com.spire.presentation.packages.sprair)(arg2), (com.spire.presentation.packages.sprvor)(this));
      ((com.spire.presentation.packages.sprkkr)(recoveredValue3)).spr_u3028__u253E_((java.lang.String)(arg3));
      com.spire.presentation.packages.sprwvn recoveredValue4 = this.spr_u2031_;
      int recoveredValue5 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue4), (java.lang.Object)(recoveredValue3));
      return (com.spire.presentation.packages.sprkkr)(recoveredValue3);
   }

   public int spr_u2122__u253F_/* $VF was: spr™┿ */(sprkkr sprkkr) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, sprkkr);
   }

   public sprkkr spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprkkr)this.spr_u2031_.get(i);
   }

   @Override
   public boolean hasNext() {
      return false;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
   }

   @Override
   public void remove() {
   }

   @Override
   public void spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() != 0) {
         int a;
         for (int j = a = 0; j < this.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = a) {
            sprkkr sprkkr = this.spr_u2534_/* $VF was: spr┴ */(a);
            sprhfr ax = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("cxn", "http://schemas.openxmlformats.org/drawingml/2006/diagram");
            a++;
            sprkkr.spr_u203B__u253A_/* $VF was: spr※┺ */(ax);
         }
      }
   }

   public sprvor() {
      this.spr_u201D_ = "cxnLst";
   }

   public sprkkr spr_u25A6__u253F_/* $VF was: spr▦┿ */(String s, int i, int j, sprvgr sprvgr) {
      int a;
      for (int l = a = 0; l < this.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); l = ++a) {
         sprkkr sprkkr = this.spr_u2534_/* $VF was: spr┴ */(a);
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, sprkkr.spr_u2026_) && sprkkr.spr_u00B6_ == sprvgr && (i == -1 || i == sprkkr.spr_u00A9_) && (j == -1 || j == sprkkr.spr_u203C_)) {
            return sprkkr;
         }
      }

      return null;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }
}
