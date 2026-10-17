package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprhlba implements sproq {
   public static String spr_u201D_ = "pivotFmts";
   private sprwvn spr_u2031_ = new sprwvn();

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      sprhfr[] asprhfr;
      sprhfr[] asprhfr2 = asprhfr = sprhfr.spr_u2122__u253C_/* $VF was: spr™┼ */("pivotFmt", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u2031_.clear();
      if (asprhfr2.length != 0) {
         sprhfr[] a = asprhfr;
         int i = asprhfr.length;

         int ax;
         for (int k = ax = 0; k < i; k = ++ax) {
            sprhfr sprhfrx = a[ax];

            try {
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, new sprhqba(sprhfrx));
            } catch (DocumentEditException documenteditexception) {
               documenteditexception.printStackTrace();
            }
         }
      }
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public sprhqba spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprhqba)this.spr_u2031_.get(i);
   }

   public int spr_u2518__u3027_/* $VF was: spr┘〧 */(sprhqba sprhqba) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, sprhqba);
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() != 0) {
         Iterator a;
         Iterator iterator1 = a = this.iterator();

         while (iterator1.hasNext()) {
            sprhqba ax = (sprhqba)a.next();
            sprhfr axx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("pivotFmt", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
            iterator1 = a;
            ax.spr_u2021__u2539_/* $VF was: spr‡┹ */(axx);
         }
      }
   }
}
