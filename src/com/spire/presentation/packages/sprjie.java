package com.spire.presentation.packages;

public class sprjie extends sprkra {
   public sprmra spr_u203C_;
   public sprije spr_u201D_;
   public sprbne spr_u2031_;

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlrex;
      sprlre sprlrex__local11_14 = sprlrex = new sprlre();
      sprlrex__local11_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlrex__local11_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      if (this.spr_u2031_ != null) {
         sprlrex__local11_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 0, this.spr_u2031_));
      }

      return new sprpse(sprlrex__local11_14);
   }

   

   public sprije spr_u2518__u203B_/* $VF was: spr┘※ */() {
      return this.spr_u201D_;
   }

   public static sprjie spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   public sprbne spr_u2529__u2031_/* $VF was: spr┩‱ */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.sprjie spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprjie);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprjie)(null);
         } else {
            com.spire.presentation.packages.sprjie recoveredValue3 = new com.spire.presentation.packages.sprjie((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprjie)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprjie recoveredValue4 = (com.spire.presentation.packages.sprjie)(arg0);
         return (com.spire.presentation.packages.sprjie)(recoveredValue4);
      }
   }

   public sprmra spr_u2046_/* $VF was: spr⁆ */() {
      return this.spr_u203C_;
   }

   


   public sprjie(com.spire.presentation.packages.sprije arg0, com.spire.presentation.packages.sprmra arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u203C_ = arg1;
      return;
   }

   private sprjie(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprije recoveredValue1 = com.spire.presentation.packages.sprije.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.spra recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprmra recoveredValue3 = (com.spire.presentation.packages.sprmra)((java.lang.Object)(recoveredValue2));
      this.spr_u203C_ = recoveredValue3;
      int recoveredValue4 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue4 != 3) {
         return;
      } else {
         com.spire.presentation.packages.spra recoveredValue5 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(2));
         com.spire.presentation.packages.spryte recoveredValue6 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue5));
         com.spire.presentation.packages.sprbne recoveredValue7 = com.spire.presentation.packages.sprbne.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue6), (boolean)(((1 & 1) != 0)));
         this.spr_u2031_ = recoveredValue7;
         return;
      }
   }

   public sprjie(com.spire.presentation.packages.sprije arg0, com.spire.presentation.packages.sprmra arg1, com.spire.presentation.packages.sprbne arg2) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u203C_ = arg1;
      this.spr_u2031_ = arg2;
      return;
   }
}
