package com.spire.presentation.packages;

public class sprdrm extends sprqqe {
   private final sprvrm spr_u201D_;
   private final sprymm spr_u2031_;

   public sprvrm spr_u257D__u2500_/* $VF was: spr╽─ */() {
      return this.spr_u201D_;
   }

   public sprymm spr_u2511__u2500_/* $VF was: spr┑─ */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.sprdrm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprdrm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprdrm)(null);
         } else {
            com.spire.presentation.packages.sprdrm recoveredValue3 = new com.spire.presentation.packages.sprdrm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprdrm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprdrm recoveredValue4 = (com.spire.presentation.packages.sprdrm)(arg0);
         return (com.spire.presentation.packages.sprdrm)(recoveredValue4);
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm;
      (sprrvm = new sprrvm(2)).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      if (this.spr_u201D_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 0, this.spr_u201D_));
      }

      return new sprcen(sprrvm);
   }

   


   private sprdrm(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprymm recoveredValue1 = com.spire.presentation.packages.sprymm.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.sprco recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprnvm recoveredValue3 = com.spire.presentation.packages.sprnvm.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      com.spire.presentation.packages.sprvrm recoveredValue4 = com.spire.presentation.packages.sprvrm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue3), (boolean)(((0 & 1) != 0)));
      this.spr_u201D_ = recoveredValue4;
      return;
   }

   public sprdrm(com.spire.presentation.packages.sprymm arg0, com.spire.presentation.packages.sprvrm arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }
}
