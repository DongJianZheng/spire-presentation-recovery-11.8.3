package com.spire.presentation.packages;

import com.spire.presentation.drawing.BlackWhiteMode;

public class sprgnw extends sprvzs {
   private sprhmw spr_u00A7_;
   private sprgvx spr_u2046_;
   private sprtiw spr_u2122_;
   private sprzzv spr_u2021_;
   private sprrxs spr_u2022_;
   private sprdkv spr_u00AE_;
   public static final BlackWhiteMode spr_u00A9_ = BlackWhiteMode.NONE;
   private sprlev spr_u2019_;
   private BlackWhiteMode spr_u00B6_;
   private static final sprusca spr_u201C_;
   private sprvwu spr_u2018_;
   private sprrxs spr_u2020_;
   private sprgvx spr_u2026_;
   private sprslw spr_u203C_;
   private sprtqs spr_u201D_;
   private sprgvs spr_u2031_;

   public sprtiw spr_u322B__u20E1__u257B_/* $VF was: spr㈫⃡╻ */() {
      return this.spr_u2122_;
   }

   public sprdkv spr_u2242__u257B_/* $VF was: spr≂╻ */() {
      return this.spr_u00AE_;
   }

   public sprtqs spr_u2508__u2556_/* $VF was: spr┈╖ */() {
      return this.spr_u201D_;
   }

   public sprgvs spr_u2157__u2556_/* $VF was: spr⅗╖ */() {
      return this.spr_u2031_;
   }

   public sprhmw spr_u251E__u254B_/* $VF was: spr┞╋ */() {
      return this.spr_u00A7_;
   }

   public void spr_u2157__u254B_/* $VF was: spr⅗╋ */(sprgvx sprgvx) {
      this.spr_u2046_ = sprgvx;
   }

   public void spr_u257D__u2578_/* $VF was: spr╽╸ */(BlackWhiteMode blackwhitemode) {
      this.spr_u00B6_ = blackwhitemode;
   }

   static {
      String[] astring = new String[12];
      boolean flag = true;
      astring[0] = "xfrm";
      astring[1] = "noFill";
      astring[2] = "solidFill";
      astring[3] = "gradFill";
      astring[4] = "blipFill";
      astring[5] = "pattFill";
      astring[6] = "grpFill";
      astring[7] = "effectLst";
      astring[8] = "effectDag";
      astring[9] = "scene3d";
      astring[10] = "extLst";
      astring[11] = "bwMode";
      spr_u201C_ = new sprusca(astring);
   }

   public sprgvx spr_u250E__u2544_/* $VF was: spr┎╄ */() {
      return this.spr_u2026_;
   }

   public sprgvx spr_u2556__u254B_/* $VF was: spr╖╋ */() {
      return this.spr_u2046_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u00B6_ = spr_u00A9_;
   }

   public sprgnw() {
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) throws Exception {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label61:
         while (true) {
            int j = i;

            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label61;
               }

               switch (spr_u201C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     this.spr_u00A7_ = new sprhmw(sprlnga);
                     j = i;
                     break;
                  case 1:
                     this.spr_u2046_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("noFill", new sprguv(sprlnga));
                     j = i;
                     break;
                  case 2:
                     this.spr_u2046_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("solidFill", new sprykv(sprlnga));
                     j = i;
                     break;
                  case 3:
                     this.spr_u2046_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("gradFill", new sprzgw(sprlnga));
                     j = i;
                     break;
                  case 4:
                     this.spr_u2046_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("blipFill", new sprmzw(sprlnga));
                     j = i;
                     break;
                  case 5:
                     this.spr_u2046_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("pattFill", new sproaw(sprlnga));
                     j = i;
                     break;
                  case 6:
                     this.spr_u2046_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("grpFill", new sprljw(sprlnga));
                     j = i;
                     break;
                  case 7:
                     this.spr_u2026_ = sprgvx.spr_u2540__u2584_/* $VF was: spr╀▄ */("effectLst", new sprttw(sprlnga));
                     j = i;
                     break;
                  case 8:
                     this.spr_u2026_ = sprgvx.spr_u00AE__u2585_/* $VF was: spr®▅ */("effectDag", new sprhyw(sprlnga));
                     j = i;
                     break;
                  case 9:
                     this.spr_u00AE_ = new sprdkv(sprlnga);
                     j = i;
                     break;
                  case 10:
                     this.spr_u2021_ = new sprzzv(sprlnga);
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
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u203C_ = new spreow(this);
      this.spr_u2122_ = new sprgdw(this);
      this.spr_u2020_ = new sprnkw(this);
      this.spr_u2022_ = new sprnmw(this);
      this.spr_u2019_ = new sprdkw(this);
      this.spr_u2018_ = new sprqjw(this);
      this.spr_u201D_ = new sprsew(this);
      this.spr_u2031_ = new sprjfw(this);
   }

   public sprslw spr_u251F__u257C_/* $VF was: spr┟╼ */() {
      return this.spr_u203C_;
   }

   public BlackWhiteMode spr_u2021__u2578_/* $VF was: spr‡╸ */() {
      return this.spr_u00B6_;
   }

   public sprvwu spr_u254B__u257A_/* $VF was: spr╋╺ */() {
      return this.spr_u2018_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u00B6_ != spr_u00A9_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("bwMode", sprqps.spr_u00AE__u2555_/* $VF was: spr®╕ */(this.spr_u00B6_));
      }

      if (this.spr_u00A7_ != null) {
         this.spr_u00A7_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "xfrm");
      }

      sprgnw sprgnw;
      label60: {
         if (this.spr_u2046_ != null) {
            switch (spr_u201C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(this.spr_u2046_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
               case 1:

                  this.spr_u2046_.<sprguv>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, this.spr_u2046_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprgnw = this;
                  break label60;
               case 2:
                  this.spr_u2046_.<sprykv>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, this.spr_u2046_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprgnw = this;
                  break label60;
               case 3:
                  this.spr_u2046_.<sprzgw>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, this.spr_u2046_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprgnw = this;
                  break label60;
               case 4:
                  this.spr_u2046_.<sprmzw>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, this.spr_u2046_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprgnw = this;
                  break label60;
               case 5:
                  this.spr_u2046_.<sproaw>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, this.spr_u2046_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprgnw = this;
                  break label60;
               case 6:
                  this.spr_u2046_.<sprljw>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, this.spr_u2046_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprgnw = this;
                  break label60;
            }
         }

         sprgnw = this;
      }

      label49: {
         if (sprgnw.spr_u2026_ != null) {
            switch (spr_u201C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(this.spr_u2026_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
               case 7:

                  this.spr_u2026_.<sprttw>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, this.spr_u2026_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprgnw = this;
                  break label49;
               case 8:
                  this.spr_u2026_.<sprhyw>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, this.spr_u2026_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprgnw = this;
                  break label49;
            }
         }

         sprgnw = this;
      }

      if (sprgnw.spr_u00AE_ != null) {
         this.spr_u00AE_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "scene3d");
      }

      if (this.spr_u2021_ != null) {
         this.spr_u2021_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "extLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public void spr_u2517__u2578_/* $VF was: spr┗╸ */(sprgvx sprgvx) {
      this.spr_u2026_ = sprgvx;
   }

   public sprgnw(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public sprncu spr_u2538__u2556_/* $VF was: spr┸╖ */() {
      return this.spr_u2021_;
   }

   public sprrxs spr_u2592__u254B_/* $VF was: spr▒╋ */() {
      return this.spr_u2020_;
   }

   public sprlev spr_u251D__u257B_/* $VF was: spr┝╻ */() {
      return this.spr_u2019_;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprrxs spr_u2512__u2578_/* $VF was: spr┒╸ */() {
      return this.spr_u2022_;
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
                   switch (spr_u201C_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 11: {
                           this.spr_u00B6_ = BlackWhiteMode.getBlackWhiteModeFromValue((int)sprqps.spr_u251E__u2512_((String)reader.spr_u2540_()).getValue());
                           sprlnga2 = reader;
                           continue block4;
                       }
                   }
                   break;
               }
           }
       }

   private void spr_u253C__u257F_(com.spire.presentation.packages.sprhmw arg0) {
      this.spr_u00A7_ = arg0;
      return;
   }

   private void spr_u2522__u257A_(com.spire.presentation.packages.sprdkv arg0) {
      this.spr_u00AE_ = arg0;
      return;
   }

   public static com.spire.presentation.packages.sprdkv spr_u322D__u20DF__u257F_(com.spire.presentation.packages.sprgnw arg0) {
      com.spire.presentation.packages.sprdkv recoveredValue0 = arg0.spr_u25A9__u257A_();
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprgvx spr_u2532__u257F_(com.spire.presentation.packages.sprgnw arg0, java.lang.String arg1) {
      com.spire.presentation.packages.sprgvx recoveredValue0 = arg0.spr_u2546__u254B_((java.lang.String)(arg1));
      return recoveredValue0;
   }

   public static void spr_uFEFF__u2014__u257F_(com.spire.presentation.packages.sprgnw arg0, com.spire.presentation.packages.sprhmw arg1) {
      arg0.spr_u253C__u257F_((com.spire.presentation.packages.sprhmw)(arg1));
      return;
   }

   public static void spr_u322D__u20DF__u257E_(com.spire.presentation.packages.sprgnw arg0, com.spire.presentation.packages.sprdkv arg1) {
      arg0.spr_u2522__u257A_((com.spire.presentation.packages.sprdkv)(arg1));
      return;
   }

   public static void spr_u222D__u257F_(com.spire.presentation.packages.sprgnw arg0, com.spire.presentation.packages.sprncu arg1) {
      arg0.spr_u252D__u2556_((com.spire.presentation.packages.sprncu)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprncu spr_u215C__u257E_(com.spire.presentation.packages.sprgnw arg0) {
      com.spire.presentation.packages.sprncu recoveredValue0 = arg0.spr_u2155__u2557_();
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprhmw spr_u251E__u257F_(com.spire.presentation.packages.sprgnw arg0) {
      com.spire.presentation.packages.sprhmw recoveredValue0 = arg0.spr_u2532__u257C_();
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprgvx spr_u06E9__u257F_(com.spire.presentation.packages.sprgnw arg0, java.lang.String arg1) {
      com.spire.presentation.packages.sprgvx recoveredValue0 = arg0.spr_u257C__u254B_((java.lang.String)(arg1));
      return recoveredValue0;
   }

   private void spr_u252D__u2556_(com.spire.presentation.packages.sprncu arg0) {
      com.spire.presentation.packages.sprzzv recoveredValue0 = (com.spire.presentation.packages.sprzzv)(arg0);
      this.spr_u2021_ = recoveredValue0;
      return;
   }

   private com.spire.presentation.packages.sprhmw spr_u2532__u257C_() {
      com.spire.presentation.packages.sprhmw recoveredValue0 = ((com.spire.presentation.packages.sprgnw)(this)).spr_u00A7_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprumn.spr_u2156__u201C_((java.lang.String)(("Hmkz'lif'?\u007feun9#bobnbms#dbi#ef'bcgbg)"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprhmw recoveredValue6 = new com.spire.presentation.packages.sprhmw();
      ((com.spire.presentation.packages.sprgnw)(this)).spr_u00A7_ = recoveredValue6;
      com.spire.presentation.packages.sprhmw recoveredValue7 = ((com.spire.presentation.packages.sprgnw)(this)).spr_u00A7_;
      return (com.spire.presentation.packages.sprhmw)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprncu spr_u2155__u2557_() {
      com.spire.presentation.packages.sprzzv recoveredValue0 = ((com.spire.presentation.packages.sprgnw)(this)).spr_u2021_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.spruab.spr_u2156__u201C_((java.lang.String)(("F\u001de\n)\u001cg\u0016)Ol\u000b}?z\u00077Sl\u001fl\u001el\u001d}Sj\u0012gSk\u0016)\u0012m\u0017l\u0017'"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprzzv recoveredValue6 = new com.spire.presentation.packages.sprzzv();
      ((com.spire.presentation.packages.sprgnw)(this)).spr_u2021_ = recoveredValue6;
      com.spire.presentation.packages.sprzzv recoveredValue7 = ((com.spire.presentation.packages.sprgnw)(this)).spr_u2021_;
      return (com.spire.presentation.packages.sprncu)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprdkv spr_u25A9__u257A_() {
      com.spire.presentation.packages.sprdkv recoveredValue0 = ((com.spire.presentation.packages.sprgnw)(this)).spr_u00AE_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprumn.spr_u2156__u201C_((java.lang.String)(("Lio~#hmb#;pdfif4g9#bobnbms#dbi#ef'bcgbg)"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprdkv recoveredValue6 = new com.spire.presentation.packages.sprdkv();
      ((com.spire.presentation.packages.sprgnw)(this)).spr_u00AE_ = recoveredValue6;
      com.spire.presentation.packages.sprdkv recoveredValue7 = ((com.spire.presentation.packages.sprgnw)(this)).spr_u00AE_;
      return (com.spire.presentation.packages.sprdkv)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprgvx spr_u2546__u254B_(java.lang.String arg0) {
      com.spire.presentation.packages.sprgvx recoveredValue0 = ((com.spire.presentation.packages.sprgnw)(this)).spr_u2046_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprumn.spr_u2156__u201C_((java.lang.String)(("EnokSulwfuwnft#fouffg~#np'jijsjfonybg)"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprusca recoveredValue5 = com.spire.presentation.packages.sprgnw.spr_u201C_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprusca)(recoveredValue5)).spr_u2327__u2157_((java.lang.String)(arg0));
      switch (recoveredValue6) {
         case 1: {
         com.spire.presentation.packages.sprgnw recoveredValue7 = (com.spire.presentation.packages.sprgnw)(this);
         looprecoveredValue8: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprgnw recoveredValue9 = (com.spire.presentation.packages.sprgnw)(recoveredValue7);
               recoveredValue7 = recoveredValue9;
               continue looprecoveredValue8;
            } else {
               java.lang.String recoveredValue10 = "noFill";
               com.spire.presentation.packages.sprguv recoveredValue12 = new com.spire.presentation.packages.sprguv();
               com.spire.presentation.packages.sprgvx recoveredValue13 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue10), (com.spire.presentation.packages.sprvzs)(recoveredValue12));
               ((com.spire.presentation.packages.sprgnw)(recoveredValue7)).spr_u2046_ = recoveredValue13;
               com.spire.presentation.packages.sprgvx recoveredValue14 = ((com.spire.presentation.packages.sprgnw)(recoveredValue7)).spr_u2046_;
               return (com.spire.presentation.packages.sprgvx)(recoveredValue14);
            }
         }
         }
         case 2: {
         java.lang.String recoveredValue15 = "solidFill";
         com.spire.presentation.packages.sprykv recoveredValue17 = new com.spire.presentation.packages.sprykv();
         com.spire.presentation.packages.sprgvx recoveredValue18 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue15), (com.spire.presentation.packages.sprvzs)(recoveredValue17));
         ((com.spire.presentation.packages.sprgnw)(this)).spr_u2046_ = recoveredValue18;
         com.spire.presentation.packages.sprgvx recoveredValue19 = ((com.spire.presentation.packages.sprgnw)(this)).spr_u2046_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue19);
         }
         case 3: {
         java.lang.String recoveredValue20 = "gradFill";
         com.spire.presentation.packages.sprzgw recoveredValue22 = new com.spire.presentation.packages.sprzgw();
         com.spire.presentation.packages.sprgvx recoveredValue23 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue20), (com.spire.presentation.packages.sprvzs)(recoveredValue22));
         ((com.spire.presentation.packages.sprgnw)(this)).spr_u2046_ = recoveredValue23;
         com.spire.presentation.packages.sprgvx recoveredValue24 = ((com.spire.presentation.packages.sprgnw)(this)).spr_u2046_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue24);
         }
         case 4: {
         java.lang.String recoveredValue25 = "blipFill";
         com.spire.presentation.packages.sprmzw recoveredValue27 = new com.spire.presentation.packages.sprmzw();
         com.spire.presentation.packages.sprgvx recoveredValue28 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue25), (com.spire.presentation.packages.sprvzs)(recoveredValue27));
         ((com.spire.presentation.packages.sprgnw)(this)).spr_u2046_ = recoveredValue28;
         com.spire.presentation.packages.sprgvx recoveredValue29 = ((com.spire.presentation.packages.sprgnw)(this)).spr_u2046_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue29);
         }
         case 5: {
         java.lang.String recoveredValue30 = "pattFill";
         com.spire.presentation.packages.sproaw recoveredValue32 = new com.spire.presentation.packages.sproaw();
         com.spire.presentation.packages.sprgvx recoveredValue33 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue30), (com.spire.presentation.packages.sprvzs)(recoveredValue32));
         ((com.spire.presentation.packages.sprgnw)(this)).spr_u2046_ = recoveredValue33;
         com.spire.presentation.packages.sprgvx recoveredValue34 = ((com.spire.presentation.packages.sprgnw)(this)).spr_u2046_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue34);
         }
         case 6: {
         java.lang.String recoveredValue35 = "grpFill";
         com.spire.presentation.packages.sprljw recoveredValue37 = new com.spire.presentation.packages.sprljw();
         com.spire.presentation.packages.sprgvx recoveredValue38 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue35), (com.spire.presentation.packages.sprvzs)(recoveredValue37));
         ((com.spire.presentation.packages.sprgnw)(this)).spr_u2046_ = recoveredValue38;
         com.spire.presentation.packages.sprgvx recoveredValue39 = ((com.spire.presentation.packages.sprgnw)(this)).spr_u2046_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue39);
         }
         default: {
         java.lang.String[] recoveredValue41;
         java.lang.String recoveredValue42;
         java.lang.String recoveredValue43;
         java.lang.String recoveredValue44;
         com.spire.presentation.packages.sprcqq recoveredValue45 = new com.spire.presentation.packages.sprcqq((switch (0) { default -> {
            recoveredValue41 = new java.lang.String[2];
            recoveredValue42 = "^\u0001f\u001dnSl\u001fl\u001el\u001d}I)";
            recoveredValue43 = com.spire.presentation.packages.spruab.spr_u2156__u201C_((java.lang.String)(recoveredValue42));
            ((java.lang.Object[])(recoveredValue41))[0] = recoveredValue43;
            ((java.lang.Object[])(recoveredValue41))[1] = arg0;
            recoveredValue44 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue41));
            yield (java.lang.String)(recoveredValue44);
         } }));
         throw recoveredValue45;
         }
      }
   }

   private com.spire.presentation.packages.sprgvx spr_u257C__u254B_(java.lang.String arg0) {
      com.spire.presentation.packages.sprgvx recoveredValue0 = ((com.spire.presentation.packages.sprgnw)(this)).spr_u2026_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprumn.spr_u2156__u201C_((java.lang.String)(("Faeb`sSulwfuwnft#fouffg~#np'jijsjfonybg)"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprusca recoveredValue5 = com.spire.presentation.packages.sprgnw.spr_u201C_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprusca)(recoveredValue5)).spr_u2327__u2157_((java.lang.String)(arg0));
      switch (recoveredValue6) {
         case 7: {
         com.spire.presentation.packages.sprgnw recoveredValue7 = (com.spire.presentation.packages.sprgnw)(this);
         looprecoveredValue8: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprgnw recoveredValue9 = (com.spire.presentation.packages.sprgnw)(recoveredValue7);
               recoveredValue7 = recoveredValue9;
               continue looprecoveredValue8;
            } else {
               java.lang.String recoveredValue10 = "effectLst";
               com.spire.presentation.packages.sprttw recoveredValue12 = new com.spire.presentation.packages.sprttw();
               com.spire.presentation.packages.sprgvx recoveredValue13 = com.spire.presentation.packages.sprgvx.spr_u2540__u2584_((java.lang.String)(recoveredValue10), (com.spire.presentation.packages.sprttw)(recoveredValue12));
               ((com.spire.presentation.packages.sprgnw)(recoveredValue7)).spr_u2026_ = recoveredValue13;
               com.spire.presentation.packages.sprgvx recoveredValue14 = ((com.spire.presentation.packages.sprgnw)(recoveredValue7)).spr_u2026_;
               return (com.spire.presentation.packages.sprgvx)(recoveredValue14);
            }
         }
         }
         case 8: {
         java.lang.String recoveredValue15 = "effectDag";
         com.spire.presentation.packages.sprhyw recoveredValue17 = new com.spire.presentation.packages.sprhyw();
         com.spire.presentation.packages.sprgvx recoveredValue18 = com.spire.presentation.packages.sprgvx.spr_u00AE__u2585_((java.lang.String)(recoveredValue15), (com.spire.presentation.packages.sprhyw)(recoveredValue17));
         ((com.spire.presentation.packages.sprgnw)(this)).spr_u2026_ = recoveredValue18;
         com.spire.presentation.packages.sprgvx recoveredValue19 = ((com.spire.presentation.packages.sprgnw)(this)).spr_u2026_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue19);
         }
         default: {
         java.lang.String[] recoveredValue21;
         java.lang.String recoveredValue22;
         java.lang.String recoveredValue23;
         java.lang.String recoveredValue24;
         com.spire.presentation.packages.sprcqq recoveredValue25 = new com.spire.presentation.packages.sprcqq((switch (0) { default -> {
            recoveredValue21 = new java.lang.String[2];
            recoveredValue22 = "^\u0001f\u001dnSl\u001fl\u001el\u001d}I)";
            recoveredValue23 = com.spire.presentation.packages.spruab.spr_u2156__u201C_((java.lang.String)(recoveredValue22));
            ((java.lang.Object[])(recoveredValue21))[0] = recoveredValue23;
            ((java.lang.Object[])(recoveredValue21))[1] = arg0;
            recoveredValue24 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue21));
            yield (java.lang.String)(recoveredValue24);
         } }));
         throw recoveredValue25;
         }
      }
   }
}
