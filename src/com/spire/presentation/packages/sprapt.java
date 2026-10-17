package com.spire.presentation.packages;

import java.util.Iterator;

public class sprapt extends sprvzs {
   private sprvrx<sprjvt> spr_u2026_;
   private static final sprusca spr_u203C_;
   private sprwrt spr_u201D_;
   private sprpnt spr_u2031_;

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

                     sprjvt sprjvt = null;

                     sprapt sprapt;
                     label39: {
                        try {
                           sprjvt = new sprjvt(sprlnga);
                        } catch (Exception exception) {
                           sprapt = this;
                           exception.printStackTrace();
                           break label39;
                        }

                        sprapt = this;
                     }

                     sprapt.spr_u2026_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprjvt);
                     break;
                  default:
                     i = 1;
               }
            }
         }
      }
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2026_ = new sprvrx<>();
   }

   static {
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = "sldMasterId";
      spr_u203C_ = new sprusca(astring);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2026_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprjvt)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "sldMasterId");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprwrt spr_u3181__u2553_/* $VF was: sprㆁ╓ */() {
      return this.spr_u201D_;
   }

   public sprapt(sprlnga sprlnga) {
      super(sprlnga);
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprapt() {
   }

   public sprpnt spr_u2550__u2551_/* $VF was: spr═║ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u201D_ = new sprmwt(this);
      this.spr_u2031_ = new sprdpt(this);
   }

   public sprjvt[] spr_u2594__u2551_/* $VF was: spr▔║ */() {
      sprvrx sprvrx = this.spr_u2026_;
      sprjvt[] asprjvt = new sprjvt[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprjvt[])sprvrx.toArray(asprjvt);
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   private void spr_u258E__u2551_(com.spire.presentation.packages.sprjvt arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = this.spr_u2026_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).spr_u3028__u00AC_((java.lang.Object)(arg0));
      return;
   }

   public static void spr_u2109__u2553_(com.spire.presentation.packages.sprapt arg0, com.spire.presentation.packages.sprjvt arg1) {
      arg0.spr_u258E__u2551_((com.spire.presentation.packages.sprjvt)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprjvt spr_u222B__u2550_(com.spire.presentation.packages.sprapt arg0) {
      com.spire.presentation.packages.sprjvt recoveredValue0 = arg0.spr_u2042__u2551_();
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprjvt spr_u2042__u2551_() {
      com.spire.presentation.packages.sprjvt recoveredValue1 = new com.spire.presentation.packages.sprjvt();
      com.spire.presentation.packages.sprjvt recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u2026_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sprjvt)(recoveredValue2);
   }
}
