package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprzlm extends sprqqe {
   private final sprddm spr_u201D_;
   private final BigInteger spr_u2031_;

   public static com.spire.presentation.packages.sprzlm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprzlm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprzlm)(null);
         } else {
            com.spire.presentation.packages.sprzlm recoveredValue3 = new com.spire.presentation.packages.sprzlm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprzlm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprzlm recoveredValue4 = (com.spire.presentation.packages.sprzlm)(arg0);
         return (com.spire.presentation.packages.sprzlm)(recoveredValue4);
      }
   }

   public sprddm spr_u250C__u2501_/* $VF was: spr┌━ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm;
      (sprrvm = new sprrvm(2)).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(this.spr_u2031_));
      return new sprcen(sprrvm);
   }

   public BigInteger spr_u2513__u21C7_/* $VF was: spr┓⇇ */() {
      return this.spr_u2031_;
   }

   


   private sprzlm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprqlfa.spr_u2156__u201C_((java.lang.String)(("uLz1\u0005?gZeJqQwZ\u0014l\\pAsP?Vz\u0014pR?XzZx@w\u0014-"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprddm recoveredValue6 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
      this.spr_u201D_ = recoveredValue6;
      com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprktm recoveredValue8 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
      java.math.BigInteger recoveredValue9 = ((com.spire.presentation.packages.sprktm)(recoveredValue8)).spr_u2540_();
      this.spr_u2031_ = recoveredValue9;
      return;
   }

   public sprzlm(com.spire.presentation.packages.sprddm arg0, int arg1) {
      super();
      this.spr_u201D_ = arg0;
      long recoveredValue0 = (long)(arg1);
      java.math.BigInteger recoveredValue1 = java.math.BigInteger.valueOf((long)(recoveredValue0));
      this.spr_u2031_ = recoveredValue1;
      return;
   }
}
