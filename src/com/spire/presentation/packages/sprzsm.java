package com.spire.presentation.packages;

public class sprzsm extends sprqqe {
   private final sprco spr_u201D_;
   private final sprlem spr_u2031_;

   public static com.spire.presentation.packages.sprzsm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprzsm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprzsm)(null);
         } else {
            com.spire.presentation.packages.sprzsm recoveredValue3 = new com.spire.presentation.packages.sprzsm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprzsm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprzsm recoveredValue4 = (com.spire.presentation.packages.sprzsm)(arg0);
         return (com.spire.presentation.packages.sprzsm)(recoveredValue4);
      }
   }

   public sprlem spr_u2589__u21C6_/* $VF was: spr▉⇆ */() {
      return this.spr_u2031_;
   }

   public sprco spr_u25A1__u222B_/* $VF was: spr□∫ */() {
      return this.spr_u201D_;
   }

   

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm;
      (sprrvm = new sprrvm(2)).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      if (this.spr_u201D_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      }

      return new sprcen(sprrvm);
   }


   private sprzsm(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprlem recoveredValue1 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u2031_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue2 <= 1) {
         this.spr_u201D_ = null;
         return;
      } else {
         com.spire.presentation.packages.sprco recoveredValue3 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
         this.spr_u201D_ = recoveredValue3;
         return;
      }
   }

   public sprzsm(com.spire.presentation.packages.sprlem arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      if (!(arg0 != null)) {
         java.lang.NullPointerException recoveredValue3 = new java.lang.NullPointerException((java.lang.String)((com.spire.presentation.packages.sprrio.spr_u2156__u201C_((java.lang.String)(("f*/%.\u001783$da  -/,5c#&a-4/-"))))));
         throw recoveredValue3;
      }
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }

   public sprzsm(com.spire.presentation.packages.sprlem arg0) {
      this((com.spire.presentation.packages.sprlem)(arg0), (com.spire.presentation.packages.sprco)(null));
      return;
   }
}
