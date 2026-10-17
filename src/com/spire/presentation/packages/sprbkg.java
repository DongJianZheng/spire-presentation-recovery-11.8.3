package com.spire.presentation.packages;

public class sprbkg extends sprqqe {
   private byte[] spr_u201D_;
   private byte[] spr_u2031_;

   

   public byte[] spr_u2541__u2327_/* $VF was: spr╁⌧ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm();
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprfvg(this.spr_u201D_));
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprfvg(this.spr_u2031_));
      return new sprcen(sprrvm);
   }

   public byte[] spr_u2512__u00AC_/* $VF was: spr┒¬ */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.sprbkg spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprbkg);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprbkg)(null);
         } else {
            com.spire.presentation.packages.sprbkg recoveredValue3 = new com.spire.presentation.packages.sprbkg((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprbkg)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprbkg recoveredValue4 = (com.spire.presentation.packages.sprbkg)(arg0);
         return (com.spire.presentation.packages.sprbkg)(recoveredValue4);
      }
   }


   public sprbkg(byte[] arg0, byte[] arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }

   private sprbkg(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sproug recoveredValue1 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      byte[] recoveredValue2 = ((com.spire.presentation.packages.sproug)(recoveredValue1)).spr_u222D__u21C6_();
      byte[] recoveredValue3 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(recoveredValue2));
      this.spr_u201D_ = recoveredValue3;
      com.spire.presentation.packages.sprco recoveredValue4 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sproug recoveredValue5 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
      byte[] recoveredValue6 = ((com.spire.presentation.packages.sproug)(recoveredValue5)).spr_u222D__u21C6_();
      byte[] recoveredValue7 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(recoveredValue6));
      this.spr_u2031_ = recoveredValue7;
      return;
   }
}
