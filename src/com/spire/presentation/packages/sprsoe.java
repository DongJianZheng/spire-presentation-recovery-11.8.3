package com.spire.presentation.packages;

public class sprsoe extends sprkra {
   private sprupe spr_u201D_;
   private sprszd spr_u2031_;

   /** @deprecated */
   

   public sprupe spr_u2553__u222B_/* $VF was: spr╓∫ */() {
      return this.spr_u201D_;
   }

   

   public sprszd spr_u215F__u21C6_/* $VF was: spr⅟⇆ */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.sprsoe spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprsoe);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprsoe)(null);
         } else {
            com.spire.presentation.packages.sprsoe recoveredValue3 = new com.spire.presentation.packages.sprsoe((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprsoe)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprsoe recoveredValue4 = (com.spire.presentation.packages.sprsoe)(arg0);
         return (com.spire.presentation.packages.sprsoe)(recoveredValue4);
      }
   }

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre;
      (sprlre = new sprlre()).spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      if (this.spr_u2031_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      }

      return new sprpse(sprlre);
   }


   public sprsoe(com.spire.presentation.packages.sprupe arg0, com.spire.presentation.packages.sprude arg1) {
      super();
      this.spr_u201D_ = arg0;
      com.spire.presentation.packages.sprvva recoveredValue0 = ((com.spire.presentation.packages.sprude)(arg1)).spr_u201C_();
      com.spire.presentation.packages.sprszd recoveredValue1 = com.spire.presentation.packages.sprszd.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u2031_ = recoveredValue1;
      return;
   }

   public sprsoe(com.spire.presentation.packages.sprupe arg0, com.spire.presentation.packages.sprszd arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }

   private sprsoe(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprupe recoveredValue1 = com.spire.presentation.packages.sprupe.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u201D_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue2 <= 1) {
         return;
      } else {
         com.spire.presentation.packages.spra recoveredValue3 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sprszd recoveredValue4 = com.spire.presentation.packages.sprszd.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
         this.spr_u2031_ = recoveredValue4;
         return;
      }
   }

   public sprsoe(com.spire.presentation.packages.sprupe arg0) {
      super();
      this.spr_u201D_ = arg0;
      return;
   }
}
