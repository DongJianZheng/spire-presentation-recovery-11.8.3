package com.spire.presentation.packages;

public class sprafg extends sprqqe {
   private sprktm spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm;
      (sprrvm = new sprrvm()).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprfvg(this.spr_u2031_));
      return new sprcen(sprrvm);
   }

   

   public static com.spire.presentation.packages.sprafg spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprafg);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprafg)(null);
         } else {
            com.spire.presentation.packages.sprafg recoveredValue3 = new com.spire.presentation.packages.sprafg((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprafg)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprafg recoveredValue4 = (com.spire.presentation.packages.sprafg)(arg0);
         return (com.spire.presentation.packages.sprafg)(recoveredValue4);
      }
   }

   public byte[] spr_u2157_/* $VF was: spr⅗ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }


   private sprafg(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprzyaa.spr_u2156__u201C_((java.lang.String)(("\tA\u0000MZG\u001c\b\tM\u000b\bG\b"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      }
      com.spire.presentation.packages.sprco recoveredValue11 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprktm recoveredValue12 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue11));
      this.spr_u201D_ = recoveredValue12;
      com.spire.presentation.packages.sprco recoveredValue13 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sproug recoveredValue14 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue13));
      byte[] recoveredValue15 = ((com.spire.presentation.packages.sproug)(recoveredValue14)).spr_u222D__u21C6_();
      this.spr_u2031_ = recoveredValue15;
      return;
   }

   public sprafg(byte[] arg0) {
      super();
      com.spire.presentation.packages.sprktm recoveredValue1 = new com.spire.presentation.packages.sprktm((long)(0L));
      this.spr_u201D_ = recoveredValue1;
      this.spr_u2031_ = arg0;
      return;
   }
}
