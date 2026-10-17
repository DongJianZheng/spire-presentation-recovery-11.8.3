package com.spire.presentation.packages;

public class sprqru extends sprvzs {
   public static final boolean spr_u00AE_ = true;
   private static final sprusca spr_u00A9_;
   private boolean spr_u2019_;
   public static final boolean spr_u00B6_ = false;
   private sprjzt spr_u201C_;
   private sprxlu spr_u2018_;
   private boolean spr_u2020_;
   public static final boolean spr_u2026_ = false;
   private boolean spr_u203C_;
   private sprtmu spr_u201D_;
   private sprksu spr_u2031_;

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2031_ = new spranu(this);
      this.spr_u201D_ = new sprlou(this);
   }

   public sprtmu spr_u2511__u2550_/* $VF was: spr┑═ */() {
      return this.spr_u201D_;
   }

   public boolean spr_u244A__u254B_/* $VF was: spr⑊╋ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2019_ = true;
      this.spr_u2020_ = false;
      this.spr_u203C_ = false;
   }

   static {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = "cViewPr";
      astring[1] = "guideLst";
      astring[2] = "snapToGrid";
      astring[3] = "snapToObjects";
      astring[4] = "showGuides";
      spr_u00A9_ = new sprusca(astring);
   }

   public sprqru() {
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

               sprqru sprqru;
               switch (spr_u00A9_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        sprqru = this;
                        break;
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        continue;
                     }
                  case 1:
                     try {
                        this.spr_u201C_ = new sprjzt(sprlnga);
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
                        sprqru.spr_u2018_ = new sprxlu(sprlnga);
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

   public void spr_u2587__u2550_/* $VF was: spr▇═ */(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (!this.spr_u2019_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("snapToGrid", this.spr_u2019_ ? "1" : "0");
      }

      if (this.spr_u2020_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("snapToObjects", this.spr_u2020_ ? "1" : "0");
      }

      if (this.spr_u203C_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("showGuides", this.spr_u203C_ ? "1" : "0");
      }

      this.spr_u2018_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "cViewPr");
      if (this.spr_u201C_ != null) {
         this.spr_u201C_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "guideLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public boolean spr_u2446__u2550_/* $VF was: spr⑆═ */() {
      return this.spr_u2020_;
   }

   public void spr_u2517__u254B_/* $VF was: spr┗╋ */(boolean i) {
      this.spr_u2020_ = (boolean)i;
   }

   public void spr_u2522__u254B_/* $VF was: spr┢╋ */(boolean i) {
      this.spr_u2019_ = (boolean)i;
   }

   public sprxlu spr_u2242__u2556_/* $VF was: spr≂╖ */() {
      return this.spr_u2018_;
   }

   public boolean spr_u2512__u254B_/* $VF was: spr┒╋ */() {
      return this.spr_u2019_;
   }

   public sprksu spr_u253B__u254B_/* $VF was: spr┻╋ */() {
      return this.spr_u2031_;
   }

   public sprjzt spr_u2121__u2550_/* $VF was: spr℡═ */() {
      return this.spr_u201C_;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
      this.spr_u2018_ = new sprxlu();
   }

   public sprqru(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }


   private void spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga reader) {
           while (true) {
               sprlnga sprlnga2 = reader;
               block6: while (true) {
                   if (!sprlnga2.spr_u252D__u2542_()) {
                       reader.spr_u2042__u2542_();
                       return;
                   }
                   if ("xmlns".equals(reader.spr_u258D__u250F_())) {
                       sprlnga2 = reader;
                       continue;
                   }
                   switch (spr_u00A9_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 2: {
                           this.spr_u2019_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block6;
                       }
                       case 3: {
                           this.spr_u2020_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block6;
                       }
                       case 4: {
                           this.spr_u203C_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block6;
                       }
                   }
                   break;
               }
           }
       }

   public static com.spire.presentation.packages.sprjzt spr_u25A7__u2550_(com.spire.presentation.packages.sprqru arg0) {
      com.spire.presentation.packages.sprjzt recoveredValue0 = arg0.spr_u2518__u2550_();
      return recoveredValue0;
   }

   private void spr_u2247__u254B_(com.spire.presentation.packages.sprjzt arg0) {
      this.spr_u201C_ = arg0;
      return;
   }

   public static void spr_u21C6__u254B_(com.spire.presentation.packages.sprqru arg0, com.spire.presentation.packages.sprjzt arg1) {
      arg0.spr_u2247__u254B_((com.spire.presentation.packages.sprjzt)(arg1));
      return;
   }

   private com.spire.presentation.packages.sprjzt spr_u2518__u2550_() {
      com.spire.presentation.packages.sprjzt recoveredValue0 = ((com.spire.presentation.packages.sprqru)(this)).spr_u201C_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprwgaa.spr_u2156__u201C_((java.lang.String)(("\u001ad9sue;ou62\u007f<n0F&~k*0f0g0d!*6k;*7ouk1n0n{"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprjzt recoveredValue6 = new com.spire.presentation.packages.sprjzt();
      ((com.spire.presentation.packages.sprqru)(this)).spr_u201C_ = recoveredValue6;
      com.spire.presentation.packages.sprjzt recoveredValue7 = ((com.spire.presentation.packages.sprqru)(this)).spr_u201C_;
      return (com.spire.presentation.packages.sprjzt)(recoveredValue7);
   }
}
