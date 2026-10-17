package com.spire.presentation.packages;

public class sprskm extends sprqqe {
   private final sprco spr_u203C_;
   private final sprybn spr_u201D_;
   private final sprlem spr_u2031_;

   public sprybn spr_u2524__u2500_/* $VF was: spr┤─ */() {
      return this.spr_u201D_;
   }

   public static com.spire.presentation.packages.sprskm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprskm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprskm)(null);
         } else {
            com.spire.presentation.packages.sprskm recoveredValue3 = new com.spire.presentation.packages.sprskm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprskm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprskm recoveredValue4 = (com.spire.presentation.packages.sprskm)(arg0);
         return (com.spire.presentation.packages.sprskm)(recoveredValue4);
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(3);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      return new sprcen(sprrvm);
   }

   public static sprskm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }

   public sprlem spr_u2109__u2500_/* $VF was: spr℉─ */() {
      return this.spr_u2031_;
   }

   public sprco spr_u2514__u2500_/* $VF was: spr└─ */() {
      return this.spr_u203C_;
   }

   


   private sprskm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 3)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprfvca.spr_u2156__u201C_((java.lang.String)(("D<N=_ H1Yr^7\\'H<N7\r!D(H"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprybn recoveredValue6 = com.spire.presentation.packages.sprybn.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
      this.spr_u201D_ = recoveredValue6;
      com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprlem recoveredValue8 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
      this.spr_u2031_ = recoveredValue8;
      com.spire.presentation.packages.sprco recoveredValue9 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(2));
      this.spr_u203C_ = recoveredValue9;
      return;
   }

   public sprskm(com.spire.presentation.packages.sprybn arg0, com.spire.presentation.packages.sprlem arg1, com.spire.presentation.packages.sprco arg2) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      this.spr_u203C_ = arg2;
      return;
   }
}
