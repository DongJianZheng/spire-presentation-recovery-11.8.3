package com.spire.presentation.packages;

import java.util.Iterator;

public class sprtkv extends sprvzs {
   private sprtmv spr_u2026_;
   private sprvrx<sprkkv> spr_u203C_;
   private sprelv spr_u201D_;
   private static final sprusca spr_u2031_;

   static {
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = "gridCol";
      spr_u2031_ = new sprusca(astring);
   }

   public sprtmv spr_u2501__u257C_/* $VF was: spr━╼ */() {
      return this.spr_u2026_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u203C_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprkkv)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "gridCol");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u201D_ = new spreov(this);
      this.spr_u2026_ = new sprzhv(this);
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
               switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     sprkkv sprkkv = new sprkkv(sprlnga);
                     this.spr_u203C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprkkv);
                     break;
                  default:
                     i = 1;
               }
            }
         }
      }
   }

   public sprelv spr_u2556__u257B_/* $VF was: spr╖╻ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u203C_ = new sprvrx<>();
   }

   public sprkkv[] spr_u252C__u257A_/* $VF was: spr┬╺ */() {
      sprvrx sprvrx = this.spr_u203C_;
      sprkkv[] asprkkv = new sprkkv[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprkkv[])sprvrx.toArray(asprkkv);
   }

   public sprtkv(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprtkv() {
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static com.spire.presentation.packages.sprkkv spr_u00AC__u257C_(com.spire.presentation.packages.sprtkv arg0) {
      com.spire.presentation.packages.sprkkv recoveredValue0 = arg0.spr_u2500__u257C_();
      return recoveredValue0;
   }

   private void spr_u2022__u257C_(com.spire.presentation.packages.sprkkv arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = this.spr_u203C_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).spr_u3028__u00AC_((java.lang.Object)(arg0));
      return;
   }

   public static void spr_u2588__u257B_(com.spire.presentation.packages.sprtkv arg0, com.spire.presentation.packages.sprkkv arg1) {
      arg0.spr_u2022__u257C_((com.spire.presentation.packages.sprkkv)(arg1));
      return;
   }

   private com.spire.presentation.packages.sprkkv spr_u2500__u257C_() {
      com.spire.presentation.packages.sprkkv recoveredValue1 = new com.spire.presentation.packages.sprkkv();
      com.spire.presentation.packages.sprkkv recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u203C_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sprkkv)(recoveredValue2);
   }
}
