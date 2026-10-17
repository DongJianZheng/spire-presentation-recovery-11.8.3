package com.spire.presentation.packages;

import java.util.Iterator;

public class sprtow extends sprvzs {
   private sprsow spr_u2026_;
   private sprqzw spr_u203C_;
   private static final sprusca spr_u201D_;
   private sprvrx<sprorw> spr_u2031_;

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2031_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprorw)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "cxn");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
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
               switch (spr_u201D_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     sprorw sprorw = new sprorw(sprlnga);
                     this.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprorw);
                     break;
                  default:
                     i = 1;
               }
            }
         }
      }
   }

   static {
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = "cxn";
      spr_u201D_ = new sprusca(astring);
   }

   public sprtow(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public sprorw[] spr_u2243__u2581_/* $VF was: spr≃▁ */() {
      sprvrx sprvrx = this.spr_u2031_;
      sprorw[] asprorw = new sprorw[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprorw[])sprvrx.toArray(asprorw);
   }

   public sprsow spr_u2440__u2581_/* $VF was: spr⑀▁ */() {
      return this.spr_u2026_;
   }

   public sprqzw spr_u2508__u2580_/* $VF was: spr┈▀ */() {
      return this.spr_u203C_;
   }

   public sprtow() {
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2031_ = new sprvrx<>();
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2026_ = new sprapw(this);
      this.spr_u203C_ = new sprjrw(this);
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static com.spire.presentation.packages.sprorw spr_u2019__u2581_(com.spire.presentation.packages.sprtow arg0) {
      com.spire.presentation.packages.sprorw recoveredValue0 = arg0.spr_u2534__u2580_();
      return recoveredValue0;
   }

   private void spr_u201D__u2580_(com.spire.presentation.packages.sprorw arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = this.spr_u2031_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).spr_u3028__u00AC_((java.lang.Object)(arg0));
      return;
   }

   public static void spr_u2328__u2581_(com.spire.presentation.packages.sprtow arg0, com.spire.presentation.packages.sprorw arg1) {
      arg0.spr_u201D__u2580_((com.spire.presentation.packages.sprorw)(arg1));
      return;
   }

   private com.spire.presentation.packages.sprorw spr_u2534__u2580_() {
      com.spire.presentation.packages.sprorw recoveredValue1 = new com.spire.presentation.packages.sprorw();
      com.spire.presentation.packages.sprorw recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u2031_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sprorw)(recoveredValue2);
   }
}
