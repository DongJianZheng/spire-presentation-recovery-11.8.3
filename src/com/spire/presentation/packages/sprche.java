package com.spire.presentation.packages;

public class sprche extends sprkra {
   private sprtzd spr_u201D_;
   private sprere spr_u2031_;

   public sprtzd spr_u2509__u21C6_/* $VF was: spr┉⇆ */() {
      return this.spr_u201D_;
   }

   public spra[] spr_u2500__u21C7_/* $VF was: spr─⇇ */() {
      return this.spr_u2031_.spr_u2584__u222B_/* $VF was: spr▄∫ */();
   }

   public sprere spr_u251B__u21C6_/* $VF was: spr┛⇆ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      return new sprpse(sprlre);
   }

   public static com.spire.presentation.packages.sprche spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprche);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprche)(null);
         } else {
            com.spire.presentation.packages.sprche recoveredValue3 = new com.spire.presentation.packages.sprche((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprche)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprche recoveredValue4 = (com.spire.presentation.packages.sprche)(arg0);
         return (com.spire.presentation.packages.sprche)(recoveredValue4);
      }
   }

   


   private sprche(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprtzd recoveredValue1 = (com.spire.presentation.packages.sprtzd)((java.lang.Object)(recoveredValue0));
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.spra recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprere recoveredValue3 = (com.spire.presentation.packages.sprere)((java.lang.Object)(recoveredValue2));
      this.spr_u2031_ = recoveredValue3;
      return;
   }

   public sprche(com.spire.presentation.packages.sprtzd arg0, com.spire.presentation.packages.sprere arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }
}
