package com.spire.presentation.packages;

public class sprutm extends sprqqe {
   private sprrcm spr_u201D_;
   private sprrcm spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      if (this.spr_u2031_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(true, 0, this.spr_u2031_));
      }

      if (this.spr_u201D_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(true, 1, this.spr_u201D_));
      }

      return new sprcen(sprrvm);
   }

   public static com.spire.presentation.packages.sprutm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprutm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprutm)(null);
         } else {
            com.spire.presentation.packages.sprutm recoveredValue3 = new com.spire.presentation.packages.sprutm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprutm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprutm recoveredValue4 = (com.spire.presentation.packages.sprutm)(arg0);
         return (com.spire.presentation.packages.sprutm)(recoveredValue4);
      }
   }

   

   public sprrcm spr_u2020_/* $VF was: spr† */() {
      return this.spr_u2031_;
   }

   public sprrcm spr_u00A9_/* $VF was: spr© */() {
      return this.spr_u201D_;
   }


   public sprutm(com.spire.presentation.packages.sprrcm arg0, com.spire.presentation.packages.sprrcm arg1) {
      super();
      if (arg0 != null) {
         this.spr_u2031_ = arg0;
         this.spr_u201D_ = arg1;
         return;
      } else {
         if (!(arg1 != null)) {
            java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprimz.spr_u2156__u201C_((java.lang.String)(("gn&vc{un&uh\u007f&u`:hurXc|ihc5hur[`nch&wsir:hur:d\u007f&tsvj4"))))));
            throw recoveredValue3;
         }
         this.spr_u2031_ = arg0;
         this.spr_u201D_ = arg1;
         return;
      }
   }

   private sprutm(com.spire.presentation.packages.sprszm arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      looprecoveredValue2: while (true) {
         boolean recoveredValue3 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
         if ((recoveredValue3 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
            com.spire.presentation.packages.sprnvm recoveredValue5 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue4));
            com.spire.presentation.packages.sprnvm recoveredValue6 = recoveredValue5;
            int recoveredValue7 = ((com.spire.presentation.packages.sprnvm)(recoveredValue5)).spr_u2502__uFEFF__u2014_();
            if (recoveredValue7 != 0) {
               com.spire.presentation.packages.sprrcm recoveredValue8 = com.spire.presentation.packages.sprrcm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue6), (boolean)(((1 & 1) != 0)));
               this.spr_u201D_ = recoveredValue8;
               continue looprecoveredValue2;
            } else {
               com.spire.presentation.packages.sprrcm recoveredValue9 = com.spire.presentation.packages.sprrcm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue6), (boolean)(((1 & 1) != 0)));
               this.spr_u2031_ = recoveredValue9;
               continue looprecoveredValue2;
            }
         }
      }
   }
}
