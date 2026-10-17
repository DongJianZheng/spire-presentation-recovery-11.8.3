package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprsve extends sprkra {
   private sprmee spr_u201D_;
   private sprooe spr_u2031_;

   public sprooe spr_u00AC_/* $VF was: spr¬ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      return new sprpse(sprlre);
   }

   

   public sprmee spr_u2022_/* $VF was: spr• */() {
      return this.spr_u201D_;
   }

   public static com.spire.presentation.packages.sprsve spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprsve);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprsve)(null);
         } else {
            com.spire.presentation.packages.sprsve recoveredValue3 = new com.spire.presentation.packages.sprsve((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprsve)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprsve recoveredValue4 = (com.spire.presentation.packages.sprsve)(arg0);
         return (com.spire.presentation.packages.sprsve)(recoveredValue4);
      }
   }

   public static sprsve spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   


   public sprsve(com.spire.presentation.packages.sprmee arg0, com.spire.presentation.packages.sprooe arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }

   private sprsve(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprmee recoveredValue1 = com.spire.presentation.packages.sprmee.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.spra recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprooe recoveredValue3 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u2031_ = recoveredValue3;
      return;
   }

   public sprsve(com.spire.presentation.packages.sprmee arg0, java.math.BigInteger arg1) {
      com.spire.presentation.packages.sprooe recoveredValue1 = new com.spire.presentation.packages.sprooe((java.math.BigInteger)(arg1));
      this((com.spire.presentation.packages.sprmee)(arg0), (com.spire.presentation.packages.sprooe)(recoveredValue1));
      return;
   }
}
