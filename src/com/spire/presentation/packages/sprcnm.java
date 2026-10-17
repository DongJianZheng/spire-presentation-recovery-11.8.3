package com.spire.presentation.packages;

public class sprcnm extends sprqqe {
   private sprhgm spr_u201D_;
   private final sprikm spr_u2031_;

   /** @deprecated */
   

   public static com.spire.presentation.packages.sprcnm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprcnm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprcnm)(null);
         } else {
            com.spire.presentation.packages.sprcnm recoveredValue3 = new com.spire.presentation.packages.sprcnm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprcnm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprcnm recoveredValue4 = (com.spire.presentation.packages.sprcnm)(arg0);
         return (com.spire.presentation.packages.sprcnm)(recoveredValue4);
      }
   }

   public sprhgm spr_u215F__u21C6_/* $VF was: spr⅟⇆ */() {
      return this.spr_u201D_;
   }

   

   public sprikm spr_u2553__u222B_/* $VF was: spr╓∫ */() {
      return this.spr_u2031_;
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm;
      (sprrvm = new sprrvm(2)).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      if (this.spr_u201D_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      }

      return new sprcen(sprrvm);
   }


   public sprcnm(com.spire.presentation.packages.sprikm arg0, com.spire.presentation.packages.sprmbm arg1) {
      super();
      this.spr_u2031_ = arg0;
      com.spire.presentation.packages.sprxgf recoveredValue0 = ((com.spire.presentation.packages.sprmbm)(arg1)).spr_u201C_();
      com.spire.presentation.packages.sprhgm recoveredValue1 = com.spire.presentation.packages.sprhgm.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u201D_ = recoveredValue1;
      return;
   }

   private sprcnm(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprikm recoveredValue1 = com.spire.presentation.packages.sprikm.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u2031_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue2 <= 1) {
         return;
      } else {
         com.spire.presentation.packages.sprco recoveredValue3 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sprhgm recoveredValue4 = com.spire.presentation.packages.sprhgm.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
         this.spr_u201D_ = recoveredValue4;
         return;
      }
   }

   public sprcnm(com.spire.presentation.packages.sprikm arg0, com.spire.presentation.packages.sprhgm arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }

   public sprcnm(com.spire.presentation.packages.sprikm arg0) {
      super();
      this.spr_u2031_ = arg0;
      return;
   }
}
