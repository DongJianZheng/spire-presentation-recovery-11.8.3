package com.spire.presentation.packages;

public class sprkim extends sprqqe {
   public sprmfm spr_u203C_;
   public sprgbf spr_u201D_;
   public sprddm spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(3);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      return new sprcen(sprrvm);
   }

   public sprmfm spr_u251C__u21C7_/* $VF was: spr├⇇ */() {
      return this.spr_u203C_;
   }

   public static com.spire.presentation.packages.sprkim spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprkim);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprkim)(null);
         } else {
            com.spire.presentation.packages.sprkim recoveredValue3 = new com.spire.presentation.packages.sprkim((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprkim)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprkim recoveredValue4 = (com.spire.presentation.packages.sprkim)(arg0);
         return (com.spire.presentation.packages.sprkim)(recoveredValue4);
      }
   }

   public sprgbf spr_u2535__u21C7_/* $VF was: spr┵⇇ */() {
      return this.spr_u201D_;
   }

   public sprddm spr_u2518__u203B_/* $VF was: spr┘※ */() {
      return this.spr_u2031_;
   }

   


   private sprkim(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 3)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhcea.spr_u2156__u201C_((java.lang.String)(("C<e}r8p(d3b8!.h'dg!"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      }
      com.spire.presentation.packages.sprco recoveredValue11 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprmfm recoveredValue12 = com.spire.presentation.packages.sprmfm.spr_u2531__u201C_((java.lang.Object)(recoveredValue11));
      this.spr_u203C_ = recoveredValue12;
      com.spire.presentation.packages.sprco recoveredValue13 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprddm recoveredValue14 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue13));
      this.spr_u2031_ = recoveredValue14;
      com.spire.presentation.packages.sprco recoveredValue15 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(2));
      com.spire.presentation.packages.sprgbf recoveredValue16 = com.spire.presentation.packages.sprgbf.spr_u2531__u201C_((java.lang.Object)(recoveredValue15));
      this.spr_u201D_ = recoveredValue16;
      return;
   }

   public sprkim(com.spire.presentation.packages.sprmfm arg0, com.spire.presentation.packages.sprddm arg1, com.spire.presentation.packages.sprgbf arg2) {
      super();
      this.spr_u203C_ = arg0;
      this.spr_u2031_ = arg1;
      this.spr_u201D_ = arg2;
      return;
   }
}
