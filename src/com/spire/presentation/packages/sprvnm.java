package com.spire.presentation.packages;

public class sprvnm extends sprqqe {
   private final sprxpm spr_u203C_;
   private final sprxpm spr_u201D_;
   private final sprxpm spr_u2031_;

   

   public sprxpm spr_u257F__u222B_/* $VF was: spr╿∫ */() {
      return this.spr_u203C_;
   }

   public sprxpm spr_u21AE__u222B_/* $VF was: spr↮∫ */() {
      return this.spr_u201D_;
   }

   public sprxpm spr_u2556__u21C6_/* $VF was: spr╖⇆ */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.sprvnm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprvnm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprvnm)(null);
         } else {
            com.spire.presentation.packages.sprvnm recoveredValue3 = new com.spire.presentation.packages.sprvnm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprvnm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprvnm recoveredValue4 = (com.spire.presentation.packages.sprvnm)(arg0);
         return (com.spire.presentation.packages.sprvnm)(recoveredValue4);
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(3);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      return new sprcen(sprrvm);
   }


   public sprvnm(com.spire.presentation.packages.sprxpm arg0, com.spire.presentation.packages.sprxpm arg1, com.spire.presentation.packages.sprxpm arg2) {
      super();
      this.spr_u203C_ = arg0;
      this.spr_u201D_ = arg1;
      this.spr_u2031_ = arg2;
      return;
   }

   private sprvnm(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprxpm recoveredValue1 = com.spire.presentation.packages.sprxpm.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u203C_ = recoveredValue1;
      com.spire.presentation.packages.sprco recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprxpm recoveredValue3 = com.spire.presentation.packages.sprxpm.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u201D_ = recoveredValue3;
      com.spire.presentation.packages.sprco recoveredValue4 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(2));
      com.spire.presentation.packages.sprxpm recoveredValue5 = com.spire.presentation.packages.sprxpm.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
      this.spr_u2031_ = recoveredValue5;
      return;
   }
}
