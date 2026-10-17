package com.spire.presentation.packages;

public class spromv extends sprvzs {
   private sprkov spr_u201C_;
   private sprdgv spr_u2018_;
   private static final sprusca spr_u2020_;
   private sprwlv spr_u2026_;
   private sprxgv spr_u203C_;
   private sprymv spr_u201D_;
   private sprwfv spr_u2031_;

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "tcTxStyle";
      astring[1] = "tcStyle";
      spr_u2020_ = new sprusca(astring);
   }

   public sprkov spr_u258C__u257B_/* $VF was: spr▌╻ */() {
      return this.spr_u201C_;
   }

   public sprdgv spr_u2523__u257A_/* $VF was: spr┣╺ */() {
      return this.spr_u2018_;
   }

   public sprwlv spr_u253A__u257B_/* $VF was: spr┺╻ */() {
      return this.spr_u2026_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2018_ = new sprlov(this);
      this.spr_u201D_ = new sprwiv(this);
      this.spr_u201C_ = new sprviv(this);
      this.spr_u2026_ = new sprnjv(this);
   }

   public sprxgv spr_u2513__u257B_/* $VF was: spr┓╻ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "tcTxStyle");
      }

      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "tcStyle");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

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

               spromv spromv;
               switch (spr_u2020_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        spromv = this;
                        break;
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        continue;
                     }
                  case 1:
                     try {
                        this.spr_u203C_ = new sprxgv(sprlnga);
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
                        spromv.spr_u2031_ = new sprwfv(sprlnga);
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

   public sprymv spr_u2328__u257B_/* $VF was: spr⌨╻ */() {
      return this.spr_u201D_;
   }

   public sprwfv spr_u251F__u257B_/* $VF was: spr┟╻ */() {
      return this.spr_u2031_;
   }

   public spromv(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public spromv() {
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static com.spire.presentation.packages.sprwfv spr_u06E9__u257B_(com.spire.presentation.packages.spromv arg0) {
      com.spire.presentation.packages.sprwfv recoveredValue0 = arg0.spr_u21A1__u257B_();
      return recoveredValue0;
   }

   private void spr_u251B__u257B_(com.spire.presentation.packages.sprwfv arg0) {
      this.spr_u2031_ = arg0;
      return;
   }

   public static void spr_u322F__u20E0__u257A_(com.spire.presentation.packages.spromv arg0, com.spire.presentation.packages.sprwfv arg1) {
      arg0.spr_u251B__u257B_((com.spire.presentation.packages.sprwfv)(arg1));
      return;
   }

   private void spr_u2584__u257A_(com.spire.presentation.packages.sprxgv arg0) {
      this.spr_u203C_ = arg0;
      return;
   }

   public static com.spire.presentation.packages.sprxgv spr_u2550__u257A_(com.spire.presentation.packages.spromv arg0) {
      com.spire.presentation.packages.sprxgv recoveredValue0 = arg0.spr_u2524__u257A_();
      return recoveredValue0;
   }

   public static void spr_u257B__u257B_(com.spire.presentation.packages.spromv arg0, com.spire.presentation.packages.sprxgv arg1) {
      arg0.spr_u2584__u257A_((com.spire.presentation.packages.sprxgv)(arg1));
      return;
   }

   private com.spire.presentation.packages.sprxgv spr_u2524__u257A_() {
      com.spire.presentation.packages.sprxgv recoveredValue0 = ((com.spire.presentation.packages.spromv)(this)).spr_u203C_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(("\u0013\u00130\u0004|\u00122\u0018|A(\u001e\u000f\t%\u00119C|\u00180\u00181\u00182\t|\u001e=\u0013|\u001f9]=\u00198\u00188S"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprxgv recoveredValue6 = new com.spire.presentation.packages.sprxgv();
      ((com.spire.presentation.packages.spromv)(this)).spr_u203C_ = recoveredValue6;
      com.spire.presentation.packages.sprxgv recoveredValue7 = ((com.spire.presentation.packages.spromv)(this)).spr_u203C_;
      return (com.spire.presentation.packages.sprxgv)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprwfv spr_u21A1__u257B_() {
      com.spire.presentation.packages.sprwfv recoveredValue0 = ((com.spire.presentation.packages.spromv)(this)).spr_u2031_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprhyda.spr_u2156__u201C_((java.lang.String)(("\u001f\u0007<\u0010p\u0006>\fpU$\n\u0004\u0011\u0003\u001d)\u00055Wp\f<\f=\f>\u001dp\n1\u0007p\u000b5I1\r4\f4G"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprwfv recoveredValue6 = new com.spire.presentation.packages.sprwfv();
      ((com.spire.presentation.packages.spromv)(this)).spr_u2031_ = recoveredValue6;
      com.spire.presentation.packages.sprwfv recoveredValue7 = ((com.spire.presentation.packages.spromv)(this)).spr_u2031_;
      return (com.spire.presentation.packages.sprwfv)(recoveredValue7);
   }
}
