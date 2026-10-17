package com.spire.presentation.packages;

import java.util.Iterator;

public class sprnlw extends sprvzs {
   private sprkav spr_u00A9_;
   private sprzzv spr_u2019_;
   private static final sprusca spr_u00B6_;
   private sprkav spr_u201C_;
   private sprtqs spr_u2018_;
   private sprgvs spr_u2020_;
   private sprkav spr_u2026_;
   private sprxmw spr_u203C_;
   private sprznw spr_u201D_;
   private sprvrx<sprcjv> spr_u2031_;

   public sprnlw() {
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      this.spr_u2026_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "latin");
      this.spr_u00A9_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "ea");
      this.spr_u201C_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "cs");

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2031_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprcjv)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "font");
      }

      if (this.spr_u2019_ != null) {
         this.spr_u2019_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "extLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprkav spr_u2535__u2579_/* $VF was: spr┵╹ */() {
      return this.spr_u201C_;
   }

   static {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = "latin";
      astring[1] = "ea";
      astring[2] = "cs";
      astring[3] = "font";
      astring[4] = "extLst";
      spr_u00B6_ = new sprusca(astring);
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u201D_ = new sprgiw(this);
      this.spr_u203C_ = new sprdmw(this);
      this.spr_u2018_ = new sprbow(this);
      this.spr_u2020_ = new sprojw(this);
   }

   public sprxmw spr_u3028__u257F_/* $VF was: spr〨╿ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
      this.spr_u2026_ = new sprkav();
      this.spr_u00A9_ = new sprkav();
      this.spr_u201C_ = new sprkav();
   }

   public sprgvs spr_u2157__u2556_/* $VF was: spr⅗╖ */() {
      return this.spr_u2020_;
   }

   public sprcjv[] spr_u2513__u257F_/* $VF was: spr┓╿ */() {
      sprvrx sprvrx = this.spr_u2031_;
      sprcjv[] asprcjv = new sprcjv[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprcjv[])sprvrx.toArray(asprcjv);
   }

   public sprkav spr_u2328__u2579_/* $VF was: spr⌨╹ */() {
      return this.spr_u2026_;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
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
               sprnlw sprnlw;
               switch (spr_u00B6_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        sprnlw = this;
                        break;
                     } catch (Exception exception2) {
                        exception2.printStackTrace();
                        continue;
                     }
                  case 1:
                     try {
                        this.spr_u00A9_ = new sprkav(sprlnga);
                     } catch (Exception exception1) {
                        exception1.printStackTrace();
                     }
                     continue;
                  case 2:
                     try {
                        this.spr_u201C_ = new sprkav(sprlnga);
                     } catch (Exception exception) {
                        exception.printStackTrace();
                     }
                     continue;
                  case 3:
                     sprcjv sprcjv = null;

                     label53: {
                        try {
                           sprcjv = new sprcjv(sprlnga);
                        } catch (Exception exception3) {
                           sprnlw = this;
                           exception3.printStackTrace();
                           break label53;
                        }

                        sprnlw = this;
                     }

                     sprnlw.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprcjv);
                     continue;
                  case 4:
                     this.spr_u2019_ = new sprzzv(sprlnga);
                     continue;
                  default:
                     i = 1;
                     continue;
               }

               while (true) {
                  try {
                     if (true) {
                        sprnlw.spr_u2026_ = new sprkav(sprlnga);
                        break;
                     }
                  } catch (Exception exception4) {
                     exception4.printStackTrace();
                     break;
                  }
               }
            }
         }
      }
   }

   public sprkav spr_u251D__u2579_/* $VF was: spr┝╹ */() {
      return this.spr_u00A9_;
   }

   public sprznw spr_u2536__u257F_/* $VF was: spr┶╿ */() {
      return this.spr_u201D_;
   }

   public sprncu spr_u2538__u2556_/* $VF was: spr┸╖ */() {
      return this.spr_u2019_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2031_ = new sprvrx<>();
   }

   public sprnlw(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public sprtqs spr_u2508__u2556_/* $VF was: spr┈╖ */() {
      return this.spr_u2018_;
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   private void spr_u2594__u257E_(com.spire.presentation.packages.sprcjv arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = this.spr_u2031_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).spr_u3028__u00AC_((java.lang.Object)(arg0));
      return;
   }

   public static void spr_u2546__u257E_(com.spire.presentation.packages.sprnlw arg0, com.spire.presentation.packages.sprcjv arg1) {
      arg0.spr_u2594__u257E_((com.spire.presentation.packages.sprcjv)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprcjv spr_u252E__u257F_(com.spire.presentation.packages.sprnlw arg0) {
      com.spire.presentation.packages.sprcjv recoveredValue0 = arg0.spr_u258E__u257E_();
      return recoveredValue0;
   }

   public static void spr_u2579__u257E_(com.spire.presentation.packages.sprnlw arg0, com.spire.presentation.packages.sprncu arg1) {
      arg0.spr_u252D__u2556_((com.spire.presentation.packages.sprncu)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprncu spr_u00A9__u257F_(com.spire.presentation.packages.sprnlw arg0) {
      com.spire.presentation.packages.sprncu recoveredValue0 = arg0.spr_u2155__u2557_();
      return recoveredValue0;
   }

   private void spr_u252D__u2556_(com.spire.presentation.packages.sprncu arg0) {
      com.spire.presentation.packages.sprzzv recoveredValue0 = (com.spire.presentation.packages.sprzzv)(arg0);
      this.spr_u2019_ = recoveredValue0;
      return;
   }

   private com.spire.presentation.packages.sprncu spr_u2155__u2557_() {
      com.spire.presentation.packages.sprzzv recoveredValue0 = ((com.spire.presentation.packages.sprnlw)(this)).spr_u2019_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprnyn.spr_u2156__u201C_((java.lang.String)(("C\u0000`\u0017,\u0001b\u000b,Ri\u0016x\"\u007f\u001a2Ni\u0002i\u0003i\u0000xNo\u000fbNn\u000b,\u000fh\ni\n\""))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprzzv recoveredValue6 = new com.spire.presentation.packages.sprzzv();
      ((com.spire.presentation.packages.sprnlw)(this)).spr_u2019_ = recoveredValue6;
      com.spire.presentation.packages.sprzzv recoveredValue7 = ((com.spire.presentation.packages.sprnlw)(this)).spr_u2019_;
      return (com.spire.presentation.packages.sprncu)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprcjv spr_u258E__u257E_() {
      com.spire.presentation.packages.sprcjv recoveredValue1 = new com.spire.presentation.packages.sprcjv();
      com.spire.presentation.packages.sprcjv recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u2031_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sprcjv)(recoveredValue2);
   }
}
