package com.spire.presentation.packages;

public class sproqm extends sprqqe {
   private final sprddm spr_u201D_;
   private final sprddm spr_u2031_;

   public sprddm spr_u2529__u2501_/* $VF was: spr┩━ */() {
      return this.spr_u201D_;
   }

   public sprddm spr_u3027__u2500_/* $VF was: spr〧─ */() {
      return this.spr_u2031_;
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      return new sprcen(sprrvm);
   }

   public static com.spire.presentation.packages.sproqm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sproqm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sproqm)(null);
         } else {
            com.spire.presentation.packages.sproqm recoveredValue3 = new com.spire.presentation.packages.sproqm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sproqm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sproqm recoveredValue4 = (com.spire.presentation.packages.sproqm)(arg0);
         return (com.spire.presentation.packages.sproqm)(recoveredValue4);
      }
   }


   private sproqm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprhtc.spr_u2156__u201C_((java.lang.String)(("\u0001F\u000e;q5\u0013P\u0011@\u0005[\u0003P`f(z5y$5\"p`z&5,p.r4}`'"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprddm recoveredValue6 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
      this.spr_u2031_ = recoveredValue6;
      com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprddm recoveredValue8 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
      this.spr_u201D_ = recoveredValue8;
      return;
   }

   public sproqm(com.spire.presentation.packages.sprddm arg0, com.spire.presentation.packages.sprddm arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }
}
