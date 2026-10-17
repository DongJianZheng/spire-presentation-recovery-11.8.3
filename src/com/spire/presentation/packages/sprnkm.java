package com.spire.presentation.packages;

public class sprnkm extends sprqqe {
   private sprulm spr_u203C_;
   private sprslm spr_u201D_;
   private sprpqm spr_u2031_;

   

   public static com.spire.presentation.packages.sprnkm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprnkm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprnkm)(null);
         } else {
            com.spire.presentation.packages.sprnkm recoveredValue3 = new com.spire.presentation.packages.sprnkm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprnkm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprnkm recoveredValue4 = (com.spire.presentation.packages.sprnkm)(arg0);
         return (com.spire.presentation.packages.sprnkm)(recoveredValue4);
      }
   }

   public sprulm spr_u257B__u21C7_/* $VF was: spr╻⇇ */() {
      return this.spr_u203C_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(3);
      if (null != this.spr_u201D_) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(true, 0, this.spr_u201D_.spr_u201C_/* $VF was: spr“ */()));
      }

      if (null != this.spr_u2031_) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(true, 1, this.spr_u2031_.spr_u201C_/* $VF was: spr“ */()));
      }

      if (null != this.spr_u203C_) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(true, 2, this.spr_u203C_.spr_u201C_/* $VF was: spr“ */()));
      }

      return new sprcen(sprrvm);
   }

   public sprpqm spr_u250B__u21C6_/* $VF was: spr┋⇆ */() {
      return this.spr_u2031_;
   }

   public sprslm spr_u2501__u21C6_/* $VF was: spr━⇆ */() {
      return this.spr_u201D_;
   }


   public sprnkm(com.spire.presentation.packages.sprslm arg0, com.spire.presentation.packages.sprpqm arg1, com.spire.presentation.packages.sprulm arg2) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      this.spr_u203C_ = arg2;
      return;
   }

   private sprnkm(com.spire.presentation.packages.sprszm arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      looprecoveredValue2: while (true) {
         boolean recoveredValue3 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
         if ((recoveredValue3 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
            com.spire.presentation.packages.sprnvm recoveredValue5 = com.spire.presentation.packages.sprnvm.spr_u233E__u224B_((java.lang.Object)(recoveredValue4), (int)(128));
            com.spire.presentation.packages.sprnvm recoveredValue6 = recoveredValue5;
            int recoveredValue7 = ((com.spire.presentation.packages.sprnvm)(recoveredValue5)).spr_u2502__uFEFF__u2014_();
            switch (recoveredValue7) {
               case 0: {
               com.spire.presentation.packages.sprnkm recoveredValue8 = (com.spire.presentation.packages.sprnkm)(this);
               looprecoveredValue9: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprnkm recoveredValue10 = (com.spire.presentation.packages.sprnkm)(recoveredValue8);
                     recoveredValue8 = recoveredValue10;
                     continue looprecoveredValue9;
                  } else {
                     com.spire.presentation.packages.sprqqe recoveredValue11 = ((com.spire.presentation.packages.sprnvm)(recoveredValue6)).spr_u2525__u2502_();
                     com.spire.presentation.packages.sprslm recoveredValue12 = com.spire.presentation.packages.sprslm.spr_u2531__u201C_((java.lang.Object)(recoveredValue11));
                     ((com.spire.presentation.packages.sprnkm)(recoveredValue8)).spr_u201D_ = recoveredValue12;
                     continue looprecoveredValue2;
                  }
               }
               }
               case 1: {
               com.spire.presentation.packages.sprqqe recoveredValue13 = ((com.spire.presentation.packages.sprnvm)(recoveredValue6)).spr_u2525__u2502_();
               com.spire.presentation.packages.sprpqm recoveredValue14 = com.spire.presentation.packages.sprpqm.spr_u2531__u201C_((java.lang.Object)(recoveredValue13));
               this.spr_u2031_ = recoveredValue14;
               continue looprecoveredValue2;
               }
               case 2: {
               com.spire.presentation.packages.sprqqe recoveredValue15 = ((com.spire.presentation.packages.sprnvm)(recoveredValue6)).spr_u2525__u2502_();
               com.spire.presentation.packages.sprulm recoveredValue16 = com.spire.presentation.packages.sprulm.spr_u2531__u201C_((java.lang.Object)(recoveredValue15));
               this.spr_u203C_ = recoveredValue16;
               continue looprecoveredValue2;
               }
               default: {
               java.lang.IllegalArgumentException recoveredValue20 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprlhz.spr_u2156__u201C_((java.lang.String)(("T7Q>Z:Q{I:Z"))))));
               throw recoveredValue20;
               }
            }
         }
      }
   }
}
