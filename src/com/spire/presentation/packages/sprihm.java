package com.spire.presentation.packages;

public class sprihm extends sprqqe {
   private sprco spr_u201D_;
   private sprlem spr_u2031_;

   public static com.spire.presentation.packages.sprihm spr_u257A__u2500_(com.spire.presentation.packages.sprqqe arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprihm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprihm)(null);
         } else {
            com.spire.presentation.packages.sprihm recoveredValue3 = new com.spire.presentation.packages.sprihm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprihm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprihm recoveredValue4 = (com.spire.presentation.packages.sprihm)(arg0);
         return (com.spire.presentation.packages.sprihm)(recoveredValue4);
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      return new sprfdn(sprrvm);
   }

   public static sprihm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u257A__u2500_/* $VF was: spr╺─ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }

   


   private sprihm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spreqy.spr_u2156__u201C_((java.lang.String)(("M^UB]\fIIKY_BYI\u001a_SV_\fSB\u001aOUBIXHYYXU^\u0000\f"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      }
      com.spire.presentation.packages.sprco recoveredValue11 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprlem recoveredValue12 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue11));
      this.spr_u2031_ = recoveredValue12;
      com.spire.presentation.packages.sprco recoveredValue13 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      this.spr_u201D_ = recoveredValue13;
      return;
   }

   public sprihm(com.spire.presentation.packages.sprlem arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }
}
