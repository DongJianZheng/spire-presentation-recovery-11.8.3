package com.spire.presentation.packages;

import java.util.Iterator;

public class spregw extends sprvzs {
   private sprutu spr_u2026_;
   private static final sprusca spr_u203C_;
   private sprvrx<sprrhw> spr_u201D_;
   private sprglw spr_u2031_;

   public sprrhw[] spr_u2447__u257F_/* $VF was: spr⑇╿ */() {
      sprvrx sprvrx = this.spr_u201D_;
      sprrhw[] asprrhw = new sprrhw[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprrhw[])sprvrx.toArray(asprrhw);
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public spregw() {
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u201D_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprrhw)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "ln");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2026_ = new sprkdw(this);
      this.spr_u2031_ = new sprdgw(this);
   }

   public spregw(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public sprglw spr_u250B__u257F_/* $VF was: spr┋╿ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u201D_ = new sprvrx<>();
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
                     sprrhw sprrhw = new sprrhw(sprlnga);
                     this.spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprrhw);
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
      astring[0] = "ln";
      spr_u203C_ = new sprusca(astring);
   }

   public sprutu spr_u2557__u254B_/* $VF was: spr╗╋ */() {
      return this.spr_u2026_;
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static void spr_u2590__u257E_(com.spire.presentation.packages.spregw arg0, com.spire.presentation.packages.sprrhw arg1) {
      arg0.spr_u2581__u257F_((com.spire.presentation.packages.sprrhw)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprrhw spr_u252D__u257F_(com.spire.presentation.packages.spregw arg0) {
      com.spire.presentation.packages.sprrhw recoveredValue0 = arg0.spr_u00A9__u2578_();
      return recoveredValue0;
   }

   private void spr_u2581__u257F_(com.spire.presentation.packages.sprrhw arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = this.spr_u201D_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).spr_u3028__u00AC_((java.lang.Object)(arg0));
      return;
   }

   private com.spire.presentation.packages.sprrhw spr_u00A9__u2578_() {
      com.spire.presentation.packages.sprrhw recoveredValue1 = new com.spire.presentation.packages.sprrhw();
      com.spire.presentation.packages.sprrhw recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u201D_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sprrhw)(recoveredValue2);
   }
}
