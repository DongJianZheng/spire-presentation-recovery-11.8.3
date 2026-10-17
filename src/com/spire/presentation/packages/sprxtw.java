package com.spire.presentation.packages;

import java.util.Iterator;

public class sprxtw extends sprvzs {
   private static final sprusca spr_u2026_;
   private spriyw spr_u203C_;
   private sprvrx<sprqyw> spr_u201D_;
   private sprmvw spr_u2031_;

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
               switch (spr_u2026_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     sprqyw sprqyw = new sprqyw(sprlnga);
                     this.spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprqyw);
                     break;
                  default:
                     i = 1;
               }
            }
         }
      }
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprxtw() {
   }

   static {
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = "effectStyle";
      spr_u2026_ = new sprusca(astring);
   }

   public spriyw spr_u2512__u2581_/* $VF was: spr┒▁ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u201D_ = new sprvrx<>();
   }

   public sprxtw(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public sprqyw[] spr_u2046__u2580_/* $VF was: spr⁆▀ */() {
      sprvrx sprvrx = this.spr_u201D_;
      sprqyw[] asprqyw = new sprqyw[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprqyw[])sprvrx.toArray(asprqyw);
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2031_ = new sprhrw(this);
      this.spr_u203C_ = new sprhqw(this);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u201D_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprqyw)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "effectStyle");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprmvw spr_u250C__u2581_/* $VF was: spr┌▁ */() {
      return this.spr_u2031_;
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   private void spr_u2506__u2581_(com.spire.presentation.packages.sprqyw arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = this.spr_u201D_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).spr_u3028__u00AC_((java.lang.Object)(arg0));
      return;
   }

   public static com.spire.presentation.packages.sprqyw spr_u232D__u2580_(com.spire.presentation.packages.sprxtw arg0) {
      com.spire.presentation.packages.sprqyw recoveredValue0 = arg0.spr_u203C__u2581_();
      return recoveredValue0;
   }

   public static void spr_u2026__u2580_(com.spire.presentation.packages.sprxtw arg0, com.spire.presentation.packages.sprqyw arg1) {
      arg0.spr_u2506__u2581_((com.spire.presentation.packages.sprqyw)(arg1));
      return;
   }

   private com.spire.presentation.packages.sprqyw spr_u203C__u2581_() {
      com.spire.presentation.packages.sprqyw recoveredValue1 = new com.spire.presentation.packages.sprqyw();
      com.spire.presentation.packages.sprqyw recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u201D_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sprqyw)(recoveredValue2);
   }
}
