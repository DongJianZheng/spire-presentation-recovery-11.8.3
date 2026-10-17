package com.spire.presentation.packages;

public class sprmqm extends sprqqe {
   private sprkgn spr_u201D_;
   private sprlem spr_u2031_;

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      if (this.spr_u201D_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      }

      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      return new sprcen(sprrvm);
   }

   /** @deprecated */
   public spraen spr_u2514__u21C7_/* $VF was: spr└⇇ */() {
      return null != this.spr_u201D_ && !(this.spr_u201D_ instanceof spraen) ? new spraen(this.spr_u201D_.spr_u2327_/* $VF was: spr⌧ */()) : (spraen)this.spr_u201D_;
   }

   public sprkgn spr_u2523__u2501_/* $VF was: spr┣━ */() {
      return this.spr_u201D_;
   }

   public sprlem spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() {
      return this.spr_u2031_;
   }

   

   public static com.spire.presentation.packages.sprmqm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprmqm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprmqm)(null);
         } else {
            com.spire.presentation.packages.sprmqm recoveredValue3 = new com.spire.presentation.packages.sprmqm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprmqm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprmqm recoveredValue4 = (com.spire.presentation.packages.sprmqm)(arg0);
         return (com.spire.presentation.packages.sprmqm)(recoveredValue4);
      }
   }


   public sprmqm(com.spire.presentation.packages.sprlem arg0, com.spire.presentation.packages.sprkgn arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }

   private sprmqm(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprco recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprxgf recoveredValue2 = ((com.spire.presentation.packages.sprco)(recoveredValue0)).spr_u201C_();
      boolean recoveredValue3 = ((java.lang.Object)(recoveredValue2) instanceof com.spire.presentation.packages.sprkgn);
      if ((recoveredValue3 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprco recoveredValue4 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sprlem recoveredValue5 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
         this.spr_u2031_ = recoveredValue5;
         return;
      } else {
         com.spire.presentation.packages.sprkgn recoveredValue6 = com.spire.presentation.packages.sprkgn.spr_u2531__u201C_((java.lang.Object)(recoveredValue1));
         this.spr_u201D_ = recoveredValue6;
         com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sprlem recoveredValue8 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
         this.spr_u2031_ = recoveredValue8;
         return;
      }
   }

   public sprmqm(com.spire.presentation.packages.sprlem arg0) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = null;
      return;
   }
}
