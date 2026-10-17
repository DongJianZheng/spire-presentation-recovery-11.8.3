package com.spire.presentation.packages;

import java.util.Iterator;

public class sprzzv extends sprncu {
   private sprsha spr_u203C_;
   private sprvrx<sprvuv> spr_u201D_;
   private static final sprusca spr_u2031_;

   @Override
   public sproau[] spr_u233A__u2550_/* $VF was: spr⌺═ */() {
      sprvrx sprvrx = this.spr_u201D_;
      sprvuv[] asprvuv = new sprvuv[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sproau[])sprvrx.toArray(asprvuv);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u201D_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprvuv)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "ext");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u201D_ = new sprvrx<>();
   }

   public sprzzv() {
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u203C_ = new sprnuv(this);
   }

   @Override
   public sprncu spr_u2447__u203B_/* $VF was: spr⑇※ */() {
      return new sprzzv();
   }

   static {
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = "ext";
      spr_u2031_ = new sprusca(astring);
   }

   @Override
   public sprsha spr_u2529__u254B_/* $VF was: spr┩╋ */() {
      return this.spr_u203C_;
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
                     sprvuv a = new sprvuv(sprlnga);
                     this.spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(a);
                     i = 1;
                     break;
                  default:
                     i = 1;
               }
            }
         }
      }
   }

   public sprzzv(sprlnga sprlnga) {
      super(sprlnga);
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static com.spire.presentation.packages.sproau spr_u2578__u257D_(com.spire.presentation.packages.sprzzv arg0) {
      com.spire.presentation.packages.sproau recoveredValue0 = arg0.spr_u2554__u2550_();
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sproau spr_u2554__u2550_() {
      com.spire.presentation.packages.sprvuv recoveredValue1 = new com.spire.presentation.packages.sprvuv();
      com.spire.presentation.packages.sprvuv recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u201D_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sproau)(recoveredValue2);
   }
}
