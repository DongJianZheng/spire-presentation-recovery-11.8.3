package com.spire.presentation.packages;

public class sprgfe extends sprkra {
   private sprtzd spr_u201D_;
   private sprbne spr_u2031_;

   public sprtzd spr_u2449__u21C6_/* $VF was: spr⑉⇆ */() {
      return this.spr_u201D_;
   }

   public static com.spire.presentation.packages.sprgfe spr_u2531__u201C_(java.lang.Object arg0) {
      if (arg0 == null) {
         com.spire.presentation.packages.sprgfe recoveredValue0 = (com.spire.presentation.packages.sprgfe)(arg0);
         return (com.spire.presentation.packages.sprgfe)(recoveredValue0);
      } else {
         boolean recoveredValue1 = (arg0 instanceof com.spire.presentation.packages.sprgfe);
         if ((recoveredValue1 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprgfe recoveredValue4 = new com.spire.presentation.packages.sprgfe((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprgfe)(recoveredValue4);
         } else {
            com.spire.presentation.packages.sprgfe recoveredValue5 = (com.spire.presentation.packages.sprgfe)(arg0);
            return (com.spire.presentation.packages.sprgfe)(recoveredValue5);
         }
      }
   }

   public sprbne spr_u2522__u21C7_/* $VF was: spr┢⇇ */() {
      return this.spr_u2031_;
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


   private sprgfe(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprtzd recoveredValue1 = (com.spire.presentation.packages.sprtzd)((java.lang.Object)(recoveredValue0));
      this.spr_u201D_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue2 <= 1) {
         return;
      } else {
         com.spire.presentation.packages.spra recoveredValue3 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sprbne recoveredValue4 = (com.spire.presentation.packages.sprbne)((java.lang.Object)(recoveredValue3));
         this.spr_u2031_ = recoveredValue4;
         return;
      }
   }

   public sprgfe(com.spire.presentation.packages.sprtzd arg0) {
      super();
      this.spr_u201D_ = arg0;
      return;
   }

   public sprgfe(com.spire.presentation.packages.sprtzd arg0, com.spire.presentation.packages.sprbne arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }
}
