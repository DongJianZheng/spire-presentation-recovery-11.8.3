package com.spire.presentation.packages;

public class sprgst extends sprvzs {
   private sprgpt spr_u00A9_;
   private sprmyt spr_u2019_;
   private sprdbt spr_u00B6_;
   private sprjht spr_u201C_;
   private sprgvs spr_u2018_;
   private sprhct spr_u2020_;
   private sprtqs spr_u2026_;
   private sprdtt spr_u203C_;
   private sprzru spr_u201D_;
   private static final sprusca spr_u2031_;

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u00B6_ = new sprfpt(this);
      this.spr_u2020_ = new sprwqt(this);
      this.spr_u203C_ = new sprdst(this);
      this.spr_u00A9_ = new sprfst(this);
      this.spr_u2026_ = new sprwst(this);
      this.spr_u2018_ = new sprlwt(this);
   }

   public sprjht spr_u21C6__u2555_/* $VF was: spr⇆╕ */() {
      return this.spr_u201C_;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprncu spr_u2538__u2556_/* $VF was: spr┸╖ */() {
      return this.spr_u2019_;
   }

   public sprgvs spr_u2157__u2556_/* $VF was: spr⅗╖ */() {
      return this.spr_u2018_;
   }

   public sprdbt spr_u2026__u2550_/* $VF was: spr…═ */() {
      return this.spr_u00B6_;
   }

   public sprtqs spr_u2508__u2556_/* $VF was: spr┈╖ */() {
      return this.spr_u2026_;
   }

   public sprdtt spr_u2242__u2551_/* $VF was: spr≂║ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u201C_ != null) {
         this.spr_u201C_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "tnLst");
      }

      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "bldLst");
      }

      if (this.spr_u2019_ != null) {
         this.spr_u2019_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "extLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprgst(sprlnga sprlnga) {
      super(sprlnga);
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   public sprgpt spr_u00AC__u2551_/* $VF was: spr¬║ */() {
      return this.spr_u00A9_;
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

               sprgst sprgst;
               switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        sprgst = this;
                        break;
                     } catch (Exception exception1) {
                        j = i;
                        exception1.printStackTrace();
                        continue;
                     }
                  case 1:
                     try {
                        this.spr_u201D_ = new sprzru(sprlnga);
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        continue;
                     }

                     j = i;
                     continue;
                  case 2:
                     this.spr_u2019_ = new sprmyt(sprlnga);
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
                        sprgst.spr_u201C_ = new sprjht(sprlnga);
                        break;
                     }
                  } catch (Exception exception2) {
                     j = i;
                     exception2.printStackTrace();
                     continue label67;
                  }
               }

               j = i;
            }

            return;
         }
      }
   }

   public sprhct spr_u2510__u2551_/* $VF was: spr┐║ */() {
      return this.spr_u2020_;
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "tnLst";
      astring[1] = "bldLst";
      astring[2] = "extLst";
      spr_u2031_ = new sprusca(astring);
   }

   public sprzru spr_u2517__u2551_/* $VF was: spr┗║ */() {
      return this.spr_u201D_;
   }

   public sprgst() {
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   private void spr_u252F__u2551_(com.spire.presentation.packages.sprjht arg0) {
      this.spr_u201C_ = arg0;
      return;
   }

   private void spr_u2153__u2553_(com.spire.presentation.packages.sprzru arg0) {
      this.spr_u201D_ = arg0;
      return;
   }

   public static com.spire.presentation.packages.sprzru spr_u2506__u2551_(com.spire.presentation.packages.sprgst arg0) {
      com.spire.presentation.packages.sprzru recoveredValue0 = arg0.spr_u3027__u2553_();
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprjht spr_u222B__u2551_(com.spire.presentation.packages.sprgst arg0) {
      com.spire.presentation.packages.sprjht recoveredValue0 = arg0.spr_u00AE__u2550_();
      return recoveredValue0;
   }

   public static void spr_u2022__u2551_(com.spire.presentation.packages.sprgst arg0, com.spire.presentation.packages.sprjht arg1) {
      arg0.spr_u252F__u2551_((com.spire.presentation.packages.sprjht)(arg1));
      return;
   }

   public static void spr_u2103__u2551_(com.spire.presentation.packages.sprgst arg0, com.spire.presentation.packages.sprncu arg1) {
      arg0.spr_u252D__u2556_((com.spire.presentation.packages.sprncu)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprncu spr_u250C__u2551_(com.spire.presentation.packages.sprgst arg0) {
      com.spire.presentation.packages.sprncu recoveredValue0 = arg0.spr_u2155__u2557_();
      return recoveredValue0;
   }

   public static void spr_u2327__u2551_(com.spire.presentation.packages.sprgst arg0, com.spire.presentation.packages.sprzru arg1) {
      arg0.spr_u2153__u2553_((com.spire.presentation.packages.sprzru)(arg1));
      return;
   }

   private void spr_u252D__u2556_(com.spire.presentation.packages.sprncu arg0) {
      com.spire.presentation.packages.sprmyt recoveredValue0 = (com.spire.presentation.packages.sprmyt)(arg0);
      this.spr_u2019_ = recoveredValue0;
      return;
   }

   private com.spire.presentation.packages.sprncu spr_u2155__u2557_() {
      com.spire.presentation.packages.sprmyt recoveredValue0 = ((com.spire.presentation.packages.sprgst)(this)).spr_u2019_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.spregm.spr_u2156__u201C_((java.lang.String)(("\u0018<;+w=97wn2*#\u001e$&ir2>2?2<#r439r57w33626y"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprmyt recoveredValue6 = new com.spire.presentation.packages.sprmyt();
      ((com.spire.presentation.packages.sprgst)(this)).spr_u2019_ = recoveredValue6;
      com.spire.presentation.packages.sprmyt recoveredValue7 = ((com.spire.presentation.packages.sprgst)(this)).spr_u2019_;
      return (com.spire.presentation.packages.sprncu)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprzru spr_u3027__u2553_() {
      com.spire.presentation.packages.sprzru recoveredValue0 = ((com.spire.presentation.packages.sprgst)(this)).spr_u201D_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprsfy.spr_u2156__u201C_((java.lang.String)((":)\u0019>U(\u001b\"U{\u0017+\u0011\u000b\u00063Kg\u0010+\u0010*\u0010)\u0001g\u0016&\u001bg\u0017\"U&\u0011#\u0010#["))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprzru recoveredValue6 = new com.spire.presentation.packages.sprzru();
      ((com.spire.presentation.packages.sprgst)(this)).spr_u201D_ = recoveredValue6;
      com.spire.presentation.packages.sprzru recoveredValue7 = ((com.spire.presentation.packages.sprgst)(this)).spr_u201D_;
      return (com.spire.presentation.packages.sprzru)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprjht spr_u00AE__u2550_() {
      com.spire.presentation.packages.sprjht recoveredValue0 = ((com.spire.presentation.packages.sprgst)(this)).spr_u201C_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.spregm.spr_u2156__u201C_((java.lang.String)(("\u001d9>.r8<2rk&9\u001e$&ir2>2?2<#r439r57w33626y"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprjht recoveredValue6 = new com.spire.presentation.packages.sprjht();
      ((com.spire.presentation.packages.sprgst)(this)).spr_u201C_ = recoveredValue6;
      com.spire.presentation.packages.sprjht recoveredValue7 = ((com.spire.presentation.packages.sprgst)(this)).spr_u201C_;
      return (com.spire.presentation.packages.sprjht)(recoveredValue7);
   }
}
