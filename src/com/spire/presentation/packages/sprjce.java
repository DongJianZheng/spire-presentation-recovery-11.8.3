package com.spire.presentation.packages;

public class sprjce extends sprkra {
   private sprtzd spr_u201D_;
   private sprxte spr_u2031_;

   public static com.spire.presentation.packages.sprjce spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprjce);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprjce)(null);
         } else {
            com.spire.presentation.packages.sprjce recoveredValue3 = new com.spire.presentation.packages.sprjce((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprjce)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprjce recoveredValue4 = (com.spire.presentation.packages.sprjce)(arg0);
         return (com.spire.presentation.packages.sprjce)(recoveredValue4);
      }
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      if (this.spr_u2031_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      }

      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      return new sprpse(sprlre);
   }

   

   public sprtzd spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() {
      return this.spr_u201D_;
   }

   public sprxte spr_u2514__u21C7_/* $VF was: spr└⇇ */() {
      return this.spr_u2031_;
   }

   


   private sprjce(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.spra recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprvva recoveredValue2 = ((com.spire.presentation.packages.spra)(recoveredValue0)).spr_u201C_();
      boolean recoveredValue3 = ((java.lang.Object)(recoveredValue2) instanceof com.spire.presentation.packages.sprxte);
      if ((recoveredValue3 ? 1 : 0) == 0) {
         com.spire.presentation.packages.spra recoveredValue4 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sprtzd recoveredValue5 = com.spire.presentation.packages.sprtzd.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
         this.spr_u201D_ = recoveredValue5;
         return;
      } else {
         com.spire.presentation.packages.sprxte recoveredValue6 = com.spire.presentation.packages.sprxte.spr_u2531__u201C_((java.lang.Object)(recoveredValue1));
         this.spr_u2031_ = recoveredValue6;
         com.spire.presentation.packages.spra recoveredValue7 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sprtzd recoveredValue8 = com.spire.presentation.packages.sprtzd.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
         this.spr_u201D_ = recoveredValue8;
         return;
      }
   }

   public sprjce(com.spire.presentation.packages.sprtzd arg0) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = null;
      return;
   }

   public sprjce(com.spire.presentation.packages.sprtzd arg0, com.spire.presentation.packages.sprxte arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }
}
