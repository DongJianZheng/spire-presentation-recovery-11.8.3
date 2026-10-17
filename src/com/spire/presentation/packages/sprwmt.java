package com.spire.presentation.packages;

import java.util.Iterator;

public class sprwmt extends sprvzs {
   private sprvrx<sprawt> spr_u2026_;
   private sprnst spr_u203C_;
   private static final sprusca spr_u201D_;
   private sprgrt spr_u2031_;

   public sprawt[] spr_u252A__u2551_/* $VF was: spr┪║ */() {
      sprvrx sprvrx = this.spr_u2026_;
      sprawt[] asprawt = new sprawt[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprawt[])sprvrx.toArray(asprawt);
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2026_ = new sprvrx<>();
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprwmt() {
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
               switch (spr_u201D_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     sprawt sprawt = null;

                     sprwmt sprwmt;
                     label39: {
                        try {
                           sprawt = new sprawt(sprlnga);
                        } catch (Exception exception) {
                           sprwmt = this;
                           exception.printStackTrace();
                           break label39;
                        }

                        sprwmt = this;
                     }

                     sprwmt.spr_u2026_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprawt);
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
      for (Iterator iterator1 = a = this.spr_u2026_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprawt)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "sldLayoutId");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprnst spr_uFE3B__u2550_/* $VF was: spr︻═ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u203C_ = new sprvmt(this);
      this.spr_u2031_ = new sprwnt(this);
   }

   static {
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = "sldLayoutId";
      spr_u201D_ = new sprusca(astring);
   }

   public sprgrt spr_u25A9__u2553_/* $VF was: spr▩╓ */() {
      return this.spr_u2031_;
   }

   public sprwmt(sprlnga sprlnga) {
      super(sprlnga);
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static com.spire.presentation.packages.sprawt spr_u3004__u2551_(com.spire.presentation.packages.sprwmt arg0) {
      com.spire.presentation.packages.sprawt recoveredValue0 = arg0.spr_u2122__u2551_();
      return recoveredValue0;
   }

   public static void spr_u2030__u2551_(com.spire.presentation.packages.sprwmt arg0, com.spire.presentation.packages.sprawt arg1) {
      arg0.spr_u2519__u2551_((com.spire.presentation.packages.sprawt)(arg1));
      return;
   }

   private void spr_u2519__u2551_(com.spire.presentation.packages.sprawt arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = this.spr_u2026_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).spr_u3028__u00AC_((java.lang.Object)(arg0));
      return;
   }

   private com.spire.presentation.packages.sprawt spr_u2122__u2551_() {
      com.spire.presentation.packages.sprawt recoveredValue1 = new com.spire.presentation.packages.sprawt();
      com.spire.presentation.packages.sprawt recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u2026_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sprawt)(recoveredValue2);
   }
}
