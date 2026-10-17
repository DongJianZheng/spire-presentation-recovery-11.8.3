package com.spire.presentation.packages;

public class sprtdx extends sprvzs {
   private sprtqs spr_u201C_;
   private sprzuw spr_u2018_;
   private static final sprusca spr_u2020_;
   private sprgvs spr_u2026_;
   private sprdiw spr_u203C_;
   private sprugv spr_u201D_;
   private sprzzv spr_u2031_;

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
      this.spr_u2018_ = new sprzuw();
      this.spr_u203C_ = new sprdiw();
      this.spr_u201D_ = new sprugv();
   }

   public sprzuw spr_u322D__u20DF__u2580_/* $VF was: spr㈭⃟▀ */() {
      return this.spr_u2018_;
   }

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "clrScheme";
      astring[1] = "fontScheme";
      astring[2] = "fmtScheme";
      astring[3] = "extLst";
      spr_u2020_ = new sprusca(astring);
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u201C_ = new sprgjx(this);
      this.spr_u2026_ = new sprlbx(this);
   }

   public sprdiw spr_u222C__u2582_/* $VF was: spr∬▂ */() {
      return this.spr_u203C_;
   }

   public sprugv spr_u252B__u2581_/* $VF was: spr┫▁ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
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

               sprtdx sprtdx;
               switch (spr_u2020_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        sprtdx = this;
                        break;
                     } catch (Exception exception2) {
                        j = i;
                        exception2.printStackTrace();
                        continue;
                     }
                  case 1:
                     try {
                        this.spr_u203C_ = new sprdiw(sprlnga);
                     } catch (Exception exception1) {
                        j = i;
                        exception1.printStackTrace();
                        continue;
                     }

                     j = i;
                     continue;
                  case 2:
                     try {
                        this.spr_u201D_ = new sprugv(sprlnga);
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        continue;
                     }

                     j = i;
                     continue;
                  case 3:
                     this.spr_u2031_ = new sprzzv(sprlnga);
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
                        sprtdx.spr_u2018_ = new sprzuw(sprlnga);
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

   public sprncu spr_u2538__u2556_/* $VF was: spr┸╖ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      this.spr_u2018_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "clrScheme");
      this.spr_u203C_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "fontScheme");
      this.spr_u201D_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "fmtScheme");
      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "extLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprtdx() {
   }

   public sprtqs spr_u2508__u2556_/* $VF was: spr┈╖ */() {
      return this.spr_u201C_;
   }

   public sprtdx(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public sprgvs spr_u2157__u2556_/* $VF was: spr⅗╖ */() {
      return this.spr_u2026_;
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static void spr_u253A__u2581_(com.spire.presentation.packages.sprtdx arg0, com.spire.presentation.packages.sprncu arg1) {
      arg0.spr_u252D__u2556_((com.spire.presentation.packages.sprncu)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprncu spr_u203B__u2582_(com.spire.presentation.packages.sprtdx arg0) {
      com.spire.presentation.packages.sprncu recoveredValue0 = arg0.spr_u2155__u2557_();
      return recoveredValue0;
   }

   private void spr_u252D__u2556_(com.spire.presentation.packages.sprncu arg0) {
      com.spire.presentation.packages.sprzzv recoveredValue0 = (com.spire.presentation.packages.sprzzv)(arg0);
      this.spr_u2031_ = recoveredValue0;
      return;
   }

   private com.spire.presentation.packages.sprncu spr_u2155__u2557_() {
      com.spire.presentation.packages.sprzzv recoveredValue0 = ((com.spire.presentation.packages.sprtdx)(this)).spr_u2031_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprqqr.spr_u2156__u201C_((java.lang.String)(("\u0000:#-o;!1oh*,;\u0018< qt*8*9*:;t,5!t-1o5+0*0a"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprzzv recoveredValue6 = new com.spire.presentation.packages.sprzzv();
      ((com.spire.presentation.packages.sprtdx)(this)).spr_u2031_ = recoveredValue6;
      com.spire.presentation.packages.sprzzv recoveredValue7 = ((com.spire.presentation.packages.sprtdx)(this)).spr_u2031_;
      return (com.spire.presentation.packages.sprncu)(recoveredValue7);
   }
}
