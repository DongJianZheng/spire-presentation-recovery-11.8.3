package com.spire.presentation.packages;

public class spryem extends sprqqe {
   private sprjfn spr_u201D_;
   private sprjfn spr_u2031_;

   public sprjfn spr_u00A9_/* $VF was: spr© */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.spryem spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.spryem);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.spryem)(null);
         } else {
            com.spire.presentation.packages.spryem recoveredValue3 = new com.spire.presentation.packages.spryem((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.spryem)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.spryem recoveredValue4 = (com.spire.presentation.packages.spryem)(arg0);
         return (com.spire.presentation.packages.spryem)(recoveredValue4);
      }
   }

   public sprjfn spr_u2020_/* $VF was: spr† */() {
      return this.spr_u201D_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      if (this.spr_u201D_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 0, this.spr_u201D_));
      }

      if (this.spr_u2031_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 1, this.spr_u2031_));
      }

      return new sprcen(sprrvm);
   }


   private spryem(com.spire.presentation.packages.sprszm arg0) {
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
               int recoveredValue8 = ((com.spire.presentation.packages.sprnvm)(recoveredValue6)).spr_u2502__uFEFF__u2014_();
               if (recoveredValue8 != 1) {
                  continue looprecoveredValue2;
               } else {
                  com.spire.presentation.packages.sprjfn recoveredValue9 = com.spire.presentation.packages.sprjfn.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue6), (boolean)(((0 & 1) != 0)));
                  this.spr_u2031_ = recoveredValue9;
                  continue looprecoveredValue2;
               }
            } else {
               com.spire.presentation.packages.sprjfn recoveredValue10 = com.spire.presentation.packages.sprjfn.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue6), (boolean)(((0 & 1) != 0)));
               this.spr_u201D_ = recoveredValue10;
               continue looprecoveredValue2;
            }
         }
      }
   }
}
