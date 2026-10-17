package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprynba {
   public sprhfr spr_u2020_;
   public sprwvn spr_u2026_ = new sprwvn();
   public sprhfr spr_u203C_;
   public sprnpba spr_u201D_;
   public static String spr_u2031_ = "numCache";

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u2020_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("extLst", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u203C_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("formatCode", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u2026_.clear();
      sprhfr[] a;
      int i = (a = sprhfr.spr_u2122__u253C_/* $VF was: spr™┼ */(sprvsba.spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())).length;

      int ax;
      for (int k = ax = 0; k < i; k = ax) {
         sprhfr sprhfrx = a[ax];
         sprvsba axx = new sprvsba();
         axx.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrx);
         ax++;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2026_, axx);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprnpba.spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u201D_ = new sprnpba();
         this.spr_u201D_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u203C_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u203C_);
      }

      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2026_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprvsba)a.next()).spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2020_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2020_);
      }
   }
}
