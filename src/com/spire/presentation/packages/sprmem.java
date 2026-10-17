package com.spire.presentation.packages;

public class sprmem extends sprqqe {
   private sprco spr_u201D_;
   private sprlem spr_u2031_;

   

   public sprco spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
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

   public static com.spire.presentation.packages.sprmem spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprmem);
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprmem recoveredValue1 = (com.spire.presentation.packages.sprmem)((java.lang.Object)(arg0));
         return (com.spire.presentation.packages.sprmem)(recoveredValue1);
      }
      if (!(arg0 == null)) {
         com.spire.presentation.packages.sprmem recoveredValue4 = new com.spire.presentation.packages.sprmem((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
         return (com.spire.presentation.packages.sprmem)(recoveredValue4);
      }
      java.lang.IllegalArgumentException recoveredValue8 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprxpo.spr_u2156__u201C_((java.lang.String)(("9>;'w=6'\".w\"9k0.#\u000298#*9(2c~"))))));
      throw recoveredValue8;
   }


   public sprmem(com.spire.presentation.packages.sprlem arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }

   private sprmem(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprlem recoveredValue1 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue0));
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.sprco recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      this.spr_u201D_ = recoveredValue2;
      return;
   }
}
