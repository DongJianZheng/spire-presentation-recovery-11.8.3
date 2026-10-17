package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprqdm extends sprqqe {
   private spredm spr_u203C_;
   private sprktm spr_u201D_;
   private sprktm spr_u2031_;

   public spredm spr_u2550__u21AE_/* $VF was: spr═↮ */() {
      return this.spr_u203C_;
   }

   public static com.spire.presentation.packages.sprqdm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprqdm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprqdm)(null);
         } else {
            com.spire.presentation.packages.sprqdm recoveredValue3 = new com.spire.presentation.packages.sprqdm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprqdm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprqdm recoveredValue4 = (com.spire.presentation.packages.sprqdm)(arg0);
         return (com.spire.presentation.packages.sprqdm)(recoveredValue4);
      }
   }

   public BigInteger spr_u2159__u00B6_/* $VF was: spr⅙¶ */() {
      return this.spr_u201D_.spr_u2540_/* $VF was: spr╀ */();
   }

   

   public BigInteger spr_u2555__uFE3B_/* $VF was: spr╕︻ */() {
      return this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(3);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      return new sprcen(sprrvm);
   }


   private sprqdm(com.spire.presentation.packages.sprszm arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = ((java.util.Enumeration)(recoveredValue0)).nextElement();
      com.spire.presentation.packages.spredm recoveredValue3 = com.spire.presentation.packages.spredm.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u203C_ = recoveredValue3;
      java.lang.Object recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
      com.spire.presentation.packages.sprktm recoveredValue5 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
      this.spr_u201D_ = recoveredValue5;
      java.lang.Object recoveredValue6 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
      com.spire.presentation.packages.sprktm recoveredValue7 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
      this.spr_u2031_ = recoveredValue7;
      return;
   }

   public sprqdm(com.spire.presentation.packages.spredm arg0, int arg1, int arg2) {
      super();
      this.spr_u203C_ = arg0;
      com.spire.presentation.packages.sprktm recoveredValue2 = new com.spire.presentation.packages.sprktm((long)(((long)(arg1))));
      this.spr_u201D_ = recoveredValue2;
      com.spire.presentation.packages.sprktm recoveredValue5 = new com.spire.presentation.packages.sprktm((long)(((long)(arg2))));
      this.spr_u2031_ = recoveredValue5;
      return;
   }
}
