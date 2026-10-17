package com.spire.presentation.packages;

public class sprwsm extends sprqqe {
   private final sprybn spr_u201D_;
   private final sprszm spr_u2031_;

   public static com.spire.presentation.packages.sprwsm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprwsm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprwsm)(null);
         } else {
            com.spire.presentation.packages.sprwsm recoveredValue3 = new com.spire.presentation.packages.sprwsm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprwsm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprwsm recoveredValue4 = (com.spire.presentation.packages.sprwsm)(arg0);
         return (com.spire.presentation.packages.sprwsm)(recoveredValue4);
      }
   }

   public sprybn[] spr_u2539__u2500_/* $VF was: spr┹─ */() {
      sprybn[] asprybn1 = new sprybn[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprybn[] asprybn = asprybn1;

      int i;
      for (int j = i = 0; j != this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         int k = i;
         sprybn sprybn = com.spire.presentation.packages.sprybn.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprybn[k] = sprybn;
      }

      return asprybn;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      return new sprcen(sprrvm);
   }

   

   public sprybn spr_u2542__u2500_/* $VF was: spr╂─ */() {
      return this.spr_u201D_;
   }


   private sprwsm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprhcaa.spr_u2156__u201C_((java.lang.String)(("?K5J$W3F\"\u0005%@'P3K5@vV?_3"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprybn recoveredValue6 = com.spire.presentation.packages.sprybn.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
      this.spr_u201D_ = recoveredValue6;
      com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprszm recoveredValue8 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
      this.spr_u2031_ = recoveredValue8;
      return;
   }

   public sprwsm(com.spire.presentation.packages.sprybn arg0, com.spire.presentation.packages.sprszm arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }
}
