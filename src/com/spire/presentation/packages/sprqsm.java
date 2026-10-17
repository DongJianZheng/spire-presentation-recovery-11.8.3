package com.spire.presentation.packages;

public class sprqsm extends sprqqe {
   private final sprlem spr_u203C_;
   private final sprybn spr_u201D_;
   private final spridn spr_u2031_;

   public spridn spr_u251B__u21C6_/* $VF was: spr┛⇆ */() {
      return this.spr_u2031_;
   }

   

   public sprybn spr_u2524__u2500_/* $VF was: spr┤─ */() {
      return this.spr_u201D_;
   }

   public static com.spire.presentation.packages.sprqsm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprqsm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprqsm)(null);
         } else {
            com.spire.presentation.packages.sprqsm recoveredValue3 = new com.spire.presentation.packages.sprqsm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprqsm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprqsm recoveredValue4 = (com.spire.presentation.packages.sprqsm)(arg0);
         return (com.spire.presentation.packages.sprqsm)(recoveredValue4);
      }
   }

   public sprlem spr_u2509__u21C6_/* $VF was: spr┉⇆ */() {
      return this.spr_u203C_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprco[] asprco = new sprco[3];
      boolean flag = true;
      asprco[0] = this.spr_u201D_;
      asprco[1] = this.spr_u203C_;
      asprco[2] = this.spr_u2031_;
      return new sprcen(asprco);
   }


   public sprqsm(com.spire.presentation.packages.sprybn arg0, com.spire.presentation.packages.sprlem arg1, com.spire.presentation.packages.spridn arg2) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u203C_ = arg1;
      this.spr_u2031_ = arg2;
      return;
   }

   private sprqsm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 3)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprvub.spr_u2156__u201C_((java.lang.String)(("8\u00052\u0004#\u00194\b%K\"\u000e \u001e4\u00052\u000eq\u00188\u00114"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprybn recoveredValue6 = com.spire.presentation.packages.sprybn.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
      this.spr_u201D_ = recoveredValue6;
      com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprlem recoveredValue8 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
      this.spr_u203C_ = recoveredValue8;
      com.spire.presentation.packages.sprco recoveredValue9 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(2));
      com.spire.presentation.packages.spridn recoveredValue10 = com.spire.presentation.packages.spridn.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
      this.spr_u2031_ = recoveredValue10;
      return;
   }
}
