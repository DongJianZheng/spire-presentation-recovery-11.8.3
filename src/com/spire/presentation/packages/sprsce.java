package com.spire.presentation.packages;

public class sprsce extends sprkra {
   private sprije spr_u2026_;
   private sprbne spr_u203C_;
   private sprige spr_u201D_;
   private sprmra spr_u2031_;

   public sprige spr_u2446__u21C6_/* $VF was: spr⑆⇆ */() {
      return this.spr_u201D_;
   }

   public static sprsce spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   public sprmra spr_u2046_/* $VF was: spr⁆ */() {
      return this.spr_u2031_;
   }

   public sprbne spr_u2529__u2031_/* $VF was: spr┩‱ */() {
      return this.spr_u203C_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlrex;
      sprlre sprlrex__local28_14 = sprlrex = new sprlre();
      sprlrex__local28_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlrex__local28_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2026_);
      sprlrex__local28_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      if (this.spr_u203C_ != null) {
         sprlrex__local28_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 0, this.spr_u203C_));
      }

      return new sprpse(sprlrex__local28_14);
   }

   

   public sprije spr_u2518__u203B_/* $VF was: spr┘※ */() {
      return this.spr_u2026_;
   }

   public static com.spire.presentation.packages.sprsce spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprsce);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprsce)(null);
         } else {
            com.spire.presentation.packages.sprsce recoveredValue3 = new com.spire.presentation.packages.sprsce((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprsce)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprsce recoveredValue4 = (com.spire.presentation.packages.sprsce)(arg0);
         return (com.spire.presentation.packages.sprsce)(recoveredValue4);
      }
   }


   public sprsce(com.spire.presentation.packages.sprige arg0, com.spire.presentation.packages.sprije arg1, com.spire.presentation.packages.sprmra arg2, com.spire.presentation.packages.sprbne arg3) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2026_ = arg1;
      this.spr_u2031_ = arg2;
      this.spr_u203C_ = arg3;
      return;
   }

   private sprsce(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprige recoveredValue1 = com.spire.presentation.packages.sprige.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.spra recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprije recoveredValue3 = com.spire.presentation.packages.sprije.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u2026_ = recoveredValue3;
      com.spire.presentation.packages.spra recoveredValue4 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(2));
      com.spire.presentation.packages.sprmra recoveredValue5 = (com.spire.presentation.packages.sprmra)((java.lang.Object)(recoveredValue4));
      this.spr_u2031_ = recoveredValue5;
      int recoveredValue6 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue6 <= 3) {
         return;
      } else {
         com.spire.presentation.packages.spra recoveredValue7 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(3));
         com.spire.presentation.packages.spryte recoveredValue8 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue7));
         com.spire.presentation.packages.sprbne recoveredValue9 = com.spire.presentation.packages.sprbne.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue8), (boolean)(((1 & 1) != 0)));
         this.spr_u203C_ = recoveredValue9;
         return;
      }
   }
}
