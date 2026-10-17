package com.spire.presentation.packages;

import java.util.Iterator;

public class sprrtw extends sprvzs {
   private static final sprusca spr_u2026_;
   private sprvrx<sprgyw> spr_u203C_;
   private sprvww spr_u201D_;
   private sprxqw spr_u2031_;

   public sprrtw(sprlnga sprlnga) throws Exception {
      super(sprlnga);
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
               switch (spr_u2026_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     sprgyw sprgyw = new sprgyw(sprlnga);
                     this.spr_u203C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprgyw);
                     break;
                  default:
                     i = 1;
               }
            }
         }
      }
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u203C_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprgyw)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "ds");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprrtw() {
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprxqw spr_uFE3C__u2580_/* $VF was: spr︼▀ */() {
      return this.spr_u2031_;
   }

   public sprvww spr_u252A__u2580_/* $VF was: spr┪▀ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2031_ = new sprhxw(this);
      this.spr_u201D_ = new sprbqw(this);
   }

   static {
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = "ds";
      spr_u2026_ = new sprusca(astring);
   }

   public sprgyw[] spr_u2120__u2580_/* $VF was: spr℠▀ */() {
      sprvrx sprvrx = this.spr_u203C_;
      sprgyw[] asprgyw = new sprgyw[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprgyw[])sprvrx.toArray(asprgyw);
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u203C_ = new sprvrx<>();
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   private void spr_u2510__u2581_(com.spire.presentation.packages.sprgyw arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = this.spr_u203C_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).spr_u3028__u00AC_((java.lang.Object)(arg0));
      return;
   }

   public static com.spire.presentation.packages.sprgyw spr_u00AC__u2580_(com.spire.presentation.packages.sprrtw arg0) {
      com.spire.presentation.packages.sprgyw recoveredValue0 = arg0.spr_u2509__u2581_();
      return recoveredValue0;
   }

   public static void spr_u2593__u2580_(com.spire.presentation.packages.sprrtw arg0, com.spire.presentation.packages.sprgyw arg1) {
      arg0.spr_u2510__u2581_((com.spire.presentation.packages.sprgyw)(arg1));
      return;
   }

   private com.spire.presentation.packages.sprgyw spr_u2509__u2581_() {
      com.spire.presentation.packages.sprgyw recoveredValue1 = new com.spire.presentation.packages.sprgyw();
      com.spire.presentation.packages.sprgyw recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u203C_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sprgyw)(recoveredValue2);
   }
}
