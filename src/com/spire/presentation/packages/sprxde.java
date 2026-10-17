package com.spire.presentation.packages;

public class sprxde extends sprkra {
   private sprtzd spr_u201D_;
   private sprere spr_u2031_;

   public sprtzd spr_u2509__u21C6_/* $VF was: spr┉⇆ */() {
      return new sprtzd(this.spr_u201D_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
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

   public static com.spire.presentation.packages.sprxde spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprxde);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprxde)(null);
         } else {
            com.spire.presentation.packages.sprxde recoveredValue3 = new com.spire.presentation.packages.sprxde((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprxde)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprxde recoveredValue4 = (com.spire.presentation.packages.sprxde)(arg0);
         return (com.spire.presentation.packages.sprxde)(recoveredValue4);
      }
   }

   

   public spra[] spr_u2500__u21C7_/* $VF was: spr─⇇ */() {
      return this.spr_u2031_.spr_u2584__u222B_/* $VF was: spr▄∫ */();
   }


   private sprxde(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprcmp.spr_u2156__u201C_((java.lang.String)(("D7bvu3w#c8e3&%o,cl&"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      }
      com.spire.presentation.packages.spra recoveredValue11 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprtzd recoveredValue12 = com.spire.presentation.packages.sprtzd.spr_u2531__u201C_((java.lang.Object)(recoveredValue11));
      this.spr_u201D_ = recoveredValue12;
      com.spire.presentation.packages.spra recoveredValue13 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprere recoveredValue14 = com.spire.presentation.packages.sprere.spr_u2531__u201C_((java.lang.Object)(recoveredValue13));
      this.spr_u2031_ = recoveredValue14;
      return;
   }

   public sprxde(com.spire.presentation.packages.sprtzd arg0, com.spire.presentation.packages.sprere arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }
}
