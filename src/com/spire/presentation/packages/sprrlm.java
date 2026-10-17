package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprrlm extends sprqqe {
   private sprnbm spr_u203C_;
   private sprktm spr_u201D_;
   private sprgen spr_u2031_;

   

   

   public BigInteger spr_u232C__u21C6_/* $VF was: spr⌬⇆ */() {
      return null == this.spr_u201D_ ? null : this.spr_u201D_.spr_u2540_/* $VF was: spr╀ */();
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(3);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_.spr_u201C_/* $VF was: spr“ */());
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      if (null != this.spr_u201D_) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      }

      return new sprcen(sprrvm);
   }

   public sprnbm spr_u2515__u21C7_/* $VF was: spr┕⇇ */() {
      return this.spr_u203C_;
   }

   public sprgen spr_u2526__u21C7_/* $VF was: spr┦⇇ */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.sprrlm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprrlm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprrlm)(null);
         } else {
            com.spire.presentation.packages.sprrlm recoveredValue3 = new com.spire.presentation.packages.sprrlm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprrlm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprrlm recoveredValue4 = (com.spire.presentation.packages.sprrlm)(arg0);
         return (com.spire.presentation.packages.sprrlm)(recoveredValue4);
      }
   }


   public sprrlm(com.spire.presentation.packages.sprnbm arg0, com.spire.presentation.packages.sprgen arg1, java.math.BigInteger arg2) {
      super();
      this.spr_u203C_ = arg0;
      this.spr_u2031_ = arg1;
      if (((java.lang.Object)(null)) == ((java.lang.Object)(arg2))) {
         return;
      } else {
         com.spire.presentation.packages.sprktm recoveredValue1 = new com.spire.presentation.packages.sprktm((java.math.BigInteger)(arg2));
         this.spr_u201D_ = recoveredValue1;
         return;
      }
   }

   private sprrlm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue0 < 2) {
         java.lang.IllegalArgumentException recoveredValue2 = new java.lang.IllegalArgumentException();
         throw recoveredValue2;
      } else {
         int recoveredValue3 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (recoveredValue3 <= 3) {
            com.spire.presentation.packages.sprco recoveredValue4 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
            com.spire.presentation.packages.sprnbm recoveredValue5 = com.spire.presentation.packages.sprnbm.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
            this.spr_u203C_ = recoveredValue5;
            com.spire.presentation.packages.sprco recoveredValue6 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
            com.spire.presentation.packages.sprgen recoveredValue7 = com.spire.presentation.packages.sprgen.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
            this.spr_u2031_ = recoveredValue7;
            int recoveredValue8 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
            if (recoveredValue8 <= 2) {
               return;
            } else {
               com.spire.presentation.packages.sprco recoveredValue9 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(2));
               com.spire.presentation.packages.sprktm recoveredValue10 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
               this.spr_u201D_ = recoveredValue10;
               return;
            }
         } else {
            java.lang.IllegalArgumentException recoveredValue12 = new java.lang.IllegalArgumentException();
            throw recoveredValue12;
         }
      }
   }

   public sprrlm(com.spire.presentation.packages.sprnbm arg0, com.spire.presentation.packages.sprgen arg1) {
      this((com.spire.presentation.packages.sprnbm)(arg0), (com.spire.presentation.packages.sprgen)(arg1), (java.math.BigInteger)(null));
      return;
   }
}
