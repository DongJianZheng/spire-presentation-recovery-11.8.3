package com.spire.presentation.packages;

public class sprxht extends sprvzs {
   private sprvwt spr_u00B6_;
   private sprkbt spr_u201C_;
   private String spr_u2018_;
   private spruct spr_u2020_;
   public static final String spr_u2026_ = "indefinite";
   public static final String spr_u203C_ = "";
   private static final sprusca spr_u201D_;
   private String spr_u2031_;

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "val";
      astring[1] = "tm";
      astring[2] = "fmla";
      spr_u201D_ = new sprusca(astring);
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u201C_ = new sprhdt(this);
      this.spr_u2020_ = new sprwet(this);
   }

   public String spr_u2042__u2554_/* $VF was: spr⁂╔ */() {
      return this.spr_u2018_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2031_ = "indefinite";
      this.spr_u2018_ = "";
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label57:
         while (true) {
            int j = i;

            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label57;
               }

               switch (spr_u201D_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        while (true) {
                           if (true) {
                              this.spr_u00B6_ = new sprvwt(sprlnga);
                              break;
                           }
                        }
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        break;
                     }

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

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (!"indefinite".equals(this.spr_u2031_)) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("tm", this.spr_u2031_);
      }

      if (!"".equals(this.spr_u2018_)) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("fmla", this.spr_u2018_);
      }

      if (this.spr_u00B6_ != null) {
         this.spr_u00B6_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "val");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public String spr_u257B__u2555_/* $VF was: spr╻╕ */() {
      return this.spr_u2031_;
   }

   public sprkbt spr_u251A__u2555_/* $VF was: spr┚╕ */() {
      return this.spr_u201C_;
   }

   public sprxht() {
   }

   public void spr_u2594__u2555_/* $VF was: spr▔╕ */(String s) {
      this.spr_u2031_ = s;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public spruct spr_u21A1__u2554_/* $VF was: spr↡╔ */() {
      return this.spr_u2020_;
   }

   public void spr_u232D__u2555_/* $VF was: spr⌭╕ */(String s) {
      this.spr_u2018_ = s;
   }

   public sprvwt spr_u2157__u2555_/* $VF was: spr⅗╕ */() {
      return this.spr_u00B6_;
   }

   public sprxht(sprlnga sprlnga) {
      super(sprlnga);
   }


   private void spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga reader) {
           while (true) {
               sprlnga sprlnga2 = reader;
               block5: while (true) {
                   if (!sprlnga2.spr_u252D__u2542_()) {
                       reader.spr_u2042__u2542_();
                       return;
                   }
                   if ("xmlns".equals(reader.spr_u258D__u250F_())) {
                       sprlnga2 = reader;
                       continue;
                   }
                   switch (spr_u201D_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 1: {
                           this.spr_u2031_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block5;
                       }
                       case 2: {
                           this.spr_u2018_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block5;
                       }
                   }
                   break;
               }
           }
       }

   public static com.spire.presentation.packages.sprvwt spr_u06E9__u2554_(com.spire.presentation.packages.sprxht arg0) {
      com.spire.presentation.packages.sprvwt recoveredValue0 = arg0.spr_u222F__u2555_();
      return recoveredValue0;
   }

   public static void spr_uFEFF__u2014__u2554_(com.spire.presentation.packages.sprxht arg0, com.spire.presentation.packages.sprvwt arg1) {
      arg0.spr_u233C__u2555_((com.spire.presentation.packages.sprvwt)(arg1));
      return;
   }

   private void spr_u233C__u2555_(com.spire.presentation.packages.sprvwt arg0) {
      this.spr_u00B6_ = arg0;
      return;
   }

   private com.spire.presentation.packages.sprvwt spr_u222F__u2555_() {
      com.spire.presentation.packages.sprvwt recoveredValue0 = ((com.spire.presentation.packages.sprxht)(this)).spr_u00B6_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprboc.spr_u2156__u201C_((java.lang.String)(("uRVE\u001aSTY\u001a\u0000L]V\u0002\u001aYVYWYTH\u001a_[R\u001a^_\u001c[X^Y^\u0012"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprvwt recoveredValue6 = new com.spire.presentation.packages.sprvwt();
      ((com.spire.presentation.packages.sprxht)(this)).spr_u00B6_ = recoveredValue6;
      com.spire.presentation.packages.sprvwt recoveredValue7 = ((com.spire.presentation.packages.sprxht)(this)).spr_u00B6_;
      return (com.spire.presentation.packages.sprvwt)(recoveredValue7);
   }
}
