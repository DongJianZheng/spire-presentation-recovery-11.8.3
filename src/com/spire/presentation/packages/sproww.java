package com.spire.presentation.packages;

import java.util.Iterator;

public class sproww extends sprvzs {
   private sprhvw spr_u2026_;
   private static final sprusca spr_u203C_;
   private sprrow spr_u201D_;
   private sprvrx<spraww> spr_u2031_;

   public sproww(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2026_ = new sprszw(this);
      this.spr_u201D_ = new sprrow() {
         @Override
         public void spr_u2031__u2581_/* $VF was: spr‱▁ */(spraww spraww) {
            sproww.this.spr_u2511__u2581_/* $VF was: spr┑▁ */(spraww);
         }
      };
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2031_ = new sprvrx<>();
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public spraww[] spr_u2121__u257F_/* $VF was: spr℡╿ */() {
      sprvrx sprvrx = this.spr_u2031_;
      spraww[] aspraww = new spraww[0];
      boolean flag = true;
      return (com.spire.presentation.packages.spraww[])sprvrx.toArray(aspraww);
   }

   public sprrow spr_u203B__u2580_/* $VF was: spr※▀ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) throws Exception {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         while (i != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */()) {
            if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 15 && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s)) {
               break;
            }

            i = 0;
            if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1) {
               switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     spraww spraww = new spraww(sprlnga);
                     this.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spraww);
                     break;
                  default:
                     i = 1;
               }
            }
         }
      }
   }

   public sproww() {
   }

   public sprhvw spr_u215D__u2580_/* $VF was: spr⅝▀ */() {
      return this.spr_u2026_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2031_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((spraww)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "extraClrScheme");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   static {
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = "extraClrScheme";
      spr_u203C_ = new sprusca(astring);
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   private void spr_u2511__u2581_(com.spire.presentation.packages.spraww arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = this.spr_u2031_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).spr_u3028__u00AC_((java.lang.Object)(arg0));
      return;
   }

   public static com.spire.presentation.packages.spraww spr_u3027__u2580_(com.spire.presentation.packages.sproww arg0) {
      com.spire.presentation.packages.spraww recoveredValue0 = arg0.spr_u00B6__u2580_();
      return recoveredValue0;
   }

   public static void spr_u2595__u2580_(com.spire.presentation.packages.sproww arg0, com.spire.presentation.packages.spraww arg1) {
      arg0.spr_u2511__u2581_((com.spire.presentation.packages.spraww)(arg1));
      return;
   }

   private com.spire.presentation.packages.spraww spr_u00B6__u2580_() {
      com.spire.presentation.packages.spraww recoveredValue1 = new com.spire.presentation.packages.spraww();
      com.spire.presentation.packages.spraww recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u2031_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.spraww)(recoveredValue2);
   }
}
