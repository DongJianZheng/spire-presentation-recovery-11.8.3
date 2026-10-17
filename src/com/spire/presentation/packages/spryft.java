package com.spire.presentation.packages;

import java.util.Iterator;

public class spryft extends sprvzs {
   private sprvrx<sprjit> spr_u2026_;
   private spreft spr_u203C_;
   private sprect spr_u201D_;
   private static final sprusca spr_u2031_;

   public sprjit[] spr_u2501__u2554_/* $VF was: spr━╔ */() {
      sprvrx sprvrx = this.spr_u2026_;
      sprjit[] asprjit = new sprjit[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprjit[])sprvrx.toArray(asprjit);
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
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
               switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     sprjit sprjit = new sprjit(sprlnga);
                     this.spr_u2026_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprjit);
                     break;
                  default:
                     i = 1;
               }
            }
         }
      }
   }

   public spreft spr_u2557__u2555_/* $VF was: spr╗╕ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2026_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprjit)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "cond");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public spryft(sprlnga sprlnga) {
      super(sprlnga);
   }

   static {
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = "cond";
      spr_u2031_ = new sprusca(astring);
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2026_ = new sprvrx<>();
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u201D_ = new sprfjt(this);
      this.spr_u203C_ = new sprdht(this);
   }

   public sprect spr_u2500__u2554_/* $VF was: spr─╔ */() {
      return this.spr_u201D_;
   }

   public spryft() {
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static com.spire.presentation.packages.sprjit spr_u2547__u2555_(com.spire.presentation.packages.spryft arg0) {
      com.spire.presentation.packages.sprjit recoveredValue0 = arg0.spr_u251A__u2554_();
      return recoveredValue0;
   }

   private void spr_u25A8__u2555_(com.spire.presentation.packages.sprjit arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = this.spr_u2026_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).spr_u3028__u00AC_((java.lang.Object)(arg0));
      return;
   }

   public static void spr_u2512__u2554_(com.spire.presentation.packages.spryft arg0, com.spire.presentation.packages.sprjit arg1) {
      arg0.spr_u25A8__u2555_((com.spire.presentation.packages.sprjit)(arg1));
      return;
   }

   private com.spire.presentation.packages.sprjit spr_u251A__u2554_() {
      com.spire.presentation.packages.sprjit recoveredValue1 = new com.spire.presentation.packages.sprjit();
      com.spire.presentation.packages.sprjit recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u2026_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sprjit)(recoveredValue2);
   }
}
