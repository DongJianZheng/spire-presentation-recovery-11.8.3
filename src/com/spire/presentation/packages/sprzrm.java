package com.spire.presentation.packages;

public class sprzrm extends sprqqe {
   private final sprnbm spr_u201D_;
   private final spream spr_u2031_;

   public static com.spire.presentation.packages.sprzrm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprzrm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprzrm)(null);
         } else {
            com.spire.presentation.packages.sprzrm recoveredValue3 = new com.spire.presentation.packages.sprzrm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprzrm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprzrm recoveredValue4 = (com.spire.presentation.packages.sprzrm)(arg0);
         return (com.spire.presentation.packages.sprzrm)(recoveredValue4);
      }
   }

   public spream spr_u2545__u2500_/* $VF was: spr╅─ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm;
      (sprrvm = new sprrvm(2)).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      if (this.spr_u2031_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      }

      return new sprcen(sprrvm);
   }

   public sprnbm spr_u2022_/* $VF was: spr• */() {
      return this.spr_u201D_;
   }


   private sprzrm(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprnbm recoveredValue1 = com.spire.presentation.packages.sprnbm.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u201D_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue2 != 2) {
         this.spr_u2031_ = null;
         return;
      } else {
         com.spire.presentation.packages.sprco recoveredValue3 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.spream recoveredValue4 = com.spire.presentation.packages.spream.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
         this.spr_u2031_ = recoveredValue4;
         return;
      }
   }
}
