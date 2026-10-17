package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprjsm extends sprqqe {
   private sprktm spr_u201D_;
   private sprigm spr_u2031_;

   

   public sprktm spr_u00AC_/* $VF was: spr¬ */() {
      return this.spr_u201D_;
   }

   public static com.spire.presentation.packages.sprjsm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprjsm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprjsm)(null);
         } else {
            com.spire.presentation.packages.sprjsm recoveredValue3 = new com.spire.presentation.packages.sprjsm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprjsm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprjsm recoveredValue4 = (com.spire.presentation.packages.sprjsm)(arg0);
         return (com.spire.presentation.packages.sprjsm)(recoveredValue4);
      }
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      return new sprcen(sprrvm);
   }

   public sprigm spr_u2022_/* $VF was: spr• */() {
      return this.spr_u2031_;
   }

   public static sprjsm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }


   public sprjsm(com.spire.presentation.packages.sprigm arg0, com.spire.presentation.packages.sprktm arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }

   public sprjsm(com.spire.presentation.packages.sprigm arg0, java.math.BigInteger arg1) {
      com.spire.presentation.packages.sprktm recoveredValue1 = new com.spire.presentation.packages.sprktm((java.math.BigInteger)(arg1));
      this((com.spire.presentation.packages.sprigm)(arg0), (com.spire.presentation.packages.sprktm)(recoveredValue1));
      return;
   }

   private sprjsm(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprigm recoveredValue1 = com.spire.presentation.packages.sprigm.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.sprco recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprktm recoveredValue3 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u201D_ = recoveredValue3;
      return;
   }
}
