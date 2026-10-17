package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprvrr extends sprbgr implements sproq {
   private sprwvn spr_u2031_ = new sprwvn();

   public spruir spr_u2534_/* $VF was: spr┴ */(int i) {
      return (spruir)this.spr_u2031_.get(i);
   }

   @Override
   public void spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() != 0) {
         Iterator a;
         Iterator iterator1 = a = this.iterator();

         while (iterator1.hasNext()) {
            spruir spruir = (spruir)a.next();
            sprhfr ax = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("cat", "http://schemas.openxmlformats.org/drawingml/2006/diagram");
            iterator1 = a;
            spruir.spr_u203B__u253A_/* $VF was: spr※┺ */(ax);
         }
      }
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }

   public int spr_u250E__u253F_/* $VF was: spr┎┿ */(spruir spruir) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, spruir);
   }

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) {
      sprhfr[] asprhfr;
      sprhfr[] asprhfr2 = asprhfr = sprhfr.spr_u2122__u253C_/* $VF was: spr™┼ */("cat", "http://schemas.openxmlformats.org/drawingml/2006/diagram");
      this.spr_u2031_.clear();
      if (asprhfr2.length != 0) {
         sprhfr[] a = asprhfr;
         int i = asprhfr.length;

         int ax;
         for (int k = ax = 0; k < i; k = ax) {
            sprhfr sprhfrx = a[ax];
            ax++;
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, new spruir(sprhfrx));
         }
      }
   }
}
