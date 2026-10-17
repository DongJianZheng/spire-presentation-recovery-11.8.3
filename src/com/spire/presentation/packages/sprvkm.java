package com.spire.presentation.packages;

public class sprvkm extends sprqqe {
   public sproug spr_u201D_;
   public sprktm spr_u2031_;

   public int spr_u2538__u21C6_/* $VF was: spr┸⇆ */() {
      return this.spr_u2031_.spr_u2122__u232E_/* $VF was: spr™⌮ */();
   }

   public sproug spr_u222B__u21C6_/* $VF was: spr∫⇆ */() {
      return this.spr_u201D_;
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      return new sprcen(sprrvm);
   }

   public static com.spire.presentation.packages.sprvkm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprvkm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprvkm)(null);
         } else {
            com.spire.presentation.packages.sprvkm recoveredValue3 = new com.spire.presentation.packages.sprvkm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprvkm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprvkm recoveredValue4 = (com.spire.presentation.packages.sprvkm)(arg0);
         return (com.spire.presentation.packages.sprvkm)(recoveredValue4);
      }
   }


   public sprvkm(int arg0, com.spire.presentation.packages.sproug arg1) {
      super();
      com.spire.presentation.packages.sprktm recoveredValue2 = new com.spire.presentation.packages.sprktm((long)(((long)(arg0))));
      this.spr_u2031_ = recoveredValue2;
      this.spr_u201D_ = arg1;
      return;
   }

   private sprvkm(com.spire.presentation.packages.sprszm arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = ((java.util.Enumeration)(recoveredValue0)).nextElement();
      com.spire.presentation.packages.sprktm recoveredValue3 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u2031_ = recoveredValue3;
      java.lang.Object recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
      com.spire.presentation.packages.sproug recoveredValue5 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
      this.spr_u201D_ = recoveredValue5;
      return;
   }
}
