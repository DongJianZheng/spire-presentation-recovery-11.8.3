package com.spire.presentation.packages;

import com.spire.presentation.TextShapeType;

public class sprezv extends sprvzs {
   private sprzhw spr_u2020_;
   private sprmvv spr_u2026_;
   private static final sprusca spr_u203C_;
   private TextShapeType spr_u201D_;
   private sprgsv spr_u2031_;

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u201D_ = TextShapeType.NONE;
   }

   public sprmvv spr_u2339__u257D_/* $VF was: spr⌹╽ */() {
      return this.spr_u2026_;
   }

   public sprezv() {
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "avLst";
      astring[1] = "prst";
      spr_u203C_ = new sprusca(astring);
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) throws Exception {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label50:
         while (true) {
            int j = i;

            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label50;
               }

               switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     this.spr_u2020_ = new sprzhw(sprlnga);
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
      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("prst", sprzps.spr_u2588__u2555_/* $VF was: spr█╕ */(this.spr_u201D_));
      if (this.spr_u2020_ != null) {
         this.spr_u2020_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "avLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprzhw spr_u253B__u257E_/* $VF was: spr┻╾ */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2026_ = new spretv(this);
      this.spr_u2031_ = new sprebw(this);
   }

   public sprezv(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public sprgsv spr_u250E__u257E_/* $VF was: spr┎╾ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public void spr_u2503__u257D_/* $VF was: spr┃╽ */(TextShapeType textshapetype) {
      this.spr_u201D_ = textshapetype;
   }

   public TextShapeType spr_u06E9__u2578_/* $VF was: spr۩╸ */() {
      return this.spr_u201D_;
   }


   private void spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga reader) {
           while (true) {
               sprlnga sprlnga2 = reader;
               block4: while (true) {
                   if (!sprlnga2.spr_u252D__u2542_()) {
                       reader.spr_u2042__u2542_();
                       return;
                   }
                   if ("xmlns".equals(reader.spr_u258D__u250F_())) {
                       sprlnga2 = reader;
                       continue;
                   }
                   switch (spr_u203C_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 1: {
                           this.spr_u201D_ = sprzps.spr_u251E__u2512_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block4;
                       }
                   }
                   break;
               }
           }
       }

   private void spr_u203B__u257E_(com.spire.presentation.packages.sprzhw arg0) {
      this.spr_u2020_ = arg0;
      return;
   }

   public static com.spire.presentation.packages.sprzhw spr_u2588__u257D_(com.spire.presentation.packages.sprezv arg0) {
      com.spire.presentation.packages.sprzhw recoveredValue0 = arg0.spr_u2557__u257D_();
      return recoveredValue0;
   }

   public static void spr_u233C__u257D_(com.spire.presentation.packages.sprezv arg0, com.spire.presentation.packages.sprzhw arg1) {
      arg0.spr_u203B__u257E_((com.spire.presentation.packages.sprzhw)(arg1));
      return;
   }

   private com.spire.presentation.packages.sprzhw spr_u2557__u257D_() {
      com.spire.presentation.packages.sprzhw recoveredValue0 = ((com.spire.presentation.packages.sprezv)(this)).spr_u2020_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprtwg.spr_u2156__u201C_((java.lang.String)((")\u000e\n\u0019F\u000f\b\u0005F\\\u0007\u0016*\u0013\u0012^F\u0005\n\u0005\u000b\u0005\b\u0014F\u0003\u0007\u000eF\u0002\u0003@\u0007\u0004\u0002\u0005\u0002N"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprzhw recoveredValue6 = new com.spire.presentation.packages.sprzhw();
      ((com.spire.presentation.packages.sprezv)(this)).spr_u2020_ = recoveredValue6;
      com.spire.presentation.packages.sprzhw recoveredValue7 = ((com.spire.presentation.packages.sprezv)(this)).spr_u2020_;
      return (com.spire.presentation.packages.sprzhw)(recoveredValue7);
   }
}
