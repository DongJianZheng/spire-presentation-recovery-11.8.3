package com.spire.presentation.packages;

public class sprzjx extends sprvzs {
   private sprtqs spr_u201C_;
   private sprgvs spr_u2018_;
   private sprrmu spr_u2020_;
   private static final sprusca spr_u2026_;
   private sprtxv spr_u203C_;
   private sprzzv spr_u201D_;
   private sprrmu spr_u2031_;

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      this.spr_u203C_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "anchor");
      this.spr_u2020_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "norm");
      this.spr_u2031_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "up");
      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "extLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprrmu spr_u2553__u253E_/* $VF was: spr╓┾ */() {
      return this.spr_u2020_;
   }

   public sprzjx() {
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
      this.spr_u203C_ = new sprtxv();
      this.spr_u2020_ = new sprrmu();
      this.spr_u2031_ = new sprrmu();
   }

   public sprncu spr_u2538__u2556_/* $VF was: spr┸╖ */() {
      return this.spr_u201D_;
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

               sprzjx sprzjx;
               switch (spr_u2026_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        sprzjx = this;
                        break;
                     } catch (Exception exception2) {
                        j = i;
                        exception2.printStackTrace();
                        continue;
                     }
                  case 1:
                     try {
                        this.spr_u2020_ = new sprrmu(sprlnga);
                     } catch (Exception exception1) {
                        j = i;
                        exception1.printStackTrace();
                        continue;
                     }

                     j = i;
                     continue;
                  case 2:
                     try {
                        this.spr_u2031_ = new sprrmu(sprlnga);
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        continue;
                     }

                     j = i;
                     continue;
                  case 3:
                     this.spr_u201D_ = new sprzzv(sprlnga);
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
                        sprzjx.spr_u203C_ = new sprtxv(sprlnga);
                        break;
                     }
                  } catch (Exception exception3) {
                     j = i;
                     exception3.printStackTrace();
                     continue label73;
                  }
               }

               j = i;
            }

            return;
         }
      }
   }

   public sprtxv spr_u2556__u00AC_/* $VF was: spr╖¬ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u201C_ = new sprrfx(this);
      this.spr_u2018_ = new sprqax(this);
   }

   public sprzjx(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "anchor";
      astring[1] = "norm";
      astring[2] = "up";
      astring[3] = "extLst";
      spr_u2026_ = new sprusca(astring);
   }

   public sprtqs spr_u2508__u2556_/* $VF was: spr┈╖ */() {
      return this.spr_u201C_;
   }

   public sprgvs spr_u2157__u2556_/* $VF was: spr⅗╖ */() {
      return this.spr_u2018_;
   }

   public sprrmu spr_u201C__u2545_/* $VF was: spr“╅ */() {
      return this.spr_u2031_;
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static com.spire.presentation.packages.sprncu spr_u00AE__u2582_(com.spire.presentation.packages.sprzjx arg0) {
      com.spire.presentation.packages.sprncu recoveredValue0 = arg0.spr_u2155__u2557_();
      return recoveredValue0;
   }

   public static void spr_u2518__u2582_(com.spire.presentation.packages.sprzjx arg0, com.spire.presentation.packages.sprncu arg1) {
      arg0.spr_u252D__u2556_((com.spire.presentation.packages.sprncu)(arg1));
      return;
   }

   private void spr_u252D__u2556_(com.spire.presentation.packages.sprncu arg0) {
      com.spire.presentation.packages.sprzzv recoveredValue0 = (com.spire.presentation.packages.sprzzv)(arg0);
      this.spr_u201D_ = recoveredValue0;
      return;
   }

   private com.spire.presentation.packages.sprncu spr_u2155__u2557_() {
      com.spire.presentation.packages.sprzzv recoveredValue0 = ((com.spire.presentation.packages.sprzjx)(this)).spr_u201D_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprnjj.spr_u2156__u201C_((java.lang.String)(("<\u001d\u001f\nS\u001c\u001d\u0016SO\u0016\u000b\u0007?\u0000\u0007MS\u0016\u001f\u0016\u001e\u0016\u001d\u0007S\u0010\u0012\u001dS\u0011\u0016S\u0012\u0017\u0017\u0016\u0017]"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprzzv recoveredValue6 = new com.spire.presentation.packages.sprzzv();
      ((com.spire.presentation.packages.sprzjx)(this)).spr_u201D_ = recoveredValue6;
      com.spire.presentation.packages.sprzzv recoveredValue7 = ((com.spire.presentation.packages.sprzjx)(this)).spr_u201D_;
      return (com.spire.presentation.packages.sprncu)(recoveredValue7);
   }
}
