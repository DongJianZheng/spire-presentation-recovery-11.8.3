package com.spire.presentation.packages;

public class sprkrm extends sprqqe {
   private final byte[] spr_u203C_;
   private final sprddm spr_u201D_;
   private final sprddm spr_u2031_;

   public sprddm spr_u257B__u2500_/* $VF was: spr╻─ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(3);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprfvg(this.spr_u2538__u222B_/* $VF was: spr┸∫ */()));
      return new sprcen(sprrvm);
   }

   public static com.spire.presentation.packages.sprkrm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprkrm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprkrm)(null);
         } else {
            com.spire.presentation.packages.sprkrm recoveredValue3 = new com.spire.presentation.packages.sprkrm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprkrm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprkrm recoveredValue4 = (com.spire.presentation.packages.sprkrm)(arg0);
         return (com.spire.presentation.packages.sprkrm)(recoveredValue4);
      }
   }

   public byte[] spr_u2538__u222B_/* $VF was: spr┸∫ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_);
   }

   public sprddm spr_u2543__u2501_/* $VF was: spr╃━ */() {
      return this.spr_u2031_;
   }

   


   private sprkrm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 3)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprhln.spr_u2156__u201C_((java.lang.String)(("ngdfu{bjs)tlv|bgdl'znsb"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprddm recoveredValue6 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
      this.spr_u2031_ = recoveredValue6;
      com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprddm recoveredValue8 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
      this.spr_u201D_ = recoveredValue8;
      com.spire.presentation.packages.sprco recoveredValue9 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(2));
      com.spire.presentation.packages.sproug recoveredValue10 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
      byte[] recoveredValue11 = ((com.spire.presentation.packages.sproug)(recoveredValue10)).spr_u222D__u21C6_();
      byte[] recoveredValue12 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(recoveredValue11));
      this.spr_u203C_ = recoveredValue12;
      return;
   }

   public sprkrm(com.spire.presentation.packages.sprddm arg0, com.spire.presentation.packages.sprddm arg1, byte[] arg2) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      byte[] recoveredValue0 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg2));
      this.spr_u203C_ = recoveredValue0;
      return;
   }
}
