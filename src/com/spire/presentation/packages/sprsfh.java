package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprsfh extends sprqqe {
   private final BigInteger spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprktm(this.spr_u2031_);
   }

   public BigInteger spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.sprsfh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprsfh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprsfh)(null);
         } else {
            com.spire.presentation.packages.sprsfh recoveredValue3 = new com.spire.presentation.packages.sprsfh((com.spire.presentation.packages.sprktm)((com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprsfh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprsfh recoveredValue4 = (com.spire.presentation.packages.sprsfh)(arg0);
         return (com.spire.presentation.packages.sprsfh)(recoveredValue4);
      }
   }


   private sprsfh(com.spire.presentation.packages.sprktm arg0) {
      super();
      java.math.BigInteger recoveredValue0 = ((com.spire.presentation.packages.sprktm)(arg0)).spr_u2540_();
      int recoveredValue1 = com.spire.presentation.packages.sprhdf.spr_u253C__u222C_((java.math.BigInteger)(recoveredValue0));
      int recoveredValue2 = recoveredValue1;
      if (recoveredValue1 < 0) {
         java.lang.IllegalArgumentException recoveredValue6 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprfym.spr_u2156__u201C_((java.lang.String)(("\r[\u0017O\u001e\u001a\u0014O\u000f\u001a\u0014\\[H\u001aT\u001c_"))))));
         throw recoveredValue6;
      } else {
         if (!(recoveredValue2 <= 65535)) {
            java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprfym.spr_u2156__u201C_((java.lang.String)(("\r[\u0017O\u001e\u001a\u0014O\u000f\u001a\u0014\\[H\u001aT\u001c_"))))));
            throw recoveredValue10;
         }
         java.math.BigInteger recoveredValue11 = ((com.spire.presentation.packages.sprktm)(arg0)).spr_u2540_();
         this.spr_u2031_ = recoveredValue11;
         return;
      }
   }
}
