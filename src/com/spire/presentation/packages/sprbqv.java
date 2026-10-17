package com.spire.presentation.packages;

public class sprbqv extends sprvzs {
   private sprksv spr_u203C_;
   private static final sprusca spr_u201D_;
   private sprksv spr_u2031_;

   public sprksv spr_u2122__u254B_/* $VF was: spr™╋ */() {
      return this.spr_u203C_;
   }

   public sprksv spr_u21C7__u2578_/* $VF was: spr⇇╸ */() {
      return this.spr_u2031_;
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "sx";
      astring[1] = "sy";
      spr_u201D_ = new sprusca(astring);
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
      this.spr_u2031_ = new sprksv();
      this.spr_u203C_ = new sprksv();
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) throws Exception {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label51:
         while (true) {
            int j = i;

            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label51;
               }

               switch (spr_u201D_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     this.spr_u2031_ = new sprksv(sprlnga);
                     j = i;
                     break;
                  case 1:
                     this.spr_u203C_ = new sprksv(sprlnga);
                     j = i;
                     break;
                  default:
                     byte b0;
                     j = b0 = 1;
               }
            }

            return;
         }
      }
   }

   public sprbqv(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      this.spr_u2031_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "sx");
      this.spr_u203C_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "sy");
      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprbqv() {
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }
}
