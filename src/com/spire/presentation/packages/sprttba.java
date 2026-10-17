package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class sprttba {
   public sprnpba spr_u2026_;
   public static String spr_u203C_ = "multiLvlStrCache";
   public sprhfr spr_u201D_;
   public sprwvn spr_u2031_ = new sprwvn();

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u203C_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u201D_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("extLst", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());

      sprhfr[] a;
      int ax;
      for (int j = ax = (a = sprhfr.spr_u2122__u253C_/* $VF was: spr™┼ */(sprtbca.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())).length - 1; j >= 0; j = ax) {
         sprtbca axx = new sprtbca();
         axx.spr_u2504__u2538_/* $VF was: spr┄┸ */(a[ax]);
         ax--;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, axx);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprnpba.spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2026_ = new sprnpba();
         this.spr_u2026_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u203C_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u2026_ != null) {
         this.spr_u2026_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      int a;
      for (int j = a = this.spr_u2031_.size() - 1; j >= 0; j = a) {
         Object object = this.spr_u2031_.get(a);
         a--;
         ((sprtbca)object).spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u201D_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u201D_);
      }
   }
}
