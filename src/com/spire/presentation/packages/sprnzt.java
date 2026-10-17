package com.spire.presentation.packages;

public class sprnzt extends sprvzs {
   private sprtqs spr_u2018_;
   private sprgvs spr_u2020_;
   private static final sprusca spr_u2026_;
   public static final boolean spr_u203C_ = false;
   private sprnyt spr_u201D_;
   private boolean spr_u2031_;

   public void spr_u2551__u2551_/* $VF was: spr║║ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "extLst";
      astring[1] = "updateAutomatic";
      spr_u2026_ = new sprusca(astring);
   }

   public sprnzt(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public sprtqs spr_u2508__u2556_/* $VF was: spr┈╖ */() {
      return this.spr_u2018_;
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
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

               switch (spr_u2026_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     this.spr_u201D_ = new sprnyt(sprlnga);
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
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprnzt() {
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u2031_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("updateAutomatic", this.spr_u2031_ ? "1" : "0");
      }

      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "extLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2018_ = new sprnbu(this);
      this.spr_u2020_ = new sprwgu(this);
   }

   public sprncu spr_u2538__u2556_/* $VF was: spr┸╖ */() {
      return this.spr_u201D_;
   }

   public boolean spr_u2500__u2551_/* $VF was: spr─║ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2031_ = false;
   }

   public sprgvs spr_u2157__u2556_/* $VF was: spr⅗╖ */() {
      return this.spr_u2020_;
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
                   switch (spr_u2026_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 1: {
                           this.spr_u2031_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block4;
                       }
                   }
                   break;
               }
           }
       }

   public static void spr_u2158__u2551_(com.spire.presentation.packages.sprnzt arg0, com.spire.presentation.packages.sprncu arg1) {
      arg0.spr_u252D__u2556_((com.spire.presentation.packages.sprncu)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprncu spr_u2120__u2551_(com.spire.presentation.packages.sprnzt arg0) {
      com.spire.presentation.packages.sprncu recoveredValue0 = arg0.spr_u2155__u2557_();
      return recoveredValue0;
   }

   private void spr_u252D__u2556_(com.spire.presentation.packages.sprncu arg0) {
      com.spire.presentation.packages.sprnyt recoveredValue0 = (com.spire.presentation.packages.sprnyt)(arg0);
      this.spr_u201D_ = recoveredValue0;
      return;
   }

   private com.spire.presentation.packages.sprncu spr_u2155__u2557_() {
      com.spire.presentation.packages.sprnyt recoveredValue0 = ((com.spire.presentation.packages.sprnzt)(this)).spr_u201D_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprjry.spr_u2156__u201C_((java.lang.String)((".p\rgAq\u000f{A\"\u0004f\u0015R\u0012j_>\u0004r\u0004s\u0004p\u0015>\u0002\u007f\u000f>\u0003{A\u007f\u0005z\u0004zO"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprnyt recoveredValue6 = new com.spire.presentation.packages.sprnyt();
      ((com.spire.presentation.packages.sprnzt)(this)).spr_u201D_ = recoveredValue6;
      com.spire.presentation.packages.sprnyt recoveredValue7 = ((com.spire.presentation.packages.sprnzt)(this)).spr_u201D_;
      return (com.spire.presentation.packages.sprncu)(recoveredValue7);
   }
}
