package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprmkh extends sprqqe {
   private final BigInteger spr_u201D_;
   private static final BigInteger spr_u2031_ = BigInteger.valueOf(255L);

   public BigInteger spr_u244A__u232D_/* $VF was: spr⑊⌭ */() {
      return this.spr_u201D_;
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprktm(this.spr_u201D_);
   }

   

   public static com.spire.presentation.packages.sprmkh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprmkh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprmkh)(null);
         } else {
            com.spire.presentation.packages.sprmkh recoveredValue3 = new com.spire.presentation.packages.sprmkh((com.spire.presentation.packages.sprktm)((com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprmkh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprmkh recoveredValue4 = (com.spire.presentation.packages.sprmkh)(arg0);
         return (com.spire.presentation.packages.sprmkh)(recoveredValue4);
      }
   }


   private sprmkh(com.spire.presentation.packages.sprktm arg0) {
      java.math.BigInteger recoveredValue0 = ((com.spire.presentation.packages.sprktm)(arg0)).spr_u2540_();
      this((java.math.BigInteger)(recoveredValue0));
      return;
   }

   public sprmkh(java.math.BigInteger arg0) {
      super();
      int recoveredValue0 = ((java.math.BigInteger)(arg0)).signum();
      if (recoveredValue0 >= 0) {
         this.spr_u201D_ = arg0;
         return;
      } else {
         java.math.BigInteger recoveredValue1 = com.spire.presentation.packages.sprmkh.spr_u2031_;
         int recoveredValue2 = ((java.math.BigInteger)(arg0)).compareTo((java.math.BigInteger)(recoveredValue1));
         if (!(recoveredValue2 <= 0)) {
            java.lang.IllegalArgumentException recoveredValue14 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprquq.spr_u2156__u201C_((java.lang.String)(("xsuhiuyiosi<rx;"))))))))).append((java.lang.Object)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.sprboy.spr_u2156__u201C_((java.lang.String)(("n8=q!$:q!7n#/?)4na`\u007f|d{"))))))))).toString())));
            throw recoveredValue14;
         }
         this.spr_u201D_ = arg0;
         return;
      }
   }

   public sprmkh(long arg0) {
      java.math.BigInteger recoveredValue0 = java.math.BigInteger.valueOf((long)(arg0));
      this((java.math.BigInteger)(recoveredValue0));
      return;
   }
}
