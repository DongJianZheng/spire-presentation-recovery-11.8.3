package com.spire.presentation.packages;

public class sprfmm extends sprqqe {
   private sprlem spr_u201D_;
   private sprco spr_u2031_;

   public sprlem spr_u251E__u21C7_/* $VF was: spr┞⇇ */() {
      return this.spr_u201D_;
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm;
      (sprrvm = new sprrvm(2)).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      if (this.spr_u2031_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      }

      return new sprcen(sprrvm);
   }

   public static com.spire.presentation.packages.sprfmm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprfmm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprfmm)(null);
         } else {
            com.spire.presentation.packages.sprfmm recoveredValue3 = new com.spire.presentation.packages.sprfmm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprfmm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprfmm recoveredValue4 = (com.spire.presentation.packages.sprfmm)(arg0);
         return (com.spire.presentation.packages.sprfmm)(recoveredValue4);
      }
   }

   public sprco spr_u21C7__u21AE_/* $VF was: spr⇇↮ */() {
      return this.spr_u2031_;
   }

   


   public sprfmm(com.spire.presentation.packages.sprlem arg0) {
      this((com.spire.presentation.packages.sprlem)(arg0), (com.spire.presentation.packages.sprco)(null));
      return;
   }

   private sprfmm(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprlem recoveredValue1 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue0));
      this.spr_u201D_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue2 <= 1) {
         return;
      } else {
         com.spire.presentation.packages.sprco recoveredValue3 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
         this.spr_u2031_ = recoveredValue3;
         return;
      }
   }

   public sprfmm(com.spire.presentation.packages.sprlem arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }
}
