package com.spire.presentation.packages;

public class sprnum extends sprqqe {
   private sprddm spr_u203C_;
   private sprlem spr_u201D_;
   private sproug spr_u2031_;

   

   public sprddm spr_u252A__u21A1_/* $VF was: spr┪↡ */() {
      return this.spr_u203C_;
   }

   public static com.spire.presentation.packages.sprnum spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprnum);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprnum)(null);
         } else {
            com.spire.presentation.packages.sprnum recoveredValue3 = new com.spire.presentation.packages.sprnum((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprnum)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprnum recoveredValue4 = (com.spire.presentation.packages.sprnum)(arg0);
         return (com.spire.presentation.packages.sprnum)(recoveredValue4);
      }
   }

   public sproug spr_u2586__u222B_/* $VF was: spr▆∫ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvmx;
      sprrvm sprrvmx__local33_14 = sprrvmx = new sprrvm(3);
      sprrvmx__local33_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvmx__local33_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      if (this.spr_u2031_ != null) {
         sprrvmx__local33_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprkdn(false, 0, this.spr_u2031_));
      }

      return new sprqcn(sprrvmx__local33_14);
   }

   public sprlem spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() {
      return this.spr_u201D_;
   }


   public sprnum(com.spire.presentation.packages.sprlem arg0, com.spire.presentation.packages.sprddm arg1, com.spire.presentation.packages.sproug arg2) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u203C_ = arg1;
      this.spr_u2031_ = arg2;
      return;
   }

   private sprnum(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 >= 2)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprxno.spr_u2156__u201C_((java.lang.String)(("z\u0013[\u000fM\u0000Z\u0004JA}\u0004_\u0014K\u000fM\u0004\u000e'A\u0014@\u0005"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprlem recoveredValue6 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue5));
      this.spr_u201D_ = recoveredValue6;
      com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprddm recoveredValue8 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
      this.spr_u203C_ = recoveredValue8;
      int recoveredValue9 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue9 <= 2) {
         return;
      } else {
         com.spire.presentation.packages.sprco recoveredValue10 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(2));
         com.spire.presentation.packages.sprnvm recoveredValue11 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue10));
         com.spire.presentation.packages.sproug recoveredValue12 = com.spire.presentation.packages.sproug.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue11), (boolean)(((0 & 1) != 0)));
         this.spr_u2031_ = recoveredValue12;
         return;
      }
   }
}
