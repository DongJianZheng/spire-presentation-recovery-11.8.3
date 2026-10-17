package com.spire.presentation.packages;

public class sprqdt extends sprvzs {
   private spruct spr_u2020_;
   private sprybt spr_u2026_;
   private sprkbt spr_u203C_;
   private static final sprusca spr_u201D_;
   private sprvwt spr_u2031_;

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label69:
         while (true) {
            int j = i;

            label67:
            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label69;
               }

               sprqdt sprqdt;
               switch (spr_u201D_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        sprqdt = this;
                        break;
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        continue;
                     }
                  case 1:
                     try {
                        this.spr_u2031_ = new sprvwt(sprlnga);
                     } catch (Exception exception2) {
                        j = i;
                        exception2.printStackTrace();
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
                        sprqdt.spr_u2026_ = new sprybt(sprlnga);
                        break;
                     }
                  } catch (Exception exception1) {
                     j = i;
                     exception1.printStackTrace();
                     continue label67;
                  }
               }

               j = i;
            }

            return;
         }
      }
   }

   public sprybt spr_u322D__u20DF__u2555_/* $VF was: spr㈭⃟╕ */() {
      return this.spr_u2026_;
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "cBhvr";
      astring[1] = "to";
      spr_u201D_ = new sprusca(astring);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      this.spr_u2026_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "cBhvr");
      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "to");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprqdt(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public sprqdt() {
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u203C_ = new spryct(this);
      this.spr_u2020_ = new sprzkt(this);
   }

   public spruct spr_u2440__u2555_/* $VF was: spr⑀╕ */() {
      return this.spr_u2020_;
   }

   public sprkbt spr_u21AE__u2555_/* $VF was: spr↮╕ */() {
      return this.spr_u203C_;
   }

   public sprvwt spr_u3004__u2556_/* $VF was: spr〄╖ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
      this.spr_u2026_ = new sprybt();
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   private void spr_u2508__u2554_(com.spire.presentation.packages.sprvwt arg0) {
      this.spr_u2031_ = arg0;
      return;
   }

   public static com.spire.presentation.packages.sprvwt spr_u2503__u2554_(com.spire.presentation.packages.sprqdt arg0) {
      com.spire.presentation.packages.sprvwt recoveredValue0 = arg0.spr_u2122__u2555_();
      return recoveredValue0;
   }

   public static void spr_u2516__u2554_(com.spire.presentation.packages.sprqdt arg0, com.spire.presentation.packages.sprvwt arg1) {
      arg0.spr_u2508__u2554_((com.spire.presentation.packages.sprvwt)(arg1));
      return;
   }

   private com.spire.presentation.packages.sprvwt spr_u2122__u2555_() {
      com.spire.presentation.packages.sprvwt recoveredValue0 = ((com.spire.presentation.packages.sprqdt)(this)).spr_u2031_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprayca.spr_u2156__u201C_((java.lang.String)(("\u0019b:uvc8iv0\"ch,3`3a3b\",5m8,4ivm2h3hx"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprvwt recoveredValue6 = new com.spire.presentation.packages.sprvwt();
      ((com.spire.presentation.packages.sprqdt)(this)).spr_u2031_ = recoveredValue6;
      com.spire.presentation.packages.sprvwt recoveredValue7 = ((com.spire.presentation.packages.sprqdt)(this)).spr_u2031_;
      return (com.spire.presentation.packages.sprvwt)(recoveredValue7);
   }
}
