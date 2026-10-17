package com.spire.presentation.packages;

public class sprrrm extends sprqqe {
   private int spr_u201D_;
   private byte[] spr_u2031_;

   public int spr_u2159__u222B_/* $VF was: spr⅙∫ */() {
      return this.spr_u201D_;
   }

   public static com.spire.presentation.packages.sprrrm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprrrm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprrrm)(null);
         } else {
            com.spire.presentation.packages.sprrrm recoveredValue3 = new com.spire.presentation.packages.sprrrm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprrrm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprrrm recoveredValue4 = (com.spire.presentation.packages.sprrrm)(arg0);
         return (com.spire.presentation.packages.sprrrm)(recoveredValue4);
      }
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprfvg(this.spr_u2031_));
      if (this.spr_u201D_ != 12) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(this.spr_u201D_));
      }

      return new sprcen(sprrvm);
   }

   public byte[] spr_u2587__u2013_/* $VF was: spr▇– */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }


   public sprrrm(byte[] arg0, int arg1) {
      super();
      byte[] recoveredValue0 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg0));
      this.spr_u2031_ = recoveredValue0;
      this.spr_u201D_ = arg1;
      return;
   }

   private sprrrm(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sproug recoveredValue1 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      byte[] recoveredValue2 = ((com.spire.presentation.packages.sproug)(recoveredValue1)).spr_u222D__u21C6_();
      this.spr_u2031_ = recoveredValue2;
      int recoveredValue3 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue3 != 2) {
         this.spr_u201D_ = 12;
         return;
      } else {
         com.spire.presentation.packages.sprco recoveredValue4 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sprktm recoveredValue5 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
         int recoveredValue6 = ((com.spire.presentation.packages.sprktm)(recoveredValue5)).spr_u2122__u232E_();
         this.spr_u201D_ = recoveredValue6;
         return;
      }
   }
}
