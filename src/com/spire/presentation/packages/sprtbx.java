package com.spire.presentation.packages;

public class sprtbx extends sprvzs {
   private static final sprusca spr_u00A9_;
   private sprqgx spr_u2019_;
   private sprmhx spr_u00B6_;
   private sprijx spr_u201C_;
   private sprfex spr_u2018_;
   private sprogx spr_u2020_;
   private sprugv spr_u2026_;
   private sprvbx spr_u203C_;
   private sprzuw spr_u201D_;
   private sprdiw spr_u2031_;

   public sprtbx(sprlnga sprlnga) {
      super(sprlnga);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */("a", s1, "http://schemas.openxmlformats.org/drawingml/2006/main");
      if (sprnmga.spr_u3027__u2018_/* $VF was: spr〧‘ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships") == null) {
         sprnmga.spr_u2532__u25A8_/* $VF was: spr┲▨ */("xmlns", "r", null, "http://schemas.openxmlformats.org/officeDocument/2006/relationships");
      }

      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "clrScheme");
      }

      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "fontScheme");
      }

      if (this.spr_u2026_ != null) {
         this.spr_u2026_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "fmtScheme");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprdiw spr_u222C__u2582_/* $VF was: spr∬▂ */() {
      return this.spr_u2031_;
   }

   public sprzuw spr_u322D__u20DF__u2580_/* $VF was: spr㈭⃟▀ */() {
      return this.spr_u201D_;
   }

   public sprijx spr_u2122__u2581_/* $VF was: spr™▁ */() {
      return this.spr_u201C_;
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "clrScheme";
      astring[1] = "fontScheme";
      astring[2] = "fmtScheme";
      spr_u00A9_ = new sprusca(astring);
   }

   public sprfex spr_u257E__u2582_/* $VF was: spr╾▂ */() {
      return this.spr_u2018_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u00B6_ = new sprmdx(this);
      this.spr_u203C_ = new sprfdx(this);
      this.spr_u2018_ = new sprqex(this);
      this.spr_u2020_ = new sprbgx(this);
      this.spr_u201C_ = new spruex(this);
      this.spr_u2019_ = new sprlgx(this);
   }

   public sprqgx spr_u2522__u2582_/* $VF was: spr┢▂ */() {
      return this.spr_u2019_;
   }

   public sprtbx() {
   }

   public sprogx spr_u2026__u2582_/* $VF was: spr…▂ */() {
      return this.spr_u2020_;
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

               sprtbx sprtbx;
               switch (spr_u00A9_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        sprtbx = this;
                        break;
                     } catch (Exception exception1) {
                        j = i;
                        exception1.printStackTrace();
                        continue;
                     }
                  case 1:
                     try {
                        this.spr_u2031_ = new sprdiw(sprlnga);
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        continue;
                     }

                     j = i;
                     continue;
                  case 2:
                     try {
                        this.spr_u2026_ = new sprugv(sprlnga);
                     } catch (Exception exception3) {
                        j = i;
                        exception3.printStackTrace();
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
                        sprtbx.spr_u201D_ = new sprzuw(sprlnga);
                        break;
                     }
                  } catch (Exception exception2) {
                     j = i;
                     exception2.printStackTrace();
                     continue label73;
                  }
               }

               j = i;
            }

            return;
         }
      }
   }

   public sprugv spr_u252B__u2581_/* $VF was: spr┫▁ */() {
      return this.spr_u2026_;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprmhx spr_u2584__u2581_/* $VF was: spr▄▁ */() {
      return this.spr_u00B6_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   public sprvbx spr_u21A0__u2582_/* $VF was: spr↠▂ */() {
      return this.spr_u203C_;
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   private void spr_u2514__u2581_(com.spire.presentation.packages.sprugv arg0) {
      this.spr_u2026_ = arg0;
      return;
   }

   public static com.spire.presentation.packages.sprzuw spr_u2527__u2581_(com.spire.presentation.packages.sprtbx arg0) {
      com.spire.presentation.packages.sprzuw recoveredValue0 = arg0.spr_u2018__u2582_();
      return recoveredValue0;
   }

   public static void spr_u215D__u2581_(com.spire.presentation.packages.sprtbx arg0, com.spire.presentation.packages.sprzuw arg1) {
      arg0.spr_u252E__u2582_((com.spire.presentation.packages.sprzuw)(arg1));
      return;
   }

   public static void spr_u2523__u2582_(com.spire.presentation.packages.sprtbx arg0, com.spire.presentation.packages.sprugv arg1) {
      arg0.spr_u2514__u2581_((com.spire.presentation.packages.sprugv)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprugv spr_u203C__u2582_(com.spire.presentation.packages.sprtbx arg0) {
      com.spire.presentation.packages.sprugv recoveredValue0 = arg0.spr_u2030__u2582_();
      return recoveredValue0;
   }

   private void spr_u252E__u2582_(com.spire.presentation.packages.sprzuw arg0) {
      this.spr_u201D_ = arg0;
      return;
   }

   public static void spr_u00A9__u2582_(com.spire.presentation.packages.sprtbx arg0, com.spire.presentation.packages.sprdiw arg1) {
      arg0.spr_u252D__u2581_((com.spire.presentation.packages.sprdiw)(arg1));
      return;
   }

   private void spr_u252D__u2581_(com.spire.presentation.packages.sprdiw arg0) {
      this.spr_u2031_ = arg0;
      return;
   }

   public static com.spire.presentation.packages.sprdiw spr_u2518__u2581_(com.spire.presentation.packages.sprtbx arg0) {
      com.spire.presentation.packages.sprdiw recoveredValue0 = arg0.spr_u233E__u2582_();
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprdiw spr_u233E__u2582_() {
      com.spire.presentation.packages.sprdiw recoveredValue0 = ((com.spire.presentation.packages.sprtbx)(this)).spr_u2031_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprozz.spr_u2156__u201C_((java.lang.String)(("\u001c\r?\u001as\f=\u0006s_5\f=\u0017\u0000\u0000;\u0006>\u0006mC6\u000f6\u000e6\r'C0\u0002=C1\u0006s\u00027\u00076\u0007}"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprdiw recoveredValue6 = new com.spire.presentation.packages.sprdiw();
      ((com.spire.presentation.packages.sprtbx)(this)).spr_u2031_ = recoveredValue6;
      com.spire.presentation.packages.sprdiw recoveredValue7 = ((com.spire.presentation.packages.sprtbx)(this)).spr_u2031_;
      return (com.spire.presentation.packages.sprdiw)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprugv spr_u2030__u2582_() {
      com.spire.presentation.packages.sprugv recoveredValue0 = ((com.spire.presentation.packages.sprtbx)(this)).spr_u2026_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.spreym.spr_u2156__u201C_((java.lang.String)(("\fg/pcf-lc5%d7Z a&d&7cl/l.l-}cj\"gck&)\"m'l''"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprugv recoveredValue6 = new com.spire.presentation.packages.sprugv();
      ((com.spire.presentation.packages.sprtbx)(this)).spr_u2026_ = recoveredValue6;
      com.spire.presentation.packages.sprugv recoveredValue7 = ((com.spire.presentation.packages.sprtbx)(this)).spr_u2026_;
      return (com.spire.presentation.packages.sprugv)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprzuw spr_u2018__u2582_() {
      com.spire.presentation.packages.sprzuw recoveredValue0 = ((com.spire.presentation.packages.sprtbx)(this)).spr_u201D_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprozz.spr_u2156__u201C_((java.lang.String)((",=\u000f*C<\r6Co\u0000?\u0011\u0000\u0000;\u0006>\u0006mC6\u000f6\u000e6\r'C0\u0002=C1\u0006s\u00027\u00076\u0007}"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprzuw recoveredValue6 = new com.spire.presentation.packages.sprzuw();
      ((com.spire.presentation.packages.sprtbx)(this)).spr_u201D_ = recoveredValue6;
      com.spire.presentation.packages.sprzuw recoveredValue7 = ((com.spire.presentation.packages.sprtbx)(this)).spr_u201D_;
      return (com.spire.presentation.packages.sprzuw)(recoveredValue7);
   }
}
