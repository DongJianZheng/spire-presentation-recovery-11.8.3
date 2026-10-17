package com.spire.presentation.packages;

public class sprqlm extends sprqqe {
   private sprco spr_u201D_;
   private sprlem spr_u2031_;

   

   public static com.spire.presentation.packages.sprqlm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprqlm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprqlm)(null);
         } else {
            com.spire.presentation.packages.sprqlm recoveredValue3 = new com.spire.presentation.packages.sprqlm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprqlm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprqlm recoveredValue4 = (com.spire.presentation.packages.sprqlm)(arg0);
         return (com.spire.presentation.packages.sprqlm)(recoveredValue4);
      }
   }

   public sprlem spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      return new sprcen(sprrvm);
   }

   

   public sprco spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }


   public sprqlm(java.lang.String arg0, com.spire.presentation.packages.sprco arg1) {
      com.spire.presentation.packages.sprlem recoveredValue1 = new com.spire.presentation.packages.sprlem((java.lang.String)(arg0));
      this((com.spire.presentation.packages.sprlem)(recoveredValue1), (com.spire.presentation.packages.sprco)(arg1));
      return;
   }

   private sprqlm(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprlem recoveredValue1 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue0));
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.sprco recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      this.spr_u201D_ = recoveredValue2;
      return;
   }

   public sprqlm(com.spire.presentation.packages.sprlem arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }
}
