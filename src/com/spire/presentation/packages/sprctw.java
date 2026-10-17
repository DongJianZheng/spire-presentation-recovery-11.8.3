package com.spire.presentation.packages;

public class sprctw extends sprvzs {
   private sprhsw spr_u203B_;
   private sprmvv spr_u00A7_;
   private sprzhw spr_u2046_;
   private sprgsv spr_u2122_;
   private sprgwv spr_u2021_;
   private static final sprusca spr_u2022_;
   private spryyw spr_u00AE_;
   private sprpcx spr_u00A9_;
   private sprzhw spr_u2019_;
   private sprmvv spr_u00B6_;
   private sprusw spr_u201C_;
   private sprcrw spr_u2018_;
   private sprtow spr_u2020_;
   private sprcew spr_u2026_;
   private sprgsv spr_u203C_;
   private sprdww spr_u201D_;
   private sprwtw spr_u2031_;

   public sprmvv spr_u2339__u257D_/* $VF was: spr⌹╽ */() {
      return this.spr_u00A7_;
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) throws Exception {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label56:
         while (true) {
            int j = i;

            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label56;
               }

               switch (spr_u2022_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     this.spr_u2046_ = new sprzhw(sprlnga);
                     j = i;
                     break;
                  case 1:
                     this.spr_u2019_ = new sprzhw(sprlnga);
                     j = i;
                     break;
                  case 2:
                     this.spr_u00A9_ = new sprpcx(sprlnga);
                     j = i;
                     break;
                  case 3:
                     this.spr_u2020_ = new sprtow(sprlnga);
                     j = i;
                     break;
                  case 4:
                     this.spr_u2026_ = new sprcew(sprlnga);
                     j = i;
                     break;
                  case 5:
                     this.spr_u2021_ = new sprgwv(sprlnga);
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

   public sprcew spr_u2505__u2581_/* $VF was: spr┅▁ */() {
      return this.spr_u2026_;
   }

   static {
      String[] astring = new String[6];
      boolean flag = true;
      astring[0] = "avLst";
      astring[1] = "gdLst";
      astring[2] = "ahLst";
      astring[3] = "cxnLst";
      astring[4] = "rect";
      astring[5] = "pathLst";
      spr_u2022_ = new sprusca(astring);
   }

   public sprgwv spr_u233C__u2581_/* $VF was: spr⌼▁ */() {
      return this.spr_u2021_;
   }

   public sprwtw spr_u2581__u2580_/* $VF was: spr▁▀ */() {
      return this.spr_u2031_;
   }

   public sprdww spr_u232E__u2581_/* $VF was: spr⌮▁ */() {
      return this.spr_u201D_;
   }

   public sprgsv spr_u2153__u2580_/* $VF was: spr⅓▀ */() {
      return this.spr_u203C_;
   }

   public sprzhw spr_u253B__u257E_/* $VF was: spr┻╾ */() {
      return this.spr_u2046_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, "http://schemas.openxmlformats.org/drawingml/2006/main");
      if (this.spr_u2046_ != null) {
         this.spr_u2046_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "avLst");
      }

      if (this.spr_u2019_ != null) {
         this.spr_u2019_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "gdLst");
      }

      if (this.spr_u00A9_ != null) {
         this.spr_u00A9_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "ahLst");
      }

      if (this.spr_u2020_ != null) {
         this.spr_u2020_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "cxnLst");
      }

      if (this.spr_u2026_ != null) {
         this.spr_u2026_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "rect");
      }

      this.spr_u2021_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "pathLst");
      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprmvv spr_u322B__u20E1__u2580_/* $VF was: spr㈫⃡▀ */() {
      return this.spr_u00B6_;
   }

   public sprusw spr_uFE34__u2581_/* $VF was: spr︴▁ */() {
      return this.spr_u201C_;
   }

   public spryyw spr_u203B__u2581_/* $VF was: spr※▁ */() {
      return this.spr_u00AE_;
   }

   public sprctw(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public sprctw() {
   }

   public sprcrw spr_u2524__u2580_/* $VF was: spr┤▀ */() {
      return this.spr_u2018_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u00A7_ = new sprrrw(this);
      this.spr_u2122_ = new sprjqw(this);
      this.spr_u00B6_ = new sprwqw(this);
      this.spr_u203C_ = new sprfqw(this);
      this.spr_u00AE_ = new sprstw(this);
      this.spr_u201D_ = new spruzw(this);
      this.spr_u201C_ = new sproxw(this);
      this.spr_u2018_ = new sprvvw(this);
      this.spr_u203B_ = new sprjxw(this);
      this.spr_u2031_ = new spreww(this);
   }

   public sprpcx spr_u2547__u2580_/* $VF was: spr╇▀ */() {
      return this.spr_u00A9_;
   }

   public sprhsw spr_u224B__u2580_/* $VF was: spr≋▀ */() {
      return this.spr_u203B_;
   }

   public sprgsv spr_u250E__u257E_/* $VF was: spr┎╾ */() {
      return this.spr_u2122_;
   }

   public sprzhw spr_u322F__u20E0__u2580_/* $VF was: spr㈯⃠▀ */() {
      return this.spr_u2019_;
   }

   public sprtow spr_u2553__u2580_/* $VF was: spr╓▀ */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
      this.spr_u2021_ = new sprgwv();
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static com.spire.presentation.packages.sprtow spr_u00AE__u2581_(com.spire.presentation.packages.sprctw arg0) {
      com.spire.presentation.packages.sprtow recoveredValue0 = arg0.spr_u2583__u2580_();
      return recoveredValue0;
   }

   public static void spr_u21C7__u2581_(com.spire.presentation.packages.sprctw arg0, com.spire.presentation.packages.sprzhw arg1) {
      arg0.spr_u203B__u257E_((com.spire.presentation.packages.sprzhw)(arg1));
      return;
   }

   public static void spr_u2023__u2580_(com.spire.presentation.packages.sprctw arg0, com.spire.presentation.packages.sprpcx arg1) {
      arg0.spr_u25A1__u2580_((com.spire.presentation.packages.sprpcx)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprcew spr_u2121__u2580_(com.spire.presentation.packages.sprctw arg0) {
      com.spire.presentation.packages.sprcew recoveredValue0 = arg0.spr_u253A__u2580_();
      return recoveredValue0;
   }

   public static void spr_u2505__u2580_(com.spire.presentation.packages.sprctw arg0, com.spire.presentation.packages.sprcew arg1) {
      arg0.spr_u2513__u2580_((com.spire.presentation.packages.sprcew)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprzhw spr_u232B__u2580_(com.spire.presentation.packages.sprctw arg0) {
      com.spire.presentation.packages.sprzhw recoveredValue0 = arg0.spr_u2584__u2580_();
      return recoveredValue0;
   }

   public static void spr_u258F__u2580_(com.spire.presentation.packages.sprctw arg0, com.spire.presentation.packages.sprzhw arg1) {
      arg0.spr_u2103__u2580_((com.spire.presentation.packages.sprzhw)(arg1));
      return;
   }

   private void spr_u2513__u2580_(com.spire.presentation.packages.sprcew arg0) {
      this.spr_u2026_ = arg0;
      return;
   }

   public static com.spire.presentation.packages.sprpcx spr_u2517__u2580_(com.spire.presentation.packages.sprctw arg0) {
      com.spire.presentation.packages.sprpcx recoveredValue0 = arg0.spr_u2507__u2581_();
      return recoveredValue0;
   }

   private void spr_u25A1__u2580_(com.spire.presentation.packages.sprpcx arg0) {
      this.spr_u00A9_ = arg0;
      return;
   }

   public static void spr_u2588__u2580_(com.spire.presentation.packages.sprctw arg0, com.spire.presentation.packages.sprtow arg1) {
      arg0.spr_u250A__u2581_((com.spire.presentation.packages.sprtow)(arg1));
      return;
   }

   private void spr_u250A__u2581_(com.spire.presentation.packages.sprtow arg0) {
      this.spr_u2020_ = arg0;
      return;
   }

   private void spr_u2103__u2580_(com.spire.presentation.packages.sprzhw arg0) {
      this.spr_u2019_ = arg0;
      return;
   }

   private void spr_u203B__u257E_(com.spire.presentation.packages.sprzhw arg0) {
      this.spr_u2046_ = arg0;
      return;
   }

   public static com.spire.presentation.packages.sprzhw spr_u253E__u2580_(com.spire.presentation.packages.sprctw arg0) {
      com.spire.presentation.packages.sprzhw recoveredValue0 = arg0.spr_u2557__u257D_();
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprtow spr_u2583__u2580_() {
      com.spire.presentation.packages.sprtow recoveredValue0 = ((com.spire.presentation.packages.sprctw)(this)).spr_u2020_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprjgba.spr_u2156__u201C_((java.lang.String)(("\\s\u007fd3r}x3!pe}Q`i-=vqvpvsg=p|}=qx3|wyvy="))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprtow recoveredValue6 = new com.spire.presentation.packages.sprtow();
      ((com.spire.presentation.packages.sprctw)(this)).spr_u2020_ = recoveredValue6;
      com.spire.presentation.packages.sprtow recoveredValue7 = ((com.spire.presentation.packages.sprctw)(this)).spr_u2020_;
      return (com.spire.presentation.packages.sprtow)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprzhw spr_u2557__u257D_() {
      com.spire.presentation.packages.sprzhw recoveredValue0 = ((com.spire.presentation.packages.sprctw)(this)).spr_u2046_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprtkfa.spr_u2156__u201C_((java.lang.String)(("=j\u001e}Rk\u001caR8\u0013r>w\u0006:Ra\u001ea\u001fa\u001cpRg\u0013jRf\u0017$\u0013`\u0016a\u0016*"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprzhw recoveredValue6 = new com.spire.presentation.packages.sprzhw();
      ((com.spire.presentation.packages.sprctw)(this)).spr_u2046_ = recoveredValue6;
      com.spire.presentation.packages.sprzhw recoveredValue7 = ((com.spire.presentation.packages.sprctw)(this)).spr_u2046_;
      return (com.spire.presentation.packages.sprzhw)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprzhw spr_u2584__u2580_() {
      com.spire.presentation.packages.sprzhw recoveredValue0 = ((com.spire.presentation.packages.sprctw)(this)).spr_u2019_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprjgba.spr_u2156__u201C_((java.lang.String)(("R}qj=|sv=/zwQ`i-=vqvpvsg=p|}=qx3|wyvy="))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprzhw recoveredValue6 = new com.spire.presentation.packages.sprzhw();
      ((com.spire.presentation.packages.sprctw)(this)).spr_u2019_ = recoveredValue6;
      com.spire.presentation.packages.sprzhw recoveredValue7 = ((com.spire.presentation.packages.sprctw)(this)).spr_u2019_;
      return (com.spire.presentation.packages.sprzhw)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprcew spr_u253A__u2580_() {
      com.spire.presentation.packages.sprcew recoveredValue0 = ((com.spire.presentation.packages.sprctw)(this)).spr_u2026_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprtkfa.spr_u2156__u201C_((java.lang.String)(("K\u001ch\u000b$\u001dj\u0017$Nv\u0017g\u0006:Ra\u001ea\u001fa\u001cpRg\u0013jRf\u0017$\u0013`\u0016a\u0016*"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprcew recoveredValue6 = new com.spire.presentation.packages.sprcew();
      ((com.spire.presentation.packages.sprctw)(this)).spr_u2026_ = recoveredValue6;
      com.spire.presentation.packages.sprcew recoveredValue7 = ((com.spire.presentation.packages.sprctw)(this)).spr_u2026_;
      return (com.spire.presentation.packages.sprcew)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprpcx spr_u2507__u2581_() {
      com.spire.presentation.packages.sprpcx recoveredValue0 = ((com.spire.presentation.packages.sprctw)(this)).spr_u00A9_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprjgba.spr_u2156__u201C_((java.lang.String)(("R}qj=|sv=/|{Q`i-=vqvpvsg=p|}=qx3|wyvy="))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprpcx recoveredValue6 = new com.spire.presentation.packages.sprpcx();
      ((com.spire.presentation.packages.sprctw)(this)).spr_u00A9_ = recoveredValue6;
      com.spire.presentation.packages.sprpcx recoveredValue7 = ((com.spire.presentation.packages.sprctw)(this)).spr_u00A9_;
      return (com.spire.presentation.packages.sprpcx)(recoveredValue7);
   }
}
