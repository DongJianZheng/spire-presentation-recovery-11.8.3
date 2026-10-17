package com.spire.presentation.packages;

public class sprihw extends sprvzs {
   private sprrxs spr_u203C_;
   private static final sprusca spr_u201D_;
   private sprgvx spr_u2031_;

   public void spr_u2157__u254B_/* $VF was: spr⅗╋ */(sprgvx sprgvx) {
      this.spr_u2031_ = sprgvx;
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

               switch (spr_u201D_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     this.spr_u2031_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("noFill", new sprguv(sprlnga));
                     j = i;
                     break;
                  case 1:
                     this.spr_u2031_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("solidFill", new sprykv(sprlnga));
                     j = i;
                     break;
                  case 2:
                     this.spr_u2031_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("gradFill", new sprzgw(sprlnga));
                     j = i;
                     break;
                  case 3:
                     this.spr_u2031_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("blipFill", new sprmzw(sprlnga));
                     j = i;
                     break;
                  case 4:
                     this.spr_u2031_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("pattFill", new sproaw(sprlnga));
                     j = i;
                     break;
                  case 5:
                     this.spr_u2031_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("grpFill", new sprljw(sprlnga));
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

   static {
      String[] astring = new String[6];
      boolean flag = true;
      astring[0] = "noFill";
      astring[1] = "solidFill";
      astring[2] = "gradFill";
      astring[3] = "blipFill";
      astring[4] = "pattFill";
      astring[5] = "grpFill";
      spr_u201D_ = new sprusca(astring);
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprrxs spr_u2592__u254B_/* $VF was: spr▒╋ */() {
      return this.spr_u203C_;
   }

   public sprgvx spr_u2556__u254B_/* $VF was: spr╖╋ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   public sprihw(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga sprnmgax;
      label28: {
         sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
         if (this.spr_u2031_ != null) {
            switch (spr_u201D_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(this.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
               case 0:

                  this.spr_u2031_.<sprguv>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, this.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprnmgax = sprnmga;
                  break label28;
               case 1:
                  this.spr_u2031_.<sprykv>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, this.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprnmgax = sprnmga;
                  break label28;
               case 2:
                  this.spr_u2031_.<sprzgw>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, this.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprnmgax = sprnmga;
                  break label28;
               case 3:
                  this.spr_u2031_.<sprmzw>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, this.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprnmgax = sprnmga;
                  break label28;
               case 4:
                  this.spr_u2031_.<sproaw>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, this.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprnmgax = sprnmga;
                  break label28;
               case 5:
                  this.spr_u2031_.<sprljw>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, this.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprnmgax = sprnmga;
                  break label28;
            }
         }

         sprnmgax = sprnmga;
      }

      sprnmgax.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u203C_ = new sprklw(this);
   }

   public sprihw() {
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static com.spire.presentation.packages.sprgvx spr_u2557__u257E_(com.spire.presentation.packages.sprihw arg0, java.lang.String arg1) {
      com.spire.presentation.packages.sprgvx recoveredValue0 = arg0.spr_u2546__u254B_((java.lang.String)(arg1));
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprgvx spr_u2546__u254B_(java.lang.String arg0) {
      com.spire.presentation.packages.sprgvx recoveredValue0 = ((com.spire.presentation.packages.sprihw)(this)).spr_u2031_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprjaaa.spr_u2156__u201C_((java.lang.String)(("\t\b#\r\u001f\u0013 \u0011*\u0013;\b*\u0012o\u0000#\u0013*\u0000+\u0018o\b<A&\u000f&\u0015&\u0000#\b5\u0004+O"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprusca recoveredValue5 = com.spire.presentation.packages.sprihw.spr_u201D_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprusca)(recoveredValue5)).spr_u2327__u2157_((java.lang.String)(arg0));
      switch (recoveredValue6) {
         case 0: {
         com.spire.presentation.packages.sprihw recoveredValue7 = (com.spire.presentation.packages.sprihw)(this);
         looprecoveredValue8: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprihw recoveredValue9 = (com.spire.presentation.packages.sprihw)(recoveredValue7);
               recoveredValue7 = recoveredValue9;
               continue looprecoveredValue8;
            } else {
               java.lang.String recoveredValue10 = "noFill";
               com.spire.presentation.packages.sprguv recoveredValue12 = new com.spire.presentation.packages.sprguv();
               com.spire.presentation.packages.sprgvx recoveredValue13 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue10), (com.spire.presentation.packages.sprvzs)(recoveredValue12));
               ((com.spire.presentation.packages.sprihw)(recoveredValue7)).spr_u2031_ = recoveredValue13;
               com.spire.presentation.packages.sprgvx recoveredValue14 = ((com.spire.presentation.packages.sprihw)(recoveredValue7)).spr_u2031_;
               return (com.spire.presentation.packages.sprgvx)(recoveredValue14);
            }
         }
         }
         case 1: {
         java.lang.String recoveredValue15 = "solidFill";
         com.spire.presentation.packages.sprykv recoveredValue17 = new com.spire.presentation.packages.sprykv();
         com.spire.presentation.packages.sprgvx recoveredValue18 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue15), (com.spire.presentation.packages.sprvzs)(recoveredValue17));
         ((com.spire.presentation.packages.sprihw)(this)).spr_u2031_ = recoveredValue18;
         com.spire.presentation.packages.sprgvx recoveredValue19 = ((com.spire.presentation.packages.sprihw)(this)).spr_u2031_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue19);
         }
         case 2: {
         java.lang.String recoveredValue20 = "gradFill";
         com.spire.presentation.packages.sprzgw recoveredValue22 = new com.spire.presentation.packages.sprzgw();
         com.spire.presentation.packages.sprgvx recoveredValue23 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue20), (com.spire.presentation.packages.sprvzs)(recoveredValue22));
         ((com.spire.presentation.packages.sprihw)(this)).spr_u2031_ = recoveredValue23;
         com.spire.presentation.packages.sprgvx recoveredValue24 = ((com.spire.presentation.packages.sprihw)(this)).spr_u2031_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue24);
         }
         case 3: {
         java.lang.String recoveredValue25 = "blipFill";
         com.spire.presentation.packages.sprmzw recoveredValue27 = new com.spire.presentation.packages.sprmzw();
         com.spire.presentation.packages.sprgvx recoveredValue28 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue25), (com.spire.presentation.packages.sprvzs)(recoveredValue27));
         ((com.spire.presentation.packages.sprihw)(this)).spr_u2031_ = recoveredValue28;
         com.spire.presentation.packages.sprgvx recoveredValue29 = ((com.spire.presentation.packages.sprihw)(this)).spr_u2031_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue29);
         }
         case 4: {
         java.lang.String recoveredValue30 = "pattFill";
         com.spire.presentation.packages.sproaw recoveredValue32 = new com.spire.presentation.packages.sproaw();
         com.spire.presentation.packages.sprgvx recoveredValue33 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue30), (com.spire.presentation.packages.sprvzs)(recoveredValue32));
         ((com.spire.presentation.packages.sprihw)(this)).spr_u2031_ = recoveredValue33;
         com.spire.presentation.packages.sprgvx recoveredValue34 = ((com.spire.presentation.packages.sprihw)(this)).spr_u2031_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue34);
         }
         case 5: {
         java.lang.String recoveredValue35 = "grpFill";
         com.spire.presentation.packages.sprljw recoveredValue37 = new com.spire.presentation.packages.sprljw();
         com.spire.presentation.packages.sprgvx recoveredValue38 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue35), (com.spire.presentation.packages.sprvzs)(recoveredValue37));
         ((com.spire.presentation.packages.sprihw)(this)).spr_u2031_ = recoveredValue38;
         com.spire.presentation.packages.sprgvx recoveredValue39 = ((com.spire.presentation.packages.sprihw)(this)).spr_u2031_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue39);
         }
         default: {
         java.lang.String[] recoveredValue41;
         java.lang.String recoveredValue42;
         java.lang.String recoveredValue43;
         java.lang.String recoveredValue44;
         com.spire.presentation.packages.sprcqq recoveredValue45 = new com.spire.presentation.packages.sprcqq((switch (0) { default -> {
            recoveredValue41 = new java.lang.String[2];
            recoveredValue42 = "?\t\u0007\u0015\u000f[\r\u0017\r\u0016\r\u0015\u001cAH";
            recoveredValue43 = com.spire.presentation.packages.sprhbga.spr_u2156__u201C_((java.lang.String)(recoveredValue42));
            ((java.lang.Object[])(recoveredValue41))[0] = recoveredValue43;
            ((java.lang.Object[])(recoveredValue41))[1] = arg0;
            recoveredValue44 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue41));
            yield (java.lang.String)(recoveredValue44);
         } }));
         throw recoveredValue45;
         }
      }
   }
}
