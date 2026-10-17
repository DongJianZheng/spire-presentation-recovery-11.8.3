package com.spire.presentation.packages;

public class sprsme extends sprkra {
   private sprtzd spr_u203C_;
   private sprtzd spr_u201D_;
   private sprtzd spr_u2031_;

   public static sprsme spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   public sprtzd spr_u2153__u21C6_/* $VF was: spr⅓⇆ */() {
      return this.spr_u201D_;
   }

   public sprtzd spr_u2444__u222B_/* $VF was: spr⑄∫ */() {
      return this.spr_u203C_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlrex;
      sprlre sprlrex__local23_14 = sprlrex = new sprlre();
      sprlrex__local23_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      sprlrex__local23_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      if (this.spr_u201D_ != null) {
         sprlrex__local23_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      }

      return new sprpse(sprlrex__local23_14);
   }

      public sprsme(com.spire.presentation.packages.sprtzd arg0, com.spire.presentation.packages.sprtzd arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u203C_ = arg1;
      this.spr_u201D_ = null;
      return;
   }


      public sprsme(com.spire.presentation.packages.sprtzd arg0, com.spire.presentation.packages.sprtzd arg1, com.spire.presentation.packages.sprtzd arg2) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u203C_ = arg1;
      this.spr_u201D_ = arg2;
      return;
   }


   public static sprsme spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprsme) {
         return (sprsme)object;
      } else {
         return object != null ? new sprsme(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   /** @deprecated */
      public sprsme(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprtzd recoveredValue1 = (com.spire.presentation.packages.sprtzd)((java.lang.Object)(recoveredValue0));
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.spra recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprtzd recoveredValue3 = (com.spire.presentation.packages.sprtzd)((java.lang.Object)(recoveredValue2));
      this.spr_u203C_ = recoveredValue3;
      int recoveredValue4 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue4 <= 2) {
         return;
      } else {
         com.spire.presentation.packages.spra recoveredValue5 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(2));
         com.spire.presentation.packages.sprtzd recoveredValue6 = (com.spire.presentation.packages.sprtzd)((java.lang.Object)(recoveredValue5));
         this.spr_u201D_ = recoveredValue6;
         return;
      }
   }


   public sprtzd spr_u25D1__u222B_/* $VF was: spr◑∫ */() {
      return this.spr_u2031_;
   }
}
