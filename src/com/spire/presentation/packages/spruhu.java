package com.spire.presentation.packages;

import java.util.Iterator;

public class spruhu extends sprvzs {
   private sprvrx<sprygu> spr_u2026_;
   private sprhcu spr_u203C_;
   private static final sprusca spr_u201D_;
   private sprubu spr_u2031_;

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   static {
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = "sld";
      spr_u201D_ = new sprusca(astring);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2026_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprygu)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "sld");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2031_ = new sprvgu(this);
      this.spr_u203C_ = new sprffu(this);
   }

   public sprygu[] spr_u2019__u2551_/* $VF was: spr’║ */() {
      sprvrx sprvrx = this.spr_u2026_;
      sprygu[] asprygu = new sprygu[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprygu[])sprvrx.toArray(asprygu);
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

                     sprygu sprygu = null;

                     spruhu spruhu;
                     label39: {
                        try {
                           sprygu = new sprygu(sprlnga);
                        } catch (Exception exception) {
                           spruhu = this;
                           exception.printStackTrace();
                           break label39;
                        }

                        spruhu = this;
                     }

                     spruhu.spr_u2026_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprygu);
                     break;
                  default:
                     i = 1;
               }
            }
         }
      }
   }

   public spruhu() {
   }

   public spruhu(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public sprubu spr_u2595__u2551_/* $VF was: spr▕║ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2026_ = new sprvrx<>();
   }

   public sprhcu spr_u2158__u2553_/* $VF was: spr⅘╓ */() {
      return this.spr_u203C_;
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static com.spire.presentation.packages.sprygu spr_u253D__u2551_(com.spire.presentation.packages.spruhu arg0) {
      com.spire.presentation.packages.sprygu recoveredValue0 = arg0.spr_u2538__u2551_();
      return recoveredValue0;
   }

   private void spr_u252B__u2551_(com.spire.presentation.packages.sprygu arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = this.spr_u2026_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).spr_u3028__u00AC_((java.lang.Object)(arg0));
      return;
   }

   public static void spr_u257B__u2551_(com.spire.presentation.packages.spruhu arg0, com.spire.presentation.packages.sprygu arg1) {
      arg0.spr_u252B__u2551_((com.spire.presentation.packages.sprygu)(arg1));
      return;
   }

   private com.spire.presentation.packages.sprygu spr_u2538__u2551_() {
      com.spire.presentation.packages.sprygu recoveredValue1 = new com.spire.presentation.packages.sprygu();
      com.spire.presentation.packages.sprygu recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u2026_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sprygu)(recoveredValue2);
   }
}
