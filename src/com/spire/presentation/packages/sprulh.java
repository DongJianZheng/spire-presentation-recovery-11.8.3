package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprulh extends sprqqe {
   private final int spr_u2031_;

   

   public static com.spire.presentation.packages.sprulh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprulh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprulh)(null);
         } else {
            com.spire.presentation.packages.sprulh recoveredValue3 = new com.spire.presentation.packages.sprulh((com.spire.presentation.packages.sprktm)((com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprulh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprulh recoveredValue4 = (com.spire.presentation.packages.sprulh)(arg0);
         return (com.spire.presentation.packages.sprulh)(recoveredValue4);
      }
   }

   

   public int spr_u2440__u00AC_/* $VF was: spr⑀¬ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprktm(this.spr_u2031_);
   }


   private sprulh(com.spire.presentation.packages.sprktm arg0) {
      java.math.BigInteger recoveredValue0 = ((com.spire.presentation.packages.sprktm)(arg0)).spr_u2540_();
      this((java.math.BigInteger)(recoveredValue0));
      return;
   }

   public sprulh(java.math.BigInteger arg0) {
      super();
      int recoveredValue0 = com.spire.presentation.packages.sprhdf.spr_u253C__u222C_((java.math.BigInteger)(arg0));
      this.spr_u2031_ = recoveredValue0;
      return;
   }

   public sprulh(int arg0) {
      super();
      this.spr_u2031_ = arg0;
      return;
   }
}
