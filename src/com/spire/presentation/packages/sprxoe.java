package com.spire.presentation.packages;

public class sprxoe extends sprkra {
   private sprszd spr_u2020_;
   private sprsve spr_u2026_;
   private sprrpe spr_u203C_;
   private sprvme spr_u201D_;
   private sprrpe spr_u2031_;

   public sprszd spr_u2579__u222B_/* $VF was: spr╹∫ */() {
      return this.spr_u2020_;
   }

   public sprrpe spr_u2534__u222B_/* $VF was: spr┴∫ */() {
      return this.spr_u203C_;
   }

   public sprsve spr_u2500__u21C6_/* $VF was: spr─⇆ */() {
      return this.spr_u2026_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlrex;
      sprlre sprlrex__local25_14 = sprlrex = new sprlre();
      sprlrex__local25_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlrex__local25_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2026_);
      sprlrex__local25_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      sprlrex__local25_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      if (this.spr_u2020_ != null) {
         sprlrex__local25_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2020_);
      }

      return new sprpse(sprlrex__local25_14);
   }

   public sprrpe spr_u2122__u222B_/* $VF was: spr™∫ */() {
      return this.spr_u2031_;
   }

   public sprvme spr_u2591__u201D_/* $VF was: spr░” */() {
      return this.spr_u201D_;
   }

   public static com.spire.presentation.packages.sprxoe spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprxoe);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprxoe)(null);
         } else {
            com.spire.presentation.packages.sprxoe recoveredValue3 = new com.spire.presentation.packages.sprxoe((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprxoe)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprxoe recoveredValue4 = (com.spire.presentation.packages.sprxoe)(arg0);
         return (com.spire.presentation.packages.sprxoe)(recoveredValue4);
      }
   }


   private sprxoe(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprvme recoveredValue1 = com.spire.presentation.packages.sprvme.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.spra recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprsve recoveredValue3 = com.spire.presentation.packages.sprsve.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u2026_ = recoveredValue3;
      com.spire.presentation.packages.spra recoveredValue4 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(2));
      com.spire.presentation.packages.sprrpe recoveredValue5 = com.spire.presentation.packages.sprrpe.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
      this.spr_u2031_ = recoveredValue5;
      com.spire.presentation.packages.spra recoveredValue6 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(3));
      com.spire.presentation.packages.sprrpe recoveredValue7 = com.spire.presentation.packages.sprrpe.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
      this.spr_u203C_ = recoveredValue7;
      int recoveredValue8 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue8 <= 4) {
         return;
      } else {
         com.spire.presentation.packages.spra recoveredValue9 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(4));
         com.spire.presentation.packages.sprszd recoveredValue10 = com.spire.presentation.packages.sprszd.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
         this.spr_u2020_ = recoveredValue10;
         return;
      }
   }
}
