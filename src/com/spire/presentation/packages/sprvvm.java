package com.spire.presentation.packages;

public class sprvvm extends sprqqe {
   private final sprsvm spr_u203C_;
   private final sprlem spr_u201D_;
   private final sprco spr_u2031_;

   public sprsvm spr_u2516__u2502_/* $VF was: spr┖│ */() {
      return this.spr_u203C_;
   }

   public sprco spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.sprvvm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprvvm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprvvm)(null);
         } else {
            com.spire.presentation.packages.sprvvm recoveredValue3 = new com.spire.presentation.packages.sprvvm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprvvm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprvvm recoveredValue4 = (com.spire.presentation.packages.sprvvm)(arg0);
         return (com.spire.presentation.packages.sprvvm)(recoveredValue4);
      }
   }

   

   public sprlem spr_u2503__u21AE_/* $VF was: spr┃↮ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(3);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      return new sprcen(sprrvm);
   }


   private sprvvm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 3)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprevc.spr_u2156__u201C_((java.lang.String)(("\u0003f\tg\u0018z\u000fk\u001e(\u0019m\u001b}\u000ff\tmJ{\u0003r\u000f"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprsvm recoveredValue6 = com.spire.presentation.packages.sprsvm.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
      this.spr_u203C_ = recoveredValue6;
      com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprlem recoveredValue8 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
      this.spr_u201D_ = recoveredValue8;
      com.spire.presentation.packages.sprco recoveredValue9 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(2));
      this.spr_u2031_ = recoveredValue9;
      return;
   }

   public sprvvm(com.spire.presentation.packages.sprsvm arg0, com.spire.presentation.packages.sprlem arg1, com.spire.presentation.packages.sprco arg2) {
      super();
      this.spr_u203C_ = arg0;
      this.spr_u201D_ = arg1;
      this.spr_u2031_ = arg2;
      return;
   }
}
