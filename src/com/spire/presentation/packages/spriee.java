package com.spire.presentation.packages;

public class spriee extends sprkra implements spree, spran {
   public spra spr_u00B6_;
   public sprtzd spr_u201C_;

   public spra spr_u322E__u20DE__u21A0_/* $VF was: spr㈮⃞↠ */() {
      return this.spr_u00B6_;
   }

   

   public sprtzd spr_u251F__u21AE_/* $VF was: spr┟↮ */() {
      return this.spr_u201C_;
   }

   public static com.spire.presentation.packages.spriee spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.spriee);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.spriee)(null);
         } else {
            com.spire.presentation.packages.spriee recoveredValue3 = new com.spire.presentation.packages.spriee((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.spriee)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.spriee recoveredValue4 = (com.spire.presentation.packages.spriee)(arg0);
         return (com.spire.presentation.packages.spriee)(recoveredValue4);
      }
   }

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre;
      (sprlre = new sprlre()).spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201C_);
      if (this.spr_u00B6_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u00B6_);
      }

      return new sprpse(sprlre);
   }


   public spriee(com.spire.presentation.packages.sprtzd arg0) {
      super();
      this.spr_u201C_ = arg0;
      this.spr_u00B6_ = null;
      return;
   }

   private spriee(com.spire.presentation.packages.sprbne arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = ((java.util.Enumeration)(recoveredValue0)).nextElement();
      com.spire.presentation.packages.sprtzd recoveredValue3 = com.spire.presentation.packages.sprtzd.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u201C_ = recoveredValue3;
      boolean recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
      if ((recoveredValue4 ? 1 : 0) == 0) {
         return;
      } else {
         java.lang.Object recoveredValue5 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
         com.spire.presentation.packages.spra recoveredValue6 = (com.spire.presentation.packages.spra)((java.lang.Object)(recoveredValue5));
         this.spr_u00B6_ = recoveredValue6;
         return;
      }
   }

   public spriee(com.spire.presentation.packages.sprtzd arg0, com.spire.presentation.packages.spra arg1) {
      super();
      this.spr_u201C_ = arg0;
      this.spr_u00B6_ = arg1;
      return;
   }
}
