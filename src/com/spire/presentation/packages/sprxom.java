package com.spire.presentation.packages;

public class sprxom extends sprqqe {
   private sprpfn spr_u201D_;
   private sprpfn spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      return new sprcen(sprrvm);
   }

   public String spr_u215D__u21C7_/* $VF was: spr⅝⇇ */() {
      return this.spr_u201D_.spr_u2327_/* $VF was: spr⌧ */();
   }

   public String spr_u2523__u21C6_/* $VF was: spr┣⇆ */() {
      return this.spr_u2031_.spr_u2327_/* $VF was: spr⌧ */();
   }

   

   public static com.spire.presentation.packages.sprxom spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprxom);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprxom)(null);
         } else {
            com.spire.presentation.packages.sprxom recoveredValue3 = new com.spire.presentation.packages.sprxom((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprxom)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprxom recoveredValue4 = (com.spire.presentation.packages.sprxom)(arg0);
         return (com.spire.presentation.packages.sprxom)(recoveredValue4);
      }
   }


   public sprxom(java.lang.String arg0, java.lang.String arg1) {
      super();
      com.spire.presentation.packages.sprldn recoveredValue1 = new com.spire.presentation.packages.sprldn((java.lang.String)(arg0));
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.sprldn recoveredValue3 = new com.spire.presentation.packages.sprldn((java.lang.String)(arg1));
      this.spr_u2031_ = recoveredValue3;
      return;
   }

   private sprxom(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprxfaa.spr_u2156__u201C_((java.lang.String)(("\\d^tJoLd\u000fv]nAf\u000frF{J!In]!cE|WJs\\h@ofoIn"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprpfn recoveredValue6 = com.spire.presentation.packages.sprpfn.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
      this.spr_u201D_ = recoveredValue6;
      com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprpfn recoveredValue8 = com.spire.presentation.packages.sprpfn.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
      this.spr_u2031_ = recoveredValue8;
      return;
   }
}
