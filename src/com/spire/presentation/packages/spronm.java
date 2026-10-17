package com.spire.presentation.packages;

public class spronm extends sprqqe {
   private sprlem spr_u201D_;
   private sprco spr_u2031_;

   public sprco spr_u201D__u21C6_/* $VF was: spr”⇆ */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.spronm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.spronm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.spronm)(null);
         } else {
            com.spire.presentation.packages.spronm recoveredValue3 = new com.spire.presentation.packages.spronm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.spronm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.spronm recoveredValue4 = (com.spire.presentation.packages.spronm)(arg0);
         return (com.spire.presentation.packages.spronm)(recoveredValue4);
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      return new sprcen(sprrvm);
   }

   

   public sprlem spr_u2502__u21C7_/* $VF was: spr│⇇ */() {
      return this.spr_u201D_;
   }


   public spronm(com.spire.presentation.packages.sprlem arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }

   private spronm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprumn.spr_u2156__u201C_((java.lang.String)(("Ebc#tfvvbmdf'pnyb9'"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      }
      com.spire.presentation.packages.sprco recoveredValue11 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprlem recoveredValue12 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue11));
      this.spr_u201D_ = recoveredValue12;
      try {
         com.spire.presentation.packages.sprco recoveredValue13 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sprxgf recoveredValue14 = ((com.spire.presentation.packages.sprco)(recoveredValue13)).spr_u201C_();
         java.lang.String recoveredValue15 = "DER";
         byte[] recoveredValue16 = ((com.spire.presentation.packages.sprxgf)(recoveredValue14)).spr_u2339__u201C_((java.lang.String)(recoveredValue15));
         com.spire.presentation.packages.sprxgf recoveredValue17 = com.spire.presentation.packages.sprxgf.spr_u25D1__u2019_((byte[])(recoveredValue16));
         this.spr_u2031_ = recoveredValue17;
         return;
      } catch (java.io.IOException recoveredValue18) {
         java.lang.IllegalStateException recoveredValue20 = new java.lang.IllegalStateException();
         throw recoveredValue20;
      }
   }
}
