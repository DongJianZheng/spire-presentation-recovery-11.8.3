package com.spire.presentation.packages;

public class sprtam extends sprqqe {
   private sproug spr_u203C_;
   private sproug spr_u201D_;
   private spriem spr_u2031_;

   public static com.spire.presentation.packages.sprtam spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprtam);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprtam)(null);
         } else {
            com.spire.presentation.packages.sprtam recoveredValue3 = new com.spire.presentation.packages.sprtam((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprtam)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprtam recoveredValue4 = (com.spire.presentation.packages.sprtam)(arg0);
         return (com.spire.presentation.packages.sprtam)(recoveredValue4);
      }
   }

   public sproug spr_u2501__u21AE_/* $VF was: spr━↮ */() {
      return this.spr_u203C_;
   }

   public sproug spr_u2440__u21AE_/* $VF was: spr⑀↮ */() {
      return this.spr_u201D_;
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm;
      (sprrvm = new sprrvm(3)).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      if (this.spr_u201D_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(0, this.spr_u201D_));
      }

      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(2, this.spr_u203C_));
      return new sprcen(sprrvm);
   }

   public spriem spr_u252C__u21AE_/* $VF was: spr┬↮ */() {
      return this.spr_u2031_;
   }


   public sprtam(com.spire.presentation.packages.spriem arg0, com.spire.presentation.packages.sproug arg1, com.spire.presentation.packages.sproug arg2) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      this.spr_u203C_ = arg2;
      return;
   }

   private sprtam(com.spire.presentation.packages.sprszm arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = ((java.util.Enumeration)(recoveredValue0)).nextElement();
      com.spire.presentation.packages.spriem recoveredValue3 = com.spire.presentation.packages.spriem.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u2031_ = recoveredValue3;
      looprecoveredValue4: while (true) {
         boolean recoveredValue5 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
         if ((recoveredValue5 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue6 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
            com.spire.presentation.packages.sprnvm recoveredValue7 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue6));
            com.spire.presentation.packages.sprnvm recoveredValue8 = recoveredValue7;
            int recoveredValue9 = ((com.spire.presentation.packages.sprnvm)(recoveredValue7)).spr_u2502__uFEFF__u2014_();
            if (recoveredValue9 != 0) {
               int recoveredValue10 = ((com.spire.presentation.packages.sprnvm)(recoveredValue8)).spr_u2502__uFEFF__u2014_();
               if (recoveredValue10 != 2) {
                  continue looprecoveredValue4;
               } else {
                  com.spire.presentation.packages.sprqqe recoveredValue11 = ((com.spire.presentation.packages.sprnvm)(recoveredValue8)).spr_u2525__u2502_();
                  com.spire.presentation.packages.sproug recoveredValue12 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue11));
                  this.spr_u203C_ = recoveredValue12;
                  continue looprecoveredValue4;
               }
            } else {
               com.spire.presentation.packages.sprqqe recoveredValue13 = ((com.spire.presentation.packages.sprnvm)(recoveredValue8)).spr_u2525__u2502_();
               com.spire.presentation.packages.sproug recoveredValue14 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue13));
               this.spr_u201D_ = recoveredValue14;
               continue looprecoveredValue4;
            }
         }
      }
   }
}
