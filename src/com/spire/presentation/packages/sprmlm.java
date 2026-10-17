package com.spire.presentation.packages;

public class sprmlm extends sprqqe {
   private sprigm spr_u2018_;
   private sprktm spr_u2020_;
   public static final sprktm spr_u2026_ = new sprktm(2L);
   public static final sprktm spr_u203C_ = new sprktm(1L);
   public static final sprktm spr_u201D_ = new sprktm(0L);
   public static final sprktm spr_u2031_ = new sprktm(3L);

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm;
      (sprrvm = new sprrvm(2)).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2020_);
      if (this.spr_u2018_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2018_);
      }

      return new sprcen(sprrvm);
   }

   public sprigm spr_u254B__u21C6_/* $VF was: spr╋⇆ */() {
      return this.spr_u2018_;
   }

   public static com.spire.presentation.packages.sprmlm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprmlm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprmlm)(null);
         } else {
            com.spire.presentation.packages.sprmlm recoveredValue3 = new com.spire.presentation.packages.sprmlm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprmlm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprmlm recoveredValue4 = (com.spire.presentation.packages.sprmlm)(arg0);
         return (com.spire.presentation.packages.sprmlm)(recoveredValue4);
      }
   }

   public sprktm spr_u2020__u2501_/* $VF was: spr†━ */() {
      return this.spr_u2020_;
   }

   


   private sprmlm(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprktm recoveredValue1 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u2020_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue2 != 2) {
         return;
      } else {
         com.spire.presentation.packages.sprco recoveredValue3 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sprigm recoveredValue4 = com.spire.presentation.packages.sprigm.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
         this.spr_u2018_ = recoveredValue4;
         return;
      }
   }

   public sprmlm(com.spire.presentation.packages.sprktm arg0, com.spire.presentation.packages.sprigm arg1) {
      super();
      this.spr_u2020_ = arg0;
      this.spr_u2018_ = arg1;
      return;
   }
}
