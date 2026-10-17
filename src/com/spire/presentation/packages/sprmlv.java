package com.spire.presentation.packages;

public class sprmlv extends sprvzs {
   private sprcdw spr_u2020_;
   private static final sprusca spr_u2026_;
   private sproiv spr_u203C_;
   private sproiv spr_u201D_;
   private sproiv spr_u2031_;

   public sprmlv(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public sprcdw spr_u3020__u257B_/* $VF was: spr〠╻ */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
   }

   public sprmlv() {
   }

   public sproiv spr_u2544__u257C_/* $VF was: spr╄╼ */() {
      return this.spr_u203C_;
   }

   public sproiv spr_u2122__u257D_/* $VF was: spr™╽ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      this.spr_u203C_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "lnRef");
      this.spr_u2031_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "fillRef");
      this.spr_u201D_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "effectRef");
      this.spr_u2020_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "fontRef");
      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) throws Exception {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label54:
         while (true) {
            int j = i;

            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label54;
               }

               switch (spr_u2026_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     this.spr_u203C_ = new sproiv(sprlnga);
                     j = i;
                     break;
                  case 1:
                     this.spr_u2031_ = new sproiv(sprlnga);
                     j = i;
                     break;
                  case 2:
                     this.spr_u201D_ = new sproiv(sprlnga);
                     j = i;
                     break;
                  case 3:
                     this.spr_u2020_ = new sprcdw(sprlnga);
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

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "lnRef";
      astring[1] = "fillRef";
      astring[2] = "effectRef";
      astring[3] = "fontRef";
      spr_u2026_ = new sprusca(astring);
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
      this.spr_u203C_ = new sproiv();
      this.spr_u2031_ = new sproiv();
      this.spr_u201D_ = new sproiv();
      this.spr_u2020_ = new sprcdw();
   }

   public sproiv spr_u25A6__u257C_/* $VF was: spr▦╼ */() {
      return this.spr_u2031_;
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }
}
