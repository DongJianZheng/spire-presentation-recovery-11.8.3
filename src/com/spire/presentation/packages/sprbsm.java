package com.spire.presentation.packages;

public class sprbsm extends sprqqe {
   private sprhcm spr_u201D_;
   private sprtjm spr_u2031_;

   

   public sprhcm spr_u3027__u21A0_/* $VF was: spr〧↠ */() {
      return this.spr_u201D_;
   }

   public static com.spire.presentation.packages.sprbsm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprbsm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprbsm)(null);
         } else {
            com.spire.presentation.packages.sprbsm recoveredValue3 = new com.spire.presentation.packages.sprbsm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprbsm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprbsm recoveredValue4 = (com.spire.presentation.packages.sprbsm)(arg0);
         return (com.spire.presentation.packages.sprbsm)(recoveredValue4);
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      if (this.spr_u201D_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      }

      if (this.spr_u2031_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      }

      return new sprcen(sprrvm);
   }

   public sprtjm spr_u2159__u21A0_/* $VF was: spr⅙↠ */() {
      return this.spr_u2031_;
   }


   public sprbsm(com.spire.presentation.packages.sprhcm arg0, com.spire.presentation.packages.sprtjm arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }

   private sprbsm(com.spire.presentation.packages.sprszm arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      looprecoveredValue2: while (true) {
         boolean recoveredValue3 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
         if ((recoveredValue3 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
            com.spire.presentation.packages.sprco recoveredValue5 = (com.spire.presentation.packages.sprco)((java.lang.Object)(recoveredValue4));
            com.spire.presentation.packages.sprco recoveredValue6 = recoveredValue5;
            boolean recoveredValue7 = ((java.lang.Object)(recoveredValue5) instanceof com.spire.presentation.packages.sprtjm);
            if ((recoveredValue7 ? 1 : 0) != 0) {
               com.spire.presentation.packages.sprtjm recoveredValue8 = com.spire.presentation.packages.sprtjm.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
               this.spr_u2031_ = recoveredValue8;
               continue looprecoveredValue2;
            } else {
               boolean recoveredValue9 = ((java.lang.Object)(recoveredValue6) instanceof com.spire.presentation.packages.sprml);
               if ((recoveredValue9 ? 1 : 0) == 0) {
                  boolean recoveredValue10 = ((java.lang.Object)(recoveredValue6) instanceof com.spire.presentation.packages.sprhcm);
                  if ((recoveredValue10 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.sprhcm recoveredValue11 = com.spire.presentation.packages.sprhcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
                     this.spr_u201D_ = recoveredValue11;
                     continue looprecoveredValue2;
                  } else {
                     boolean recoveredValue12 = ((java.lang.Object)(recoveredValue6) instanceof com.spire.presentation.packages.sprszm);
                     if ((recoveredValue12 ? 1 : 0) == 0) {
                        java.lang.IllegalArgumentException recoveredValue23 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhry.spr_u2156__u201C_((java.lang.String)(("sCLLVD^\r_A_@_CN\rSC\u001a\ni}o^__tBNDYH\u001d\u0017\u001a"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(recoveredValue6)).getClass()))).getName())))))).toString())));
                        throw recoveredValue23;
                     } else {
                        com.spire.presentation.packages.sprhcm recoveredValue24 = com.spire.presentation.packages.sprhcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
                        this.spr_u201D_ = recoveredValue24;
                        continue looprecoveredValue2;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprtjm recoveredValue25 = com.spire.presentation.packages.sprtjm.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
                  this.spr_u2031_ = recoveredValue25;
                  continue looprecoveredValue2;
               }
            }
         }
      }
   }
}
