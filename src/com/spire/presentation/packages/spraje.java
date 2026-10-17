package com.spire.presentation.packages;

public class spraje extends sprkra {
   private sprere spr_u203C_;
   private sprtzd spr_u201D_;
   private spra spr_u2031_;

   public static com.spire.presentation.packages.spraje spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.spraje);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.spraje)(null);
         } else {
            com.spire.presentation.packages.spraje recoveredValue3 = new com.spire.presentation.packages.spraje((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.spraje)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.spraje recoveredValue4 = (com.spire.presentation.packages.spraje)(arg0);
         return (com.spire.presentation.packages.spraje)(recoveredValue4);
      }
   }

   public spra spr_u252C__u203B_/* $VF was: spr┬※ */() {
      return this.spr_u2031_;
   }

   

   public sprtzd spr_u258C__u21C7_/* $VF was: spr▌⇇ */() {
      return this.spr_u201D_;
   }

   

   public sprere spr_u224B__u21C6_/* $VF was: spr≋⇆ */() {
      return this.spr_u203C_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlrex;
      sprlre sprlrex__local43_14 = sprlrex = new sprlre();
      sprlrex__local43_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlrex__local43_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprkre(true, 0, this.spr_u2031_));
      if (this.spr_u203C_ != null) {
         sprlrex__local43_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      }

      return new sprhle(sprlrex__local43_14);
   }


   public spraje(com.spire.presentation.packages.sprtzd arg0, com.spire.presentation.packages.spra arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      this.spr_u203C_ = null;
      return;
   }

   private spraje(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprtzd recoveredValue1 = (com.spire.presentation.packages.sprtzd)((java.lang.Object)(recoveredValue0));
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.spra recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.spryte recoveredValue3 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue2));
      com.spire.presentation.packages.sprvva recoveredValue4 = ((com.spire.presentation.packages.spryte)(recoveredValue3)).spr_u2514__u2022_();
      this.spr_u2031_ = recoveredValue4;
      int recoveredValue5 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue5 != 3) {
         return;
      } else {
         com.spire.presentation.packages.spra recoveredValue6 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(2));
         com.spire.presentation.packages.sprere recoveredValue7 = (com.spire.presentation.packages.sprere)((java.lang.Object)(recoveredValue6));
         this.spr_u203C_ = recoveredValue7;
         return;
      }
   }

   public spraje(com.spire.presentation.packages.sprtzd arg0, com.spire.presentation.packages.spra arg1, com.spire.presentation.packages.sprere arg2) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      this.spr_u203C_ = arg2;
      return;
   }
}
