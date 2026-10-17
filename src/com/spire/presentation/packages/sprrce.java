package com.spire.presentation.packages;

public class sprrce extends sprkra {
   private sprtzd spr_u201D_;
   private spra spr_u2031_;

   public spra spr_u201D__u21C6_/* $VF was: spr”⇆ */() {
      return this.spr_u2031_;
   }

   

   public static com.spire.presentation.packages.sprrce spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprrce);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprrce)(null);
         } else {
            com.spire.presentation.packages.sprrce recoveredValue3 = new com.spire.presentation.packages.sprrce((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprrce)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprrce recoveredValue4 = (com.spire.presentation.packages.sprrce)(arg0);
         return (com.spire.presentation.packages.sprrce)(recoveredValue4);
      }
   }

   public sprtzd spr_u2502__u21C7_/* $VF was: spr│⇇ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      return new sprpse(sprlre);
   }


   private sprrce(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprdty.spr_u2156__u201C_((java.lang.String)(("*r\f3\u001bv\u0019f\r}\u000bvH`\u0001i\r)H"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      }
      com.spire.presentation.packages.spra recoveredValue11 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprtzd recoveredValue12 = (com.spire.presentation.packages.sprtzd)((java.lang.Object)(recoveredValue11));
      this.spr_u201D_ = recoveredValue12;
      try {
         com.spire.presentation.packages.spra recoveredValue13 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sprvva recoveredValue14 = ((com.spire.presentation.packages.spra)(recoveredValue13)).spr_u201C_();
         java.lang.String recoveredValue15 = "DER";
         byte[] recoveredValue16 = ((com.spire.presentation.packages.sprvva)(recoveredValue14)).spr_u2339__u201C_((java.lang.String)(recoveredValue15));
         com.spire.presentation.packages.sprvva recoveredValue17 = com.spire.presentation.packages.sprvva.spr_u25D1__u2019_((byte[])(recoveredValue16));
         this.spr_u2031_ = recoveredValue17;
         return;
      } catch (java.io.IOException recoveredValue18) {
         java.lang.IllegalStateException recoveredValue20 = new java.lang.IllegalStateException();
         throw recoveredValue20;
      }
   }

   public sprrce(com.spire.presentation.packages.sprtzd arg0, com.spire.presentation.packages.spra arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }
}
