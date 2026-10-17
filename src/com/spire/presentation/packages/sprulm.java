package com.spire.presentation.packages;

public class sprulm extends sprqqe {
   private sprco spr_u201D_;
   private sprlem spr_u2031_;

   public sprco spr_u21C7__u21C6_/* $VF was: spr⇇⇆ */() {
      return this.spr_u201D_;
   }

   public static com.spire.presentation.packages.sprulm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprulm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprulm)(null);
         } else {
            com.spire.presentation.packages.sprulm recoveredValue3 = new com.spire.presentation.packages.sprulm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprulm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprulm recoveredValue4 = (com.spire.presentation.packages.sprulm)(arg0);
         return (com.spire.presentation.packages.sprulm)(recoveredValue4);
      }
   }

   public sprlem spr_u233A__u21C6_/* $VF was: spr⌺⇆ */() {
      return this.spr_u2031_;
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      return new sprcen(sprrvm);
   }


   private sprulm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprqzx.spr_u2156__u201C_((java.lang.String)(("7\r\u0011L\u0006\t\u0004\u0019\u0010\u0002\u0016\tU\u001f\u001c\u0016\u0010VU"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      }
      com.spire.presentation.packages.sprlem recoveredValue15 = new com.spire.presentation.packages.sprlem((java.lang.String)((((com.spire.presentation.packages.sprlem)(((com.spire.presentation.packages.sprlem)((java.lang.Object)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0)))))))).spr_u2539__u2018_())));
      this.spr_u2031_ = recoveredValue15;
      try {
         com.spire.presentation.packages.sprco recoveredValue16 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sprxgf recoveredValue17 = ((com.spire.presentation.packages.sprco)(recoveredValue16)).spr_u201C_();
         java.lang.String recoveredValue18 = "DER";
         byte[] recoveredValue19 = ((com.spire.presentation.packages.sprxgf)(recoveredValue17)).spr_u2339__u201C_((java.lang.String)(recoveredValue18));
         com.spire.presentation.packages.sprxgf recoveredValue20 = com.spire.presentation.packages.sprxgf.spr_u25D1__u2019_((byte[])(recoveredValue19));
         this.spr_u201D_ = recoveredValue20;
         return;
      } catch (java.io.IOException recoveredValue21) {
         java.lang.IllegalStateException recoveredValue23 = new java.lang.IllegalStateException();
         throw recoveredValue23;
      }
   }

   public sprulm(com.spire.presentation.packages.sprlem arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }
}
