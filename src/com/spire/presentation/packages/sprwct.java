package com.spire.presentation.packages;

import java.util.Iterator;

public class sprwct extends sprvzs {
   private spryjt spr_u2026_;
   private static final sprusca spr_u203C_;
   private sprlit spr_u201D_;
   private sprvrx<sprxht> spr_u2031_;

   public sprxht[] spr_u2109__u2555_/* $VF was: spr℉╕ */() {
      sprvrx sprvrx = this.spr_u2031_;
      sprxht[] asprxht = new sprxht[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprxht[])sprvrx.toArray(asprxht);
   }

   static {
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = "tav";
      spr_u203C_ = new sprusca(astring);
   }

   public sprwct() {
   }

   public spryjt spr_u250F__u2555_/* $VF was: spr┏╕ */() {
      return this.spr_u2026_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u201D_ = new sprdet(this);
      this.spr_u2026_ = new sprhbt(this);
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
               switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     sprxht sprxht = new sprxht(sprlnga);
                     this.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprxht);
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

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2031_ = new sprvrx<>();
   }

   public sprlit spr_u2555__u2555_/* $VF was: spr╕╕ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2031_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprxht)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "tav");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprwct(sprlnga sprlnga) {
      super(sprlnga);
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   private void spr_u2476__u2554_(com.spire.presentation.packages.sprxht arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = this.spr_u2031_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).spr_u3028__u00AC_((java.lang.Object)(arg0));
      return;
   }

   public static void spr_u250E__u2555_(com.spire.presentation.packages.sprwct arg0, com.spire.presentation.packages.sprxht arg1) {
      arg0.spr_u2476__u2554_((com.spire.presentation.packages.sprxht)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprxht spr_u2523__u2555_(com.spire.presentation.packages.sprwct arg0) {
      com.spire.presentation.packages.sprxht recoveredValue0 = arg0.spr_u2022__u2555_();
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprxht spr_u2022__u2555_() {
      com.spire.presentation.packages.sprxht recoveredValue1 = new com.spire.presentation.packages.sprxht();
      com.spire.presentation.packages.sprxht recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u2031_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sprxht)(recoveredValue2);
   }
}
