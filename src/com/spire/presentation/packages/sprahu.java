package com.spire.presentation.packages;

public class sprahu extends sprvzs {
   private sprsxt spr_u2122_;
   private sprsxt spr_u2021_;
   private sprfgu spr_u2022_;
   private sprkav spr_u00AE_;
   private sprsxt spr_u00A9_;
   private sproxt spr_u2019_;
   private sprfgu spr_u00B6_;
   private sproxt spr_u201C_;
   private sproxt spr_u2018_;
   private sprfgu spr_u2020_;
   private static final sprusca spr_u2026_;
   private sprfgu spr_u203C_;
   private sprsxt spr_u201D_;
   private sproxt spr_u2031_;

   public sprsxt spr_u2518__u254B_/* $VF was: spr┘╋ */() {
      return this.spr_u2122_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      this.spr_u00AE_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "font");
      if (this.spr_u2022_ != null) {
         this.spr_u2022_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "regular");
      }

      if (this.spr_u00B6_ != null) {
         this.spr_u00B6_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "bold");
      }

      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "italic");
      }

      if (this.spr_u2020_ != null) {
         this.spr_u2020_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "boldItalic");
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

         label87:
         while (true) {
            int j = i;

            label85:
            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label87;
               }

               sprahu sprahu;
               switch (spr_u2026_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        sprahu = this;
                        break;
                     } catch (Exception exception3) {
                        j = i;
                        exception3.printStackTrace();
                        continue;
                     }
                  case 1:
                     try {
                        this.spr_u2022_ = new sprfgu(sprlnga);
                     } catch (Exception exception2) {
                        j = i;
                        exception2.printStackTrace();
                        continue;
                     }

                     j = i;
                     continue;
                  case 2:
                     try {
                        this.spr_u00B6_ = new sprfgu(sprlnga);
                     } catch (Exception exception1) {
                        j = i;
                        exception1.printStackTrace();
                        continue;
                     }

                     j = i;
                     continue;
                  case 3:
                     try {
                        this.spr_u203C_ = new sprfgu(sprlnga);
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        continue;
                     }

                     j = i;
                     continue;
                  case 4:
                     try {
                        this.spr_u2020_ = new sprfgu(sprlnga);
                     } catch (Exception exception5) {
                        j = i;
                        exception5.printStackTrace();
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
                        sprahu.spr_u00AE_ = new sprkav(sprlnga);
                        break;
                     }
                  } catch (Exception exception4) {
                     j = i;
                     exception4.printStackTrace();
                     continue label85;
                  }
               }

               j = i;
            }

            return;
         }
      }
   }

   public sprkav spr_u250B__u00AC_/* $VF was: spr┋¬ */() {
      return this.spr_u00AE_;
   }

   public sproxt spr_u2501__u254B_/* $VF was: spr━╋ */() {
      return this.spr_u2019_;
   }

   public sprahu(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public sprsxt spr_u233B__u254B_/* $VF was: spr⌻╋ */() {
      return this.spr_u201D_;
   }

   public sprahu() {
   }

   static {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = "font";
      astring[1] = "regular";
      astring[2] = "bold";
      astring[3] = "italic";
      astring[4] = "boldItalic";
      spr_u2026_ = new sprusca(astring);
   }

   public sprfgu spr_u2500__u254B_/* $VF was: spr─╋ */() {
      return this.spr_u2022_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   public sproxt spr_u2519__u2550_/* $VF was: spr┙═ */() {
      return this.spr_u201C_;
   }

   public sprsxt spr_u2541__u2550_/* $VF was: spr╁═ */() {
      return this.spr_u00A9_;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
      this.spr_u00AE_ = new sprkav();
   }

   public sprsxt spr_u201D__u254B_/* $VF was: spr”╋ */() {
      return this.spr_u2021_;
   }

   public sprfgu spr_u251B__u2550_/* $VF was: spr┛═ */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u201C_ = new sprpxt(this);
      this.spr_u2122_ = new sprxzt(this);
      this.spr_u2018_ = new sprvau(this);
      this.spr_u00A9_ = new spribu(this);
      this.spr_u2031_ = new sprjgu(this);
      this.spr_u201D_ = new sprgbu(this);
      this.spr_u2019_ = new sprthu(this);
      this.spr_u2021_ = new spriiu(this);
   }

   public sproxt spr_u2527__u254B_/* $VF was: spr┧╋ */() {
      return this.spr_u2031_;
   }

   public sprfgu spr_u322D__u20DF__u2511_/* $VF was: spr㈭⃟┑ */() {
      return this.spr_u203C_;
   }

   public sprfgu spr_u322B__u20E1__u2511_/* $VF was: spr㈫⃡┑ */() {
      return this.spr_u00B6_;
   }

   public sproxt spr_u252B__u254B_/* $VF was: spr┫╋ */() {
      return this.spr_u2018_;
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static void spr_u250C__u2550_(com.spire.presentation.packages.sprahu arg0, com.spire.presentation.packages.sprfgu arg1) {
      arg0.spr_u00A9__u254B_((com.spire.presentation.packages.sprfgu)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprfgu spr_u2517__u2550_(com.spire.presentation.packages.sprahu arg0) {
      com.spire.presentation.packages.sprfgu recoveredValue0 = arg0.spr_u252E__u2550_();
      return recoveredValue0;
   }

   public static void spr_u2530__u2550_(com.spire.presentation.packages.sprahu arg0, com.spire.presentation.packages.sprfgu arg1) {
      arg0.spr_u2516__u2550_((com.spire.presentation.packages.sprfgu)(arg1));
      return;
   }

   private void spr_u2516__u2550_(com.spire.presentation.packages.sprfgu arg0) {
      this.spr_u203C_ = arg0;
      return;
   }

   private void spr_u253A__u254B_(com.spire.presentation.packages.sprfgu arg0) {
      this.spr_u2020_ = arg0;
      return;
   }

   public static com.spire.presentation.packages.sprfgu spr_u3028__u2550_(com.spire.presentation.packages.sprahu arg0) {
      com.spire.presentation.packages.sprfgu recoveredValue0 = arg0.spr_u25D0__u2550_();
      return recoveredValue0;
   }

   private void spr_u2525__u2550_(com.spire.presentation.packages.sprfgu arg0) {
      this.spr_u2022_ = arg0;
      return;
   }

   public static void spr_u253F__u2550_(com.spire.presentation.packages.sprahu arg0, com.spire.presentation.packages.sprfgu arg1) {
      arg0.spr_u253A__u254B_((com.spire.presentation.packages.sprfgu)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprfgu spr_u2440__u254B_(com.spire.presentation.packages.sprahu arg0) {
      com.spire.presentation.packages.sprfgu recoveredValue0 = arg0.spr_u257A__u2550_();
      return recoveredValue0;
   }

   private void spr_u00A9__u254B_(com.spire.presentation.packages.sprfgu arg0) {
      this.spr_u00B6_ = arg0;
      return;
   }

   public static void spr_u2243__u254B_(com.spire.presentation.packages.sprahu arg0, com.spire.presentation.packages.sprfgu arg1) {
      arg0.spr_u2525__u2550_((com.spire.presentation.packages.sprfgu)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprfgu spr_u2533__u2550_(com.spire.presentation.packages.sprahu arg0) {
      com.spire.presentation.packages.sprfgu recoveredValue0 = arg0.spr_u2026__u254B_();
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprfgu spr_u257A__u2550_() {
      com.spire.presentation.packages.sprfgu recoveredValue0 = ((com.spire.presentation.packages.sprahu)(this)).spr_u2020_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprdwk.spr_u2156__u201C_((java.lang.String)(("`_CH\u000f^AT\u000f\rM^CUfEN]FR\u0011\u0011J]J\\J_[\u0011LPA\u0011MT\u000fPKUJU\u0001"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprfgu recoveredValue6 = new com.spire.presentation.packages.sprfgu();
      ((com.spire.presentation.packages.sprahu)(this)).spr_u2020_ = recoveredValue6;
      com.spire.presentation.packages.sprfgu recoveredValue7 = ((com.spire.presentation.packages.sprahu)(this)).spr_u2020_;
      return (com.spire.presentation.packages.sprfgu)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprfgu spr_u25D0__u2550_() {
      com.spire.presentation.packages.sprfgu recoveredValue0 = ((com.spire.presentation.packages.sprahu)(this)).spr_u203C_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprfhfa.spr_u2156__u201C_((java.lang.String)(("\u0019E:RvD8Nv\u0017?_7G?Hh\u000b3G3F3E\"\u000b5J8\u000b4NvJ2O3Ox"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprfgu recoveredValue6 = new com.spire.presentation.packages.sprfgu();
      ((com.spire.presentation.packages.sprahu)(this)).spr_u203C_ = recoveredValue6;
      com.spire.presentation.packages.sprfgu recoveredValue7 = ((com.spire.presentation.packages.sprahu)(this)).spr_u203C_;
      return (com.spire.presentation.packages.sprfgu)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprfgu spr_u2026__u254B_() {
      com.spire.presentation.packages.sprfgu recoveredValue0 = ((com.spire.presentation.packages.sprahu)(this)).spr_u2022_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprdwk.spr_u2156__u201C_((java.lang.String)(("~A]V\u0011@_J\u0011\u0013CJVZ]NC\u0011\u0011J]J\\J_[\u0011LPA\u0011MT\u000fPKUJU\u0001"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprfgu recoveredValue6 = new com.spire.presentation.packages.sprfgu();
      ((com.spire.presentation.packages.sprahu)(this)).spr_u2022_ = recoveredValue6;
      com.spire.presentation.packages.sprfgu recoveredValue7 = ((com.spire.presentation.packages.sprahu)(this)).spr_u2022_;
      return (com.spire.presentation.packages.sprfgu)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprfgu spr_u252E__u2550_() {
      com.spire.presentation.packages.sprfgu recoveredValue0 = ((com.spire.presentation.packages.sprahu)(this)).spr_u00B6_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprfhfa.spr_u2156__u201C_((java.lang.String)(("\u0019E:RvD8Nv\u00174D:Oh\u000b3G3F3E\"\u000b5J8\u000b4NvJ2O3Ox"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprfgu recoveredValue6 = new com.spire.presentation.packages.sprfgu();
      ((com.spire.presentation.packages.sprahu)(this)).spr_u00B6_ = recoveredValue6;
      com.spire.presentation.packages.sprfgu recoveredValue7 = ((com.spire.presentation.packages.sprahu)(this)).spr_u00B6_;
      return (com.spire.presentation.packages.sprfgu)(recoveredValue7);
   }
}
