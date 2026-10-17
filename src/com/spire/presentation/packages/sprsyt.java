package com.spire.presentation.packages;

public class sprsyt extends sprvzs {
   private static final sprusca spr_u2026_;
   private sprrxt spr_u203C_;
   private sprndu spr_u201D_;
   private sprfyt spr_u2031_;

   public sprndu spr_u2522__u2550_/* $VF was: spr┢═ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "notesMasterId");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   static {
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = "notesMasterId";
      spr_u2026_ = new sprusca(astring);
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label57:
         while (true) {
            int j = i;

            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label57;
               }

               switch (spr_u2026_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        while (true) {
                           if (true) {
                              this.spr_u201D_ = new sprndu(sprlnga);
                              break;
                           }
                        }
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        break;
                     }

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

   public sprfyt spr_u251C__u254B_/* $VF was: spr├╋ */() {
      return this.spr_u2031_;
   }

   public sprsyt() {
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprrxt spr_u2510__u254B_/* $VF was: spr┐╋ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2031_ = new sprtbu(this);
      this.spr_u203C_ = new sprdhu(this);
   }

   public sprsyt(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static com.spire.presentation.packages.sprndu spr_u2510__u2550_(com.spire.presentation.packages.sprsyt arg0) {
      com.spire.presentation.packages.sprndu recoveredValue0 = arg0.spr_u2120__u2550_();
      return recoveredValue0;
   }

   private void spr_u2509__u2550_(com.spire.presentation.packages.sprndu arg0) {
      this.spr_u201D_ = arg0;
      return;
   }

   public static void spr_u2553__u2550_(com.spire.presentation.packages.sprsyt arg0, com.spire.presentation.packages.sprndu arg1) {
      arg0.spr_u2509__u2550_((com.spire.presentation.packages.sprndu)(arg1));
      return;
   }

   private com.spire.presentation.packages.sprndu spr_u2120__u2550_() {
      com.spire.presentation.packages.sprndu recoveredValue0 = ((com.spire.presentation.packages.sprsyt)(this)).spr_u201D_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.spretc.spr_u2156__u201C_((java.lang.String)(("V\ru\u001a9\fw\u00069_w\fm\u0006j.x\u0010m\u0006k*}]9\u0006u\u0006t\u0006w\u00179\u0000x\r9\u0001|Cx\u0007}\u0006}M"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprndu recoveredValue6 = new com.spire.presentation.packages.sprndu();
      ((com.spire.presentation.packages.sprsyt)(this)).spr_u201D_ = recoveredValue6;
      com.spire.presentation.packages.sprndu recoveredValue7 = ((com.spire.presentation.packages.sprsyt)(this)).spr_u201D_;
      return (com.spire.presentation.packages.sprndu)(recoveredValue7);
   }
}
