package com.spire.presentation.packages;

import java.util.Iterator;

public class sprkzw extends sprvzs {
   private sprmuw spr_u2026_;
   private static final sprusca spr_u203C_;
   private sprcvw spr_u201D_;
   private sprvrx<sprlzw> spr_u2031_;

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u201D_ = new sprbww(this);
      this.spr_u2026_ = new sprmuw() {
         @Override
         public void spr_u2023__u2581_/* $VF was: spr‣▁ */(sprlzw sprlzw) {
            sprkzw.this.spr_u2508__u2581_/* $VF was: spr┈▁ */(sprlzw);
         }
      };
   }

   public sprlzw[] spr_u233E__u2580_/* $VF was: spr⌾▀ */() {
      sprvrx sprvrx = this.spr_u2031_;
      sprlzw[] asprlzw = new sprlzw[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprlzw[])sprvrx.toArray(asprlzw);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2031_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprlzw)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "custClr");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprmuw spr_u06E9__u2580_/* $VF was: spr۩▀ */() {
      return this.spr_u2026_;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2031_ = new sprvrx<>();
   }

   static {
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = "custClr";
      spr_u203C_ = new sprusca(astring);
   }

   public sprkzw() {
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
                     sprlzw sprlzw = new sprlzw(sprlnga);
                     this.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprlzw);
                     break;
                  default:
                     i = 1;
               }
            }
         }
      }
   }

   public sprcvw spr_u222F__u2580_/* $VF was: spr∯▀ */() {
      return this.spr_u201D_;
   }

   public sprkzw(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   private void spr_u2508__u2581_(com.spire.presentation.packages.sprlzw arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = this.spr_u2031_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).spr_u3028__u00AC_((java.lang.Object)(arg0));
      return;
   }

   public static com.spire.presentation.packages.sprlzw spr_uFEFF__u2014__u2580_(com.spire.presentation.packages.sprkzw arg0) {
      com.spire.presentation.packages.sprlzw recoveredValue0 = arg0.spr_u2503__u2581_();
      return recoveredValue0;
   }

   public static void spr_u233A__u2581_(com.spire.presentation.packages.sprkzw arg0, com.spire.presentation.packages.sprlzw arg1) {
      arg0.spr_u2508__u2581_((com.spire.presentation.packages.sprlzw)(arg1));
      return;
   }

   private com.spire.presentation.packages.sprlzw spr_u2503__u2581_() {
      com.spire.presentation.packages.sprlzw recoveredValue1 = new com.spire.presentation.packages.sprlzw();
      com.spire.presentation.packages.sprlzw recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u2031_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sprlzw)(recoveredValue2);
   }
}
