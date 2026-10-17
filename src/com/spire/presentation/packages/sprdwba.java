package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class sprdwba {
   public static String spr_u2026_ = "strLit";
   public sprnpba spr_u203C_;
   public sprhfr spr_u201D_;
   public sprwvn spr_u2031_ = new sprwvn();

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u2026_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u201D_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("extLst", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      sprhfr[] a;
      if ((a = sprhfr.spr_u2122__u253C_/* $VF was: spr™┼ */(sprbuba.spr_u203C_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())) != null && a.length > 0) {
         sprhfr[] ax = a;
         int i = a.length;

         int axx;
         for (int k = axx = 0; k < i; k = axx) {
            sprhfr sprhfrx = ax[axx];
            sprbuba axxx = new sprbuba();
            axxx.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrx);
            axx++;
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, axxx);
         }
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprnpba.spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u203C_ = new sprnpba();
         this.spr_u203C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u2026_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u201D_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u201D_);
      }

      int a;
      if (this.spr_u2031_ != null && this.spr_u2031_.size() > 0) {
         for (int j = a = 0; j < this.spr_u2031_.size(); j = ++a) {
            sprbuba ax;
            if ((ax = (sprbuba)this.spr_u2031_.get(a)) != null) {
               ax.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
            }
         }
      }

      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }
   }
}
