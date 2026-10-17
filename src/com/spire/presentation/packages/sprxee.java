package com.spire.presentation.packages;

public class sprxee extends sprkra {
   private sprtzd spr_u201D_;
   private spra spr_u2031_;

   public sprtzd spr_u233A__u21C6_/* $VF was: spr⌺⇆ */() {
      return this.spr_u201D_;
   }

   public static com.spire.presentation.packages.sprxee spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprxee);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprxee)(null);
         } else {
            com.spire.presentation.packages.sprxee recoveredValue3 = new com.spire.presentation.packages.sprxee((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprxee)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprxee recoveredValue4 = (com.spire.presentation.packages.sprxee)(arg0);
         return (com.spire.presentation.packages.sprxee)(recoveredValue4);
      }
   }

   

   public spra spr_u21C7__u21C6_/* $VF was: spr⇇⇆ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      return new sprpse(sprlre);
   }


   private sprxee(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprypk.spr_u2156__u201C_((java.lang.String)(("N\rhL\u007f\t}\u0019i\u0002o\t,\u001fe\u0016iV,"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      }
      com.spire.presentation.packages.sprtzd recoveredValue15 = new com.spire.presentation.packages.sprtzd((java.lang.String)((((com.spire.presentation.packages.sprtzd)(((com.spire.presentation.packages.sprtzd)((java.lang.Object)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0)))))))).spr_u2539__u2018_())));
      this.spr_u201D_ = recoveredValue15;
      try {
         com.spire.presentation.packages.spra recoveredValue16 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sprvva recoveredValue17 = ((com.spire.presentation.packages.spra)(recoveredValue16)).spr_u201C_();
         java.lang.String recoveredValue18 = "DER";
         byte[] recoveredValue19 = ((com.spire.presentation.packages.sprvva)(recoveredValue17)).spr_u2339__u201C_((java.lang.String)(recoveredValue18));
         com.spire.presentation.packages.sprvva recoveredValue20 = com.spire.presentation.packages.sprvva.spr_u25D1__u2019_((byte[])(recoveredValue19));
         this.spr_u2031_ = recoveredValue20;
         return;
      } catch (java.io.IOException recoveredValue21) {
         java.lang.IllegalStateException recoveredValue23 = new java.lang.IllegalStateException();
         throw recoveredValue23;
      }
   }

   public sprxee(com.spire.presentation.packages.sprtzd arg0, com.spire.presentation.packages.spra arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }
}
