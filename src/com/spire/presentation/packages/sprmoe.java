package com.spire.presentation.packages;

public class sprmoe extends sprkra {
   private sprije spr_u201D_;
   private sprmra spr_u2031_;

   public static com.spire.presentation.packages.sprmoe spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprmoe);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprmoe)(null);
         } else {
            com.spire.presentation.packages.sprmoe recoveredValue3 = new com.spire.presentation.packages.sprmoe((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprmoe)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprmoe recoveredValue4 = (com.spire.presentation.packages.sprmoe)(arg0);
         return (com.spire.presentation.packages.sprmoe)(recoveredValue4);
      }
   }

   

   public sprije spr_u3028__u21C6_/* $VF was: spr〨⇆ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      return new sprpse(sprlre);
   }

   public sprmra spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   

   public static sprmoe spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }


   public sprmoe(com.spire.presentation.packages.sprgse arg0, com.spire.presentation.packages.sprmra arg1) {
      com.spire.presentation.packages.sprije recoveredValue2 = new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprsd.spr_u2046_)), (com.spire.presentation.packages.spra)(arg0));
      this((com.spire.presentation.packages.sprije)(recoveredValue2), (com.spire.presentation.packages.sprmra)(arg1));
      return;
   }

   public sprmoe(com.spire.presentation.packages.sprije arg0, com.spire.presentation.packages.sprmra arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }

   private sprmoe(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprije recoveredValue1 = com.spire.presentation.packages.sprije.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.spra recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprmra recoveredValue3 = com.spire.presentation.packages.sprmra.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u2031_ = recoveredValue3;
      return;
   }
}
