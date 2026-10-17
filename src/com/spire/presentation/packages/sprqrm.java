package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprqrm extends sprqqe {
   public sproug spr_u201D_;
   public sprktm spr_u2031_;

   public static com.spire.presentation.packages.sprqrm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprqrm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprqrm)(null);
         } else {
            com.spire.presentation.packages.sprqrm recoveredValue3 = new com.spire.presentation.packages.sprqrm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprqrm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprqrm recoveredValue4 = (com.spire.presentation.packages.sprqrm)(arg0);
         return (com.spire.presentation.packages.sprqrm)(recoveredValue4);
      }
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      return new sprcen(sprrvm);
   }

   public byte[] spr_u252A_/* $VF was: spr┪ */() {
      return this.spr_u201D_.spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
   }

   public BigInteger spr_u2243__u21C6_/* $VF was: spr≃⇆ */() {
      return this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
   }


   public sprqrm(byte[] arg0, int arg1) {
      super();
      com.spire.presentation.packages.sprfvg recoveredValue1 = new com.spire.presentation.packages.sprfvg((byte[])(arg0));
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.sprktm recoveredValue4 = new com.spire.presentation.packages.sprktm((long)(((long)(arg1))));
      this.spr_u2031_ = recoveredValue4;
      return;
   }

   private sprqrm(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sproug recoveredValue1 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue0));
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.sprco recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprktm recoveredValue3 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u2031_ = recoveredValue3;
      return;
   }
}
