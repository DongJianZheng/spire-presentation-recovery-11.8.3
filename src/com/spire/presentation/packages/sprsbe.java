package com.spire.presentation.packages;

public class sprsbe extends sprkra {
   private sprrpe spr_u201D_;
   private sprkae spr_u2031_;

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      return new sprpse(sprlre);
   }

   

   public static com.spire.presentation.packages.sprsbe spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprsbe);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprsbe)(null);
         } else {
            com.spire.presentation.packages.sprsbe recoveredValue3 = new com.spire.presentation.packages.sprsbe((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprsbe)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprsbe recoveredValue4 = (com.spire.presentation.packages.sprsbe)(arg0);
         return (com.spire.presentation.packages.sprsbe)(recoveredValue4);
      }
   }

   public sprrpe spr_u2586__u21AE_/* $VF was: spr▆↮ */() {
      return this.spr_u201D_;
   }

   public sprkae spr_u252D__u21C7_/* $VF was: spr┭⇇ */() {
      return this.spr_u2031_;
   }


   private sprsbe(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprery.spr_u2156__u201C_((java.lang.String)(("oYI\u0018^]\\MHVN]\rKDBH\u0002\r"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      }
      com.spire.presentation.packages.spra recoveredValue11 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprkae recoveredValue12 = com.spire.presentation.packages.sprkae.spr_u2531__u201C_((java.lang.Object)(recoveredValue11));
      this.spr_u2031_ = recoveredValue12;
      com.spire.presentation.packages.spra recoveredValue13 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprrpe recoveredValue14 = (com.spire.presentation.packages.sprrpe)((java.lang.Object)(recoveredValue13));
      this.spr_u201D_ = recoveredValue14;
      return;
   }

   public sprsbe(com.spire.presentation.packages.sprkae arg0, com.spire.presentation.packages.sprrpe arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }
}
