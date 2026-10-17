package com.spire.presentation.packages;

public class spreoe extends sprkra {
   private sprije spr_u203C_;
   private sprxue spr_u201D_;
   private sprtzd spr_u2031_;

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlrex;
      sprlre sprlrex__local11_14 = sprlrex = new sprlre();
      sprlrex__local11_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      sprlrex__local11_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      if (this.spr_u201D_ != null) {
         sprlrex__local11_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprdpe(false, 0, this.spr_u201D_));
      }

      return new sprjve(sprlrex__local11_14);
   }

   

   public sprxue spr_u2586__u222B_/* $VF was: spr▆∫ */() {
      return this.spr_u201D_;
   }

   public static com.spire.presentation.packages.spreoe spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.spreoe);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.spreoe)(null);
         } else {
            com.spire.presentation.packages.spreoe recoveredValue3 = new com.spire.presentation.packages.spreoe((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.spreoe)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.spreoe recoveredValue4 = (com.spire.presentation.packages.spreoe)(arg0);
         return (com.spire.presentation.packages.spreoe)(recoveredValue4);
      }
   }

   public sprije spr_u252A__u21A1_/* $VF was: spr┪↡ */() {
      return this.spr_u203C_;
   }

   public sprtzd spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() {
      return this.spr_u2031_;
   }


   public spreoe(com.spire.presentation.packages.sprtzd arg0, com.spire.presentation.packages.sprije arg1, com.spire.presentation.packages.sprxue arg2) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u203C_ = arg1;
      this.spr_u201D_ = arg2;
      return;
   }

   private spreoe(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (!(recoveredValue0 >= 2)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprbva.spr_u2156__u201C_((java.lang.String)(("vaW}ArVvF3qvSfG}Av\u0002UMfLw"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.spra recoveredValue5 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprtzd recoveredValue6 = (com.spire.presentation.packages.sprtzd)((java.lang.Object)(recoveredValue5));
      this.spr_u2031_ = recoveredValue6;
      com.spire.presentation.packages.spra recoveredValue7 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprije recoveredValue8 = com.spire.presentation.packages.sprije.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
      this.spr_u203C_ = recoveredValue8;
      int recoveredValue9 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue9 <= 2) {
         return;
      } else {
         com.spire.presentation.packages.spra recoveredValue10 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(2));
         com.spire.presentation.packages.spryte recoveredValue11 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue10));
         com.spire.presentation.packages.sprxue recoveredValue12 = com.spire.presentation.packages.sprxue.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue11), (boolean)(((0 & 1) != 0)));
         this.spr_u201D_ = recoveredValue12;
         return;
      }
   }
}
