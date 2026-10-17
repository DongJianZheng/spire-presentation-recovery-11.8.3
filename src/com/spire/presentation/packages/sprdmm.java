package com.spire.presentation.packages;

public class sprdmm extends sprqqe {
   private sprlem spr_u201D_;
   private sprco spr_u2031_;

   public sprco spr_u2021__u21C6_/* $VF was: spr‡⇆ */() {
      return this.spr_u2031_;
   }

   public sprlem spr_u2509__u21C7_/* $VF was: spr┉⇇ */() {
      return new sprlem(this.spr_u201D_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      return new sprcen(sprrvm);
   }

   

   public static com.spire.presentation.packages.sprdmm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprdmm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprdmm)(null);
         } else {
            com.spire.presentation.packages.sprdmm recoveredValue3 = new com.spire.presentation.packages.sprdmm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprdmm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprdmm recoveredValue4 = (com.spire.presentation.packages.sprdmm)(arg0);
         return (com.spire.presentation.packages.sprdmm)(recoveredValue4);
      }
   }


   private sprdmm(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprlem recoveredValue1 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.sprco recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      this.spr_u2031_ = recoveredValue2;
      return;
   }

   public sprdmm(com.spire.presentation.packages.sprlem arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }
}
