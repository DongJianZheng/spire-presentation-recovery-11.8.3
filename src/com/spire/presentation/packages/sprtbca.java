package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprtbca implements sproq {
   public sprwvn spr_u201D_ = new sprwvn();
   public static String spr_u2031_ = "lvl";

   @Override
   public sprtca iterator() {
      return this.spr_u201D_.iterator();
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr[] asprhfr;
      sprhfr[] asprhfr2 = asprhfr = sprhfr.spr_u2122__u253C_/* $VF was: spr™┼ */("pt", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u201D_.clear();
      if (asprhfr2.length != 0) {
         sprhfr[] a = asprhfr;
         int i = asprhfr.length;

         int ax;
         for (int k = ax = 0; k < i; k = ax) {
            sprhfr sprhfrx = a[ax];
            ax++;
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201D_, new sprbuba(sprhfrx));
         }
      }
   }

   public sprbuba spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprbuba)this.spr_u201D_.get(i);
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() != 0) {
         Iterator a;
         for (Iterator iterator1 = a = this.iterator(); iterator1.hasNext(); iterator1 = a) {
            ((sprbuba)a.next()).spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
         }
      }
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u201D_.size();
   }

   public int spr_u253F__u3020_/* $VF was: spr┿〠 */(sprbuba sprbuba) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201D_, sprbuba);
   }
}
