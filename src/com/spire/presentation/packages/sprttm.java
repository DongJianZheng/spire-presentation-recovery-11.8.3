package com.spire.presentation.packages;

public class sprttm extends sprqqe {
   private final sprszm spr_u203C_;
   private final sprszm spr_u201D_;
   private final sprszm spr_u2031_;

   public sprszm spr_u257F__u2501_/* $VF was: spr╿━ */() {
      return this.spr_u201D_;
   }

   public static com.spire.presentation.packages.sprttm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprttm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprttm)(null);
         } else {
            com.spire.presentation.packages.sprttm recoveredValue3 = new com.spire.presentation.packages.sprttm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprttm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprttm recoveredValue4 = (com.spire.presentation.packages.sprttm)(arg0);
         return (com.spire.presentation.packages.sprttm)(recoveredValue4);
      }
   }

   public sprszm spr_u258B__u2501_/* $VF was: spr▋━ */() {
      return this.spr_u2031_;
   }

   public static sprttm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }

   public sprszm spr_u251A__u2500_/* $VF was: spr┚─ */() {
      return this.spr_u203C_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(3);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      return new sprcen(sprrvm);
   }


   private sprttm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 3)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprfsz.spr_u2156__u201C_((java.lang.String)(("P@ZAK\\\\MM\u000eJKH[\\@ZK\u0019]PT\\"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprszm recoveredValue6 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
      this.spr_u201D_ = recoveredValue6;
      com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprszm recoveredValue8 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
      this.spr_u203C_ = recoveredValue8;
      com.spire.presentation.packages.sprco recoveredValue9 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(2));
      com.spire.presentation.packages.sprszm recoveredValue10 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
      this.spr_u2031_ = recoveredValue10;
      return;
   }
}
