package com.spire.presentation.packages;

public class sprgnm extends sprqqe {
   private sproug spr_u201D_;
   private sprddm spr_u2031_;

   public static com.spire.presentation.packages.sprgnm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprgnm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprgnm)(null);
         } else {
            com.spire.presentation.packages.sprgnm recoveredValue3 = new com.spire.presentation.packages.sprgnm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprgnm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprgnm recoveredValue4 = (com.spire.presentation.packages.sprgnm)(arg0);
         return (com.spire.presentation.packages.sprgnm)(recoveredValue4);
      }
   }

   public sproug spr_u222C__u21C6_/* $VF was: spr∬⇆ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      return new sprcen(sprrvm);
   }

   public sprddm spr_u2541__u2013_/* $VF was: spr╁– */() {
      return this.spr_u2031_;
   }

   


   private sprgnm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spruoo.spr_u2156__u201C_((java.lang.String)(("DGb\u0006uCwScHeC&Uo\\c\u001c&"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      }
      com.spire.presentation.packages.sprco recoveredValue11 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprddm recoveredValue12 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue11));
      this.spr_u2031_ = recoveredValue12;
      com.spire.presentation.packages.sprco recoveredValue13 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sproug recoveredValue14 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue13));
      this.spr_u201D_ = recoveredValue14;
      return;
   }

   public sprgnm(com.spire.presentation.packages.sprddm arg0, com.spire.presentation.packages.sproug arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }
}
