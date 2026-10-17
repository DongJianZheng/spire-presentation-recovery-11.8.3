package com.spire.presentation.packages;

import java.util.Iterator;

public class sprwjw extends sprvzs {
   private sprvrx<sprvdw> spr_u2026_;
   private sprdow spr_u203C_;
   private static final sprusca spr_u201D_;
   private sprtkw spr_u2031_;

   public sprdow spr_u21A0__u257F_/* $VF was: spr↠╿ */() {
      return this.spr_u203C_;
   }

   static {
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = "gs";
      spr_u201D_ = new sprusca(astring);
   }

   public sprwjw() {
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2031_ = new sprgew(this);
      this.spr_u203C_ = new sprjlw(this);
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprtkw spr_u233A__u257F_/* $VF was: spr⌺╿ */() {
      return this.spr_u2031_;
   }

   public sprwjw(sprlnga sprlnga) throws Exception {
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
               switch (spr_u201D_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     sprvdw sprvdw = new sprvdw(sprlnga);
                     this.spr_u2026_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprvdw);
                     break;
                  default:
                     i = 1;
               }
            }
         }
      }
   }

   public sprvdw[] spr_u00B6__u257F_/* $VF was: spr¶╿ */() {
      sprvrx sprvrx = this.spr_u2026_;
      sprvdw[] asprvdw = new sprvdw[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprvdw[])sprvrx.toArray(asprvdw);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2026_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprvdw)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "gs");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2026_ = new sprvrx<>();
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static void spr_u251A__u257F_(com.spire.presentation.packages.sprwjw arg0, com.spire.presentation.packages.sprvdw arg1) {
      arg0.spr_u2595__u257F_((com.spire.presentation.packages.sprvdw)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprvdw spr_u258C__u257F_(com.spire.presentation.packages.sprwjw arg0) {
      com.spire.presentation.packages.sprvdw recoveredValue0 = arg0.spr_u203B__u257F_();
      return recoveredValue0;
   }

   private void spr_u2595__u257F_(com.spire.presentation.packages.sprvdw arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = this.spr_u2026_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).spr_u3028__u00AC_((java.lang.Object)(arg0));
      return;
   }

   private com.spire.presentation.packages.sprvdw spr_u203B__u257F_() {
      com.spire.presentation.packages.sprvdw recoveredValue1 = new com.spire.presentation.packages.sprvdw();
      com.spire.presentation.packages.sprvdw recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u2026_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sprvdw)(recoveredValue2);
   }
}
