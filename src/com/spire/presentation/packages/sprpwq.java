package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprpwq extends sprbgr implements sproq {
   public sprwvn spr_u2031_ = new sprwvn();

   @Override
   public void spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprhfr sprhfr) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      Iterator a;
      Iterator iterator1 = a = this.iterator();

      while (iterator1.hasNext()) {
         sprmcr sprmcr = (sprmcr)a.next();
         sprhfr ax = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("adj", "http://schemas.openxmlformats.org/drawingml/2006/diagram");
         iterator1 = a;
         sprmcr.spr_u203B__u253A_/* $VF was: spr※┺ */(ax);
      }

      super.spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprhfr);
   }

   public int spr_u00B6__u253C_/* $VF was: spr¶┼ */(sprmcr sprmcr) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, sprmcr);
   }

   public sprmcr spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprmcr)this.spr_u2031_.get(i);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) throws sprpvaa {
      sprhfr[] asprhfr;
      sprhfr[] asprhfr2 = asprhfr = sprhfr.spr_u2122__u253C_/* $VF was: spr™┼ */("adj", "http://schemas.openxmlformats.org/drawingml/2006/diagram");
      this.spr_u2031_.clear();
      if (asprhfr2.length != 0) {
         sprhfr[] a = asprhfr;
         int i = asprhfr.length;

         int ax;
         for (int k = ax = 0; k < i; k = ax) {
            sprhfr sprhfrx = a[ax];
            ax++;
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, new sprmcr(sprhfrx));
         }

         super.spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr);
      }
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }
}
