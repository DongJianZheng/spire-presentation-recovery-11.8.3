package com.spire.presentation.packages;

public class spriae extends sprkra {
   private sprtzd spr_u201D_;
   private sprbne spr_u2031_;

   public static com.spire.presentation.packages.spriae spr_u2531__u201C_(java.lang.Object arg0) {
      if (arg0 == null) {
         com.spire.presentation.packages.spriae recoveredValue0 = (com.spire.presentation.packages.spriae)(arg0);
         return (com.spire.presentation.packages.spriae)(recoveredValue0);
      } else {
         boolean recoveredValue1 = (arg0 instanceof com.spire.presentation.packages.spriae);
         if ((recoveredValue1 ? 1 : 0) == 0) {
            com.spire.presentation.packages.spriae recoveredValue4 = new com.spire.presentation.packages.spriae((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.spriae)(recoveredValue4);
         } else {
            com.spire.presentation.packages.spriae recoveredValue5 = (com.spire.presentation.packages.spriae)(arg0);
            return (com.spire.presentation.packages.spriae)(recoveredValue5);
         }
      }
   }

   

   public sprbne spr_u2527__u21AE_/* $VF was: spr┧↮ */() {
      return this.spr_u2031_;
   }

   public sprtzd spr_u222B__u21C7_/* $VF was: spr∫⇇ */() {
      return this.spr_u201D_;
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


   public spriae(com.spire.presentation.packages.sprtzd arg0, com.spire.presentation.packages.sprbne arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }

   private spriae(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue0 < 1) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjgka.spr_u2156__u201C_((java.lang.String)(("\u0001\u0003'B0\u00072\u0017&\f \u0007c\u0011*\u0018&Xc"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      } else {
         int recoveredValue11 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
         if (!(recoveredValue11 <= 2)) {
            java.lang.IllegalArgumentException recoveredValue21 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjgka.spr_u2156__u201C_((java.lang.String)(("\u0001\u0003'B0\u00072\u0017&\f \u0007c\u0011*\u0018&Xc"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
            throw recoveredValue21;
         }
         com.spire.presentation.packages.spra recoveredValue22 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sprtzd recoveredValue23 = com.spire.presentation.packages.sprtzd.spr_u2531__u201C_((java.lang.Object)(recoveredValue22));
         this.spr_u201D_ = recoveredValue23;
         int recoveredValue24 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
         if (recoveredValue24 <= 1) {
            return;
         } else {
            com.spire.presentation.packages.spra recoveredValue25 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
            com.spire.presentation.packages.sprbne recoveredValue26 = com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(recoveredValue25));
            this.spr_u2031_ = recoveredValue26;
            return;
         }
      }
   }

   public spriae(com.spire.presentation.packages.sprtzd arg0) {
      super();
      this.spr_u201D_ = arg0;
      return;
   }
}
