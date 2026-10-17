package com.spire.presentation.packages;

public class sprsnm extends sprqqe {
   private final sprszm spr_u201D_;
   private final sprikm spr_u2031_;

   public static com.spire.presentation.packages.sprsnm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprsnm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprsnm)(null);
         } else {
            com.spire.presentation.packages.sprsnm recoveredValue3 = new com.spire.presentation.packages.sprsnm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprsnm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprsnm recoveredValue4 = (com.spire.presentation.packages.sprsnm)(arg0);
         return (com.spire.presentation.packages.sprsnm)(recoveredValue4);
      }
   }

   public sprikm spr_u203C__u21AE_/* $VF was: spr‼↮ */() {
      return this.spr_u2031_;
   }

   

   public sprszm spr_u215E__u2030_/* $VF was: spr⅞‰ */() {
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


   public sprsnm(com.spire.presentation.packages.sprikm arg0, com.spire.presentation.packages.sprszm arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }

   private sprsnm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue0 == 1) {
         com.spire.presentation.packages.sprco recoveredValue1 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sprikm recoveredValue2 = com.spire.presentation.packages.sprikm.spr_u2531__u201C_((java.lang.Object)(recoveredValue1));
         this.spr_u2031_ = recoveredValue2;
         int recoveredValue3 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (!(recoveredValue3 <= 1)) {
            com.spire.presentation.packages.sprco recoveredValue4 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
            com.spire.presentation.packages.sprszm recoveredValue5 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
            this.spr_u201D_ = recoveredValue5;
            return;
         }
         this.spr_u201D_ = null;
         return;
      } else {
         int recoveredValue6 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (!(recoveredValue6 == 2)) {
            java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprrbia.spr_u2156__u201C_((java.lang.String)(("\u0001\u0014\u0014\t\u0007\u0018\u0001\bD\u001f\u0001\u001d\u0011\t\n\u000f\u0001L\u0017\u0005\u001e\tD\u0003\u0002LUL\u000b\u001eD^"))))));
            throw recoveredValue10;
         }
         com.spire.presentation.packages.sprco recoveredValue11 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sprikm recoveredValue12 = com.spire.presentation.packages.sprikm.spr_u2531__u201C_((java.lang.Object)(recoveredValue11));
         this.spr_u2031_ = recoveredValue12;
         int recoveredValue13 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (!(recoveredValue13 <= 1)) {
            com.spire.presentation.packages.sprco recoveredValue14 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
            com.spire.presentation.packages.sprszm recoveredValue15 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue14));
            this.spr_u201D_ = recoveredValue15;
            return;
         }
         this.spr_u201D_ = null;
         return;
      }
   }
}
