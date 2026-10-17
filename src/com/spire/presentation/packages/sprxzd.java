package com.spire.presentation.packages;

public class sprxzd extends sprkra {
   private sprtzd spr_u201D_;
   private spra spr_u2031_;

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre;
      (sprlre = new sprlre()).spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      if (this.spr_u2031_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      }

      return new sprpse(sprlre);
   }

   public spra spr_u21C7__u21AE_/* $VF was: spr⇇↮ */() {
      return this.spr_u2031_;
   }

   

   public sprtzd spr_u251E__u21C7_/* $VF was: spr┞⇇ */() {
      return this.spr_u201D_;
   }

   public static com.spire.presentation.packages.sprxzd spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprxzd);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprxzd)(null);
         } else {
            com.spire.presentation.packages.sprxzd recoveredValue3 = new com.spire.presentation.packages.sprxzd((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprxzd)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprxzd recoveredValue4 = (com.spire.presentation.packages.sprxzd)(arg0);
         return (com.spire.presentation.packages.sprxzd)(recoveredValue4);
      }
   }

   


   private sprxzd(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprtzd recoveredValue1 = (com.spire.presentation.packages.sprtzd)((java.lang.Object)(recoveredValue0));
      this.spr_u201D_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue2 <= 1) {
         return;
      } else {
         com.spire.presentation.packages.spra recoveredValue3 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
         this.spr_u2031_ = recoveredValue3;
         return;
      }
   }

   public sprxzd(com.spire.presentation.packages.sprtzd arg0) {
      this((com.spire.presentation.packages.sprtzd)(arg0), (com.spire.presentation.packages.spra)(null));
      return;
   }

   public sprxzd(com.spire.presentation.packages.sprtzd arg0, com.spire.presentation.packages.spra arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }
}
