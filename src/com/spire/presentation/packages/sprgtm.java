package com.spire.presentation.packages;

public class sprgtm extends sprqqe {
   private final sprcom spr_u201D_;
   private final sprco spr_u2031_;

   public boolean spr_u252D__u222B_/* $VF was: spr┭∫ */() {
      return this.spr_u2031_ != null;
   }

   public sprcom spr_u25D1__u2042_/* $VF was: spr◑⁂ */() {
      return this.spr_u201D_;
   }

   public static com.spire.presentation.packages.sprgtm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprgtm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprgtm)(null);
         } else {
            com.spire.presentation.packages.sprgtm recoveredValue3 = new com.spire.presentation.packages.sprgtm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprgtm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprgtm recoveredValue4 = (com.spire.presentation.packages.sprgtm)(arg0);
         return (com.spire.presentation.packages.sprgtm)(recoveredValue4);
      }
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm;
      (sprrvm = new sprrvm(2)).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      if (this.spr_u2031_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      }

      return new sprcen(sprrvm);
   }

   public sprco spr_u2503__u21AE_/* $VF was: spr┃↮ */() {
      return this.spr_u2031_;
   }

   

   

   public boolean spr_u322E__u20DE__u222B_/* $VF was: spr㈮⃞∫ */() {
      return this.spr_u2031_ instanceof sprkgn;
   }


   public sprgtm(com.spire.presentation.packages.sprcom arg0, com.spire.presentation.packages.sprkgn arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }

   public sprgtm(com.spire.presentation.packages.sprcom arg0, com.spire.presentation.packages.sprigm arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }

   private sprgtm(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprcom recoveredValue1 = com.spire.presentation.packages.sprcom.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u201D_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue2 <= 1) {
         this.spr_u2031_ = null;
         return;
      } else {
         com.spire.presentation.packages.sprco recoveredValue3 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
         boolean recoveredValue4 = ((java.lang.Object)(recoveredValue3) instanceof com.spire.presentation.packages.sprkgn);
         if ((recoveredValue4 ? 1 : 0) != 0) {
            com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
            this.spr_u2031_ = recoveredValue5;
            return;
         } else {
            com.spire.presentation.packages.sprco recoveredValue6 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
            com.spire.presentation.packages.sprigm recoveredValue7 = com.spire.presentation.packages.sprigm.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
            this.spr_u2031_ = recoveredValue7;
            return;
         }
      }
   }

   public sprgtm(com.spire.presentation.packages.sprcom arg0) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = null;
      return;
   }
}
