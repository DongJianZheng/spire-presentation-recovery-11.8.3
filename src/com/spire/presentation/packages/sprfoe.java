package com.spire.presentation.packages;

public class sprfoe extends sprkra {
   private spra spr_u201D_;
   private sprtzd spr_u2031_;

   public sprtzd spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u2031_;
   }

   

   public spra spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      return new sprpse(sprlre);
   }

   public static com.spire.presentation.packages.sprfoe spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprfoe);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprfoe)(null);
         } else {
            com.spire.presentation.packages.sprfoe recoveredValue3 = new com.spire.presentation.packages.sprfoe((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprfoe)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprfoe recoveredValue4 = (com.spire.presentation.packages.sprfoe)(arg0);
         return (com.spire.presentation.packages.sprfoe)(recoveredValue4);
      }
   }


   public sprfoe(java.lang.String arg0, com.spire.presentation.packages.spra arg1) {
      com.spire.presentation.packages.sprtzd recoveredValue1 = new com.spire.presentation.packages.sprtzd((java.lang.String)(arg0));
      this((com.spire.presentation.packages.sprtzd)(recoveredValue1), (com.spire.presentation.packages.spra)(arg1));
      return;
   }

   public sprfoe(com.spire.presentation.packages.sprtzd arg0, com.spire.presentation.packages.spra arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }

   private sprfoe(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprtzd recoveredValue1 = (com.spire.presentation.packages.sprtzd)((java.lang.Object)(recoveredValue0));
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.spra recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
      this.spr_u201D_ = recoveredValue2;
      return;
   }
}
