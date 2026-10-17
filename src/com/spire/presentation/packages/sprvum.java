package com.spire.presentation.packages;

public class sprvum extends sprqqe {
   public sproug spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(1);
      if (this.spr_u2031_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      }

      return new sprcen(sprrvm);
   }

   public byte[] spr_u252A_/* $VF was: spr┪ */() {
      return this.spr_u2031_ != null ? sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_.spr_u222D__u21C6_/* $VF was: spr∭⇆ */()) : null;
   }

   public static com.spire.presentation.packages.sprvum spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprvum);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprvum)(null);
         } else {
            com.spire.presentation.packages.sprvum recoveredValue3 = new com.spire.presentation.packages.sprvum((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprvum)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprvum recoveredValue4 = (com.spire.presentation.packages.sprvum)(arg0);
         return (com.spire.presentation.packages.sprvum)(recoveredValue4);
      }
   }

   


   private sprvum(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue0 != 1) {
         this.spr_u2031_ = null;
         return;
      } else {
         com.spire.presentation.packages.sprco recoveredValue1 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sproug recoveredValue2 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue1));
         this.spr_u2031_ = recoveredValue2;
         return;
      }
   }

   public sprvum(byte[] arg0) {
      super();
      com.spire.presentation.packages.sprfvg recoveredValue2 = new com.spire.presentation.packages.sprfvg((byte[])((com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg0)))));
      this.spr_u2031_ = recoveredValue2;
      return;
   }
}
