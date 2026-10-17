package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprusba {
   public sprhfr spr_u2026_;
   public sprwvn spr_u203C_ = null;
   public sprmyba spr_u201D_;
   public static String spr_u2031_ = "pivotSource";

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u2026_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2026_);
      }

      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      Iterator a;
      Iterator iterator1 = a = this.spr_u203C_.iterator();

      while (iterator1.hasNext()) {
         sprhfr ax = (sprhfr)a.next();
         iterator1 = a;
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(ax);
      }
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      sprhfr sprhfrx;
      if (this.spr_u203C_ != null) {
         sprhfrx = sprhfr;
         this.spr_u203C_.clear();
      } else {
         this.spr_u203C_ = new sprwvn();
         sprhfrx = sprhfr;
      }

      sprhfr[] a;
      int i = (a = sprhfrx.spr_u2122__u253C_/* $VF was: spr™┼ */("extLst", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())).length;

      int ax;
      for (int k = ax = 0; k < i; k = ax) {
         sprhfr sprhfrx__local48_17 = a[ax];
         ax++;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u203C_, sprhfrx__local48_17);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprmyba.spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u201D_ = new sprmyba();
         this.spr_u201D_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      this.spr_u2026_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprqyh.spr_u2156__u201C_/* $VF was: spr⅖“ */("@XF^D\u007fQ\\U"), sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
   }
}
