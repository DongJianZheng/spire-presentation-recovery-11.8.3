package com.spire.presentation.packages;

public class sprmgw extends sprvzs {
   public static final boolean spr_uFE3B_ = false;
   private boolean spr_u203B_;
   public static final boolean spr_u00A7_ = false;
   public static final boolean spr_u2046_ = false;
   public static final boolean spr_u2122_ = false;
   private boolean spr_u2021_;
   private static final sprusca spr_u2022_;
   private sprzzv spr_u00AE_;
   private boolean spr_u00A9_;
   private boolean spr_u2019_;
   private sprgvs spr_u00B6_;
   private boolean spr_u201C_;
   private boolean spr_u2018_;
   public static final boolean spr_u2020_ = false;
   public static final boolean spr_u2026_ = false;
   public static final boolean spr_u203C_ = false;
   private boolean spr_u201D_;
   private sprtqs spr_u2031_;

   public boolean spr_u2526__u257C_/* $VF was: spr┦╼ */() {
      return this.spr_u203B_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u201D_ = this.spr_u2019_ = false;
      this.spr_u201C_ = false;
      this.spr_u2021_ = false;
      this.spr_u00A9_ = false;
      this.spr_u2018_ = false;
      this.spr_u203B_ = false;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public void spr_u25A1__u257C_/* $VF was: spr□╼ */(boolean i) {
      this.spr_u2018_ = (boolean)i;
   }

   public boolean spr_u2538__u257F_/* $VF was: spr┸╿ */() {
      return this.spr_u201D_;
   }

   public boolean spr_u201C__u257D_/* $VF was: spr“╽ */() {
      return this.spr_u2019_;
   }

   public sprmgw() {
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u2019_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("noGrp", this.spr_u2019_ ? "1" : "0");
      }

      if (this.spr_u201D_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("noUngrp", this.spr_u201D_ ? "1" : "0");
      }

      if (this.spr_u201C_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("noSelect", this.spr_u201C_ ? "1" : "0");
      }

      if (this.spr_u2021_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("noRot", this.spr_u2021_ ? "1" : "0");
      }

      if (this.spr_u00A9_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("noChangeAspect", this.spr_u00A9_ ? "1" : "0");
      }

      if (this.spr_u2018_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("noMove", this.spr_u2018_ ? "1" : "0");
      }

      if (this.spr_u203B_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("noResize", this.spr_u203B_ ? "1" : "0");
      }

      if (this.spr_u00AE_ != null) {
         this.spr_u00AE_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "extLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public void spr_u232C__u257C_/* $VF was: spr⌬╼ */(boolean i) {
      this.spr_u00A9_ = (boolean)i;
   }

   public sprmgw(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public void spr_u215C__u257F_/* $VF was: spr⅜╿ */(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   public sprtqs spr_u2508__u2556_/* $VF was: spr┈╖ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2031_ = new sprcjw(this);
      this.spr_u00B6_ = new sprhnw(this);
   }

   public boolean spr_u2242__u257D_/* $VF was: spr≂╽ */() {
      return this.spr_u2021_;
   }

   public void spr_uFE3C__u257C_/* $VF was: spr︼╼ */(boolean i) {
      this.spr_u203B_ = (boolean)i;
   }

   public sprgvs spr_u2157__u2556_/* $VF was: spr⅗╖ */() {
      return this.spr_u00B6_;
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

               switch (spr_u2022_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     this.spr_u00AE_ = new sprzzv(sprlnga);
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

   public void spr_u2509__u257C_/* $VF was: spr┉╼ */(boolean i) {
      this.spr_u2019_ = (boolean)i;
   }

   public boolean spr_u21C7__u257C_/* $VF was: spr⇇╼ */() {
      return this.spr_u00A9_;
   }

   public void spr_u25D0__u257B_/* $VF was: spr◐╻ */(boolean i) {
      this.spr_u2021_ = (boolean)i;
   }

   public sprncu spr_u2538__u2556_/* $VF was: spr┸╖ */() {
      return this.spr_u00AE_;
   }

   public void spr_u215B__u257B_/* $VF was: spr⅛╻ */(boolean i) {
      this.spr_u201C_ = (boolean)i;
   }

   public boolean spr_u2581__u257C_/* $VF was: spr▁╼ */() {
      return this.spr_u2018_;
   }

   public boolean spr_u2121__u257C_/* $VF was: spr℡╼ */() {
      return this.spr_u201C_;
   }

   static {
      String[] astring = new String[8];
      boolean flag = true;
      astring[0] = "extLst";
      astring[1] = "noGrp";
      astring[2] = "noUngrp";
      astring[3] = "noSelect";
      astring[4] = "noRot";
      astring[5] = "noChangeAspect";
      astring[6] = "noMove";
      astring[7] = "noResize";
      spr_u2022_ = new sprusca(astring);
   }


   private void spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga reader) {
           while (true) {
               sprlnga sprlnga2 = reader;
               block10: while (true) {
                   if (!sprlnga2.spr_u252D__u2542_()) {
                       reader.spr_u2042__u2542_();
                       return;
                   }
                   if ("xmlns".equals(reader.spr_u258D__u250F_())) {
                       sprlnga2 = reader;
                       continue;
                   }
                   switch (spr_u2022_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 1: {
                           this.spr_u2019_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block10;
                       }
                       case 2: {
                           this.spr_u201D_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block10;
                       }
                       case 3: {
                           this.spr_u201C_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block10;
                       }
                       case 4: {
                           this.spr_u2021_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block10;
                       }
                       case 5: {
                           this.spr_u00A9_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block10;
                       }
                       case 6: {
                           this.spr_u2018_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block10;
                       }
                       case 7: {
                           this.spr_u203B_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block10;
                       }
                   }
                   break;
               }
           }
       }

   public static com.spire.presentation.packages.sprncu spr_u2586__u257E_(com.spire.presentation.packages.sprmgw arg0) {
      com.spire.presentation.packages.sprncu recoveredValue0 = arg0.spr_u2155__u2557_();
      return recoveredValue0;
   }

   public static void spr_u201D__u257F_(com.spire.presentation.packages.sprmgw arg0, com.spire.presentation.packages.sprncu arg1) {
      arg0.spr_u252D__u2556_((com.spire.presentation.packages.sprncu)(arg1));
      return;
   }

   private void spr_u252D__u2556_(com.spire.presentation.packages.sprncu arg0) {
      com.spire.presentation.packages.sprzzv recoveredValue0 = (com.spire.presentation.packages.sprzzv)(arg0);
      this.spr_u00AE_ = recoveredValue0;
      return;
   }

   private com.spire.presentation.packages.sprncu spr_u2155__u2557_() {
      com.spire.presentation.packages.sprzzv recoveredValue0 = ((com.spire.presentation.packages.sprmgw)(this)).spr_u00AE_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprlida.spr_u2156__u201C_((java.lang.String)(("^\u0013}\u00041\u0012\u007f\u00181At\u0005e1b\t/]t\u0011t\u0010t\u0013e]r\u001c\u007f]s\u00181\u001cu\u0019t\u0019?"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprzzv recoveredValue6 = new com.spire.presentation.packages.sprzzv();
      ((com.spire.presentation.packages.sprmgw)(this)).spr_u00AE_ = recoveredValue6;
      com.spire.presentation.packages.sprzzv recoveredValue7 = ((com.spire.presentation.packages.sprmgw)(this)).spr_u00AE_;
      return (com.spire.presentation.packages.sprncu)(recoveredValue7);
   }
}
