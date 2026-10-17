package com.spire.presentation.packages;

public class sprngu extends sprgfu {
   private sprdxv spr_u2026_;
   private sprvcw spr_u203C_;
   private spriju spr_u201D_;
   private static final sprusca spr_u2031_;

   @Override
   public sprdxv spr_u2533__u2551_/* $VF was: spr┳║ */() {
      return this.spr_u2026_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
      this.spr_u2026_ = new sprdxv();
      this.spr_u203C_ = new sprvcw();
      this.spr_u201D_ = new spriju();
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label75:
         while (true) {
            int j = i;

            label73:
            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label75;
               }

               sprngu sprngu;
               switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        sprngu = this;
                        break;
                     } catch (Exception exception1) {
                        j = i;
                        exception1.printStackTrace();
                        continue;
                     }
                  case 1:
                     try {
                        this.spr_u203C_ = new sprvcw(sprlnga);
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        continue;
                     }

                     j = i;
                     continue;
                  case 2:
                     try {
                        this.spr_u201D_ = new spriju(sprlnga);
                     } catch (Exception exception3) {
                        j = i;
                        exception3.printStackTrace();
                        continue;
                     }

                     j = i;
                     continue;
                  default:
                     byte b0;
                     j = b0 = 1;
                     continue;
               }

               while (true) {
                  try {
                     if (true) {
                        sprngu.spr_u2026_ = new sprdxv(sprlnga);
                        break;
                     }
                  } catch (Exception exception2) {
                     j = i;
                     exception2.printStackTrace();
                     continue label73;
                  }
               }

               j = i;
            }

            return;
         }
      }
   }

   public sprngu(sprlnga sprlnga) {
      super(sprlnga);
   }

   @Override
   public spriju spr_u252D__u2551_/* $VF was: spr┭║ */() {
      return this.spr_u201D_;
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "cNvPr";
      astring[1] = "cNvCxnSpPr";
      astring[2] = "nvPr";
      spr_u2031_ = new sprusca(astring);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      this.spr_u2026_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "cNvPr");
      this.spr_u203C_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "cNvCxnSpPr");
      this.spr_u201D_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "nvPr");
      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public sprvcw spr_u2529__u2550_/* $VF was: spr┩═ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
   }

   public sprngu() {
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }
}
