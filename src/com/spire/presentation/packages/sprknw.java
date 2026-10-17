package com.spire.presentation.packages;

public class sprknw extends sprvzs {
   private static final sprusca spr_u203C_;
   private sprvrx<sprgvx> spr_u201D_;
   private sprrxs spr_u2031_;

   public sprknw() {
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2031_ = new sprumw(this);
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
      spr_u203C_ = new sprusca(astring);
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u201D_ = new sprvrx<>();
   }

   public sprrxs spr_u2592__u254B_/* $VF was: spr▒╋ */() {
      return this.spr_u2031_;
   }

   public void spr_u257F__u257F_/* $VF was: spr╿╿ */(sprgvx sprgvx) {
      this.spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprgvx);
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) throws Exception {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         while (i != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */()) {
            if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 15 && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s)) {
               break;
            }

            i = 0;
            if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1) {
               switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     sprguv sprguv = new sprguv(sprlnga);
                     this.spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("noFill", sprguv));
                     break;
                  case 1:
                     sprykv sprykv = new sprykv(sprlnga);
                     this.spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("solidFill", sprykv));
                     break;
                  case 2:
                     sprzgw sprzgw = new sprzgw(sprlnga);
                     this.spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("gradFill", sprzgw));
                     break;
                  case 3:
                     sprmzw sprmzw = new sprmzw(sprlnga);
                     this.spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("blipFill", sprmzw));
                     break;
                  case 4:
                     sproaw sproaw = new sproaw(sprlnga);
                     this.spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("pattFill", sproaw));
                     break;
                  case 5:
                     sprljw sprljw = new sprljw(sprlnga);
                     this.spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("grpFill", sprljw));
                     break;
                  default:
                     i = 1;
               }
            }
         }
      }
   }

   public sprknw(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public sprgvx[] spr_u2546__u257F_/* $VF was: spr╆╿ */() {
      sprvrx sprvrx = this.spr_u201D_;
      sprgvx[] asprgvx = new sprgvx[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprgvx[])sprvrx.toArray(asprgvx);
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);

      for (sprgvx sprgvx : this.spr_u201D_) {
         switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
            case 0:

               sprgvx.<sprguv>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
               break;
            case 1:
               sprgvx.<sprykv>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
               break;
            case 2:
               sprgvx.<sprzgw>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
               break;
            case 3:
               sprgvx.<sprmzw>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
               break;
            case 4:
               sprgvx.<sproaw>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
               break;
            case 5:
               sprgvx.<sprljw>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
         }
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static com.spire.presentation.packages.sprgvx spr_u25A0__u257F_(com.spire.presentation.packages.sprknw arg0, java.lang.String arg1) {
      com.spire.presentation.packages.sprgvx recoveredValue0 = arg0.spr_u2546__u254B_((java.lang.String)(arg1));
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprgvx spr_u2546__u254B_(java.lang.String arg0) {
      com.spire.presentation.packages.sprusca recoveredValue0 = com.spire.presentation.packages.sprknw.spr_u203C_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprusca)(recoveredValue0)).spr_u2327__u2157_((java.lang.String)(arg0));
      switch (recoveredValue1) {
         case 0: {
         java.lang.String recoveredValue2 = "noFill";
         java.lang.String recoveredValue3 = (java.lang.String)(recoveredValue2);
         looprecoveredValue4: while (true) {
            if (0 != 0) {
               java.lang.String recoveredValue5 = (java.lang.String)(recoveredValue3);
               recoveredValue3 = recoveredValue5;
               continue looprecoveredValue4;
            } else {
               com.spire.presentation.packages.sprguv recoveredValue7 = new com.spire.presentation.packages.sprguv();
               com.spire.presentation.packages.sprgvx recoveredValue8 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue3), (com.spire.presentation.packages.sprvzs)(recoveredValue7));
               com.spire.presentation.packages.sprgvx recoveredValue9 = recoveredValue8;
               com.spire.presentation.packages.sprvrx recoveredValue10 = ((com.spire.presentation.packages.sprknw)(this)).spr_u201D_;
               ((com.spire.presentation.packages.sprvrx)(recoveredValue10)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue9));
               return (com.spire.presentation.packages.sprgvx)(recoveredValue9);
            }
         }
         }
         case 1: {
         java.lang.String recoveredValue11 = "solidFill";
         com.spire.presentation.packages.sprykv recoveredValue13 = new com.spire.presentation.packages.sprykv();
         com.spire.presentation.packages.sprgvx recoveredValue14 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue11), (com.spire.presentation.packages.sprvzs)(recoveredValue13));
         com.spire.presentation.packages.sprgvx recoveredValue15 = recoveredValue14;
         com.spire.presentation.packages.sprvrx recoveredValue16 = ((com.spire.presentation.packages.sprknw)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprvrx)(recoveredValue16)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue15));
         return (com.spire.presentation.packages.sprgvx)(recoveredValue15);
         }
         case 2: {
         java.lang.String recoveredValue17 = "gradFill";
         com.spire.presentation.packages.sprzgw recoveredValue19 = new com.spire.presentation.packages.sprzgw();
         com.spire.presentation.packages.sprgvx recoveredValue20 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue17), (com.spire.presentation.packages.sprvzs)(recoveredValue19));
         com.spire.presentation.packages.sprgvx recoveredValue21 = recoveredValue20;
         com.spire.presentation.packages.sprvrx recoveredValue22 = ((com.spire.presentation.packages.sprknw)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprvrx)(recoveredValue22)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue21));
         return (com.spire.presentation.packages.sprgvx)(recoveredValue21);
         }
         case 3: {
         java.lang.String recoveredValue23 = "blipFill";
         com.spire.presentation.packages.sprmzw recoveredValue25 = new com.spire.presentation.packages.sprmzw();
         com.spire.presentation.packages.sprgvx recoveredValue26 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue23), (com.spire.presentation.packages.sprvzs)(recoveredValue25));
         com.spire.presentation.packages.sprgvx recoveredValue27 = recoveredValue26;
         com.spire.presentation.packages.sprvrx recoveredValue28 = ((com.spire.presentation.packages.sprknw)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprvrx)(recoveredValue28)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue27));
         return (com.spire.presentation.packages.sprgvx)(recoveredValue27);
         }
         case 4: {
         java.lang.String recoveredValue29 = "pattFill";
         com.spire.presentation.packages.sproaw recoveredValue31 = new com.spire.presentation.packages.sproaw();
         com.spire.presentation.packages.sprgvx recoveredValue32 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue29), (com.spire.presentation.packages.sprvzs)(recoveredValue31));
         com.spire.presentation.packages.sprgvx recoveredValue33 = recoveredValue32;
         com.spire.presentation.packages.sprvrx recoveredValue34 = ((com.spire.presentation.packages.sprknw)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprvrx)(recoveredValue34)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue33));
         return (com.spire.presentation.packages.sprgvx)(recoveredValue33);
         }
         case 5: {
         java.lang.String recoveredValue35 = "grpFill";
         com.spire.presentation.packages.sprljw recoveredValue37 = new com.spire.presentation.packages.sprljw();
         com.spire.presentation.packages.sprgvx recoveredValue38 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue35), (com.spire.presentation.packages.sprvzs)(recoveredValue37));
         com.spire.presentation.packages.sprgvx recoveredValue39 = recoveredValue38;
         com.spire.presentation.packages.sprvrx recoveredValue40 = ((com.spire.presentation.packages.sprknw)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprvrx)(recoveredValue40)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue39));
         return (com.spire.presentation.packages.sprgvx)(recoveredValue39);
         }
         default: {
         java.lang.String[] recoveredValue42;
         java.lang.String recoveredValue43;
         java.lang.String recoveredValue44;
         java.lang.String recoveredValue45;
         com.spire.presentation.packages.sprcqq recoveredValue46 = new com.spire.presentation.packages.sprcqq((switch (0) { default -> {
            recoveredValue42 = new java.lang.String[2];
            recoveredValue43 = "lmTq\\?^s^r^qO%\u001b";
            recoveredValue44 = com.spire.presentation.packages.sprgeh.spr_u2156__u201C_((java.lang.String)(recoveredValue43));
            ((java.lang.Object[])(recoveredValue42))[0] = recoveredValue44;
            ((java.lang.Object[])(recoveredValue42))[1] = arg0;
            recoveredValue45 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue42));
            yield (java.lang.String)(recoveredValue45);
         } }));
         throw recoveredValue46;
         }
      }
   }
}
