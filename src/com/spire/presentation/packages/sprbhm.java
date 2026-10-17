package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprbhm extends sprqqe {
   private BigInteger spr_u201D_;
   private BigInteger spr_u2031_;

   public static sprbhm spr_u2122__u222C_/* $VF was: spr™∬ */(sprhgm sprhgm) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprhgm.spr_u2440__u2501_/* $VF was: spr⑀━ */(sprhgm, sprrdm.spr_u2042_));
   }

   public static com.spire.presentation.packages.sprbhm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprbhm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprbhm)(null);
         } else {
            com.spire.presentation.packages.sprbhm recoveredValue3 = new com.spire.presentation.packages.sprbhm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprbhm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprbhm recoveredValue4 = (com.spire.presentation.packages.sprbhm)(arg0);
         return (com.spire.presentation.packages.sprbhm)(recoveredValue4);
      }
   }

   public BigInteger spr_u2590__u21AE_/* $VF was: spr▐↮ */() {
      return this.spr_u2031_;
   }

   public BigInteger spr_u2592__u21AE_/* $VF was: spr▒↮ */() {
      return this.spr_u201D_;
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      if (this.spr_u201D_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 0, new sprktm(this.spr_u201D_)));
      }

      if (this.spr_u2031_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 1, new sprktm(this.spr_u2031_)));
      }

      return new sprcen(sprrvm);
   }


   private sprbhm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (recoveredValue2 == recoveredValue4) {
            return;
         } else {
            com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue1));
            com.spire.presentation.packages.sprnvm recoveredValue6 = com.spire.presentation.packages.sprnvm.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
            com.spire.presentation.packages.sprnvm recoveredValue7 = recoveredValue6;
            int recoveredValue8 = ((com.spire.presentation.packages.sprnvm)(recoveredValue6)).spr_u2502__uFEFF__u2014_();
            if (recoveredValue8 != 0) {
               int recoveredValue9 = ((com.spire.presentation.packages.sprnvm)(recoveredValue7)).spr_u2502__uFEFF__u2014_();
               if (recoveredValue9 != 1) {
                  java.lang.IllegalArgumentException recoveredValue13 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprkgka.spr_u2156__u201C_((java.lang.String)(("'\u001b\u0019\u001b\u001d\u0002\u001cU\u0006\u0014\u0015U\u0017\u001b\u0011\u001a\u0007\u001b\u0006\u0010\u0000\u0010\u0016["))))));
                  throw recoveredValue13;
               } else {
                  com.spire.presentation.packages.sprktm recoveredValue14 = com.spire.presentation.packages.sprktm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue7), (boolean)(((0 & 1) != 0)));
                  java.math.BigInteger recoveredValue15 = ((com.spire.presentation.packages.sprktm)(recoveredValue14)).spr_u2540_();
                  this.spr_u2031_ = recoveredValue15;
                  int recoveredValue16 = recoveredValue1 + (1);
                  int recoveredValue17 = (int)(recoveredValue16);
                  int recoveredValue18 = (int)(recoveredValue16);
                  recoveredValue1 = recoveredValue17;
                  recoveredValue2 = recoveredValue18;
                  continue looprecoveredValue3;
               }
            } else {
               com.spire.presentation.packages.sprktm recoveredValue19 = com.spire.presentation.packages.sprktm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue7), (boolean)(((0 & 1) != 0)));
               java.math.BigInteger recoveredValue20 = ((com.spire.presentation.packages.sprktm)(recoveredValue19)).spr_u2540_();
               this.spr_u201D_ = recoveredValue20;
               int recoveredValue21 = recoveredValue1 + (1);
               int recoveredValue22 = (int)(recoveredValue21);
               int recoveredValue23 = (int)(recoveredValue21);
               recoveredValue1 = recoveredValue22;
               recoveredValue2 = recoveredValue23;
               continue looprecoveredValue3;
            }
         }
      }
   }

   public sprbhm(java.math.BigInteger arg0, java.math.BigInteger arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }
}
