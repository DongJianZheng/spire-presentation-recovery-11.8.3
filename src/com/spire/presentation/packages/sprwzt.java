package com.spire.presentation.packages;

public class sprwzt extends sprvzs {
   private sprqru spr_u2020_;
   private sprtqs spr_u2026_;
   private sprnyt spr_u203C_;
   private sprgvs spr_u201D_;
   private static final sprusca spr_u2031_;

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      this.spr_u2020_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "cSldViewPr");
      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "extLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprqru spr_u2502__u2551_/* $VF was: spr│║ */() {
      return this.spr_u2020_;
   }

   public sprgvs spr_u2157__u2556_/* $VF was: spr⅗╖ */() {
      return this.spr_u201D_;
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "cSldViewPr";
      astring[1] = "extLst";
      spr_u2031_ = new sprusca(astring);
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2026_ = new sprshu(this);
      this.spr_u201D_ = new sprmiu(this);
   }

   public sprtqs spr_u2508__u2556_/* $VF was: spr┈╖ */() {
      return this.spr_u2026_;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
      this.spr_u2020_ = new sprqru();
   }

   public sprwzt(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label63:
         while (true) {
            int j = i;

            label61:
            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label63;
               }

               sprwzt sprwzt;
               switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        sprwzt = this;
                        break;
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        continue;
                     }
                  case 1:
                     this.spr_u203C_ = new sprnyt(sprlnga);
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
                        sprwzt.spr_u2020_ = new sprqru(sprlnga);
                        break;
                     }
                  } catch (Exception exception1) {
                     j = i;
                     exception1.printStackTrace();
                     continue label61;
                  }
               }

               j = i;
            }

            return;
         }
      }
   }

   public sprncu spr_u2538__u2556_/* $VF was: spr┸╖ */() {
      return this.spr_u203C_;
   }

   public sprwzt() {
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static void spr_u2339__u2551_(com.spire.presentation.packages.sprwzt arg0, com.spire.presentation.packages.sprncu arg1) {
      arg0.spr_u252D__u2556_((com.spire.presentation.packages.sprncu)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprncu spr_u233A__u2551_(com.spire.presentation.packages.sprwzt arg0) {
      com.spire.presentation.packages.sprncu recoveredValue0 = arg0.spr_u2155__u2557_();
      return recoveredValue0;
   }

   private void spr_u252D__u2556_(com.spire.presentation.packages.sprncu arg0) {
      com.spire.presentation.packages.sprnyt recoveredValue0 = (com.spire.presentation.packages.sprnyt)(arg0);
      this.spr_u203C_ = recoveredValue0;
      return;
   }

   private com.spire.presentation.packages.sprncu spr_u2155__u2557_() {
      com.spire.presentation.packages.sprnyt recoveredValue0 = ((com.spire.presentation.packages.sprwzt)(this)).spr_u203C_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprxub.spr_u2156__u201C_((java.lang.String)(("n}Mj\u0001|Ov\u0001/DkU_Rg\u001f3D\u007fD~D}U3BrO3Cv\u0001rEwDw\u000f"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprnyt recoveredValue6 = new com.spire.presentation.packages.sprnyt();
      ((com.spire.presentation.packages.sprwzt)(this)).spr_u203C_ = recoveredValue6;
      com.spire.presentation.packages.sprnyt recoveredValue7 = ((com.spire.presentation.packages.sprwzt)(this)).spr_u203C_;
      return (com.spire.presentation.packages.sprncu)(recoveredValue7);
   }
}
