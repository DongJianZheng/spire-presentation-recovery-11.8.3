package com.spire.presentation.packages;

public class sprmkm extends sprqqe {
   private sprxkm spr_u201D_;
   private spratm spr_u2031_;

   public sprxkm spr_u2541__u21C6_/* $VF was: spr╁⇆ */() {
      return this.spr_u201D_;
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      if (null != this.spr_u2031_) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      }

      return new sprcen(sprrvm);
   }

   public spratm spr_u2506__u21C7_/* $VF was: spr┆⇇ */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.sprmkm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprmkm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprmkm)(null);
         } else {
            com.spire.presentation.packages.sprmkm recoveredValue3 = new com.spire.presentation.packages.sprmkm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprmkm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprmkm recoveredValue4 = (com.spire.presentation.packages.sprmkm)(arg0);
         return (com.spire.presentation.packages.sprmkm)(recoveredValue4);
      }
   }

   


   public sprmkm(com.spire.presentation.packages.sprxkm arg0, com.spire.presentation.packages.spratm arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }

   private sprmkm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue0 < 1) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprrqr.spr_u2156__u201C_((java.lang.String)(("y\u0000_AH\u0004J\u0014^\u000fX\u0004\u001b\u0012R\u001b^[\u001b"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      } else {
         int recoveredValue11 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (!(recoveredValue11 <= 2)) {
            java.lang.IllegalArgumentException recoveredValue21 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprrqr.spr_u2156__u201C_((java.lang.String)(("y\u0000_AH\u0004J\u0014^\u000fX\u0004\u001b\u0012R\u001b^[\u001b"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
            throw recoveredValue21;
         }
         com.spire.presentation.packages.sprco recoveredValue22 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sprxkm recoveredValue23 = com.spire.presentation.packages.sprxkm.spr_u2531__u201C_((java.lang.Object)(recoveredValue22));
         this.spr_u201D_ = recoveredValue23;
         int recoveredValue24 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (recoveredValue24 <= 1) {
            return;
         } else {
            com.spire.presentation.packages.sprco recoveredValue25 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
            com.spire.presentation.packages.spratm recoveredValue26 = com.spire.presentation.packages.spratm.spr_u2531__u201C_((java.lang.Object)(recoveredValue25));
            this.spr_u2031_ = recoveredValue26;
            return;
         }
      }
   }

   public sprmkm(com.spire.presentation.packages.sprxkm arg0) {
      this((com.spire.presentation.packages.sprxkm)(arg0), (com.spire.presentation.packages.spratm)(null));
      return;
   }
}
