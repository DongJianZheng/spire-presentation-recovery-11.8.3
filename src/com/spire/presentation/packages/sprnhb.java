package com.spire.presentation.packages;

public class sprnhb extends sprkra {
   private int spr_u2026_;
   private int spr_u203C_;
   private sprtzd spr_u201D_;
   private byte[] spr_u2031_;

   public sprjta spr_u2584__u2020_/* $VF was: spr▄† */() {
      return new sprjta(this.spr_u2031_);
   }

   public sprtzd spr_u203C__u201C_/* $VF was: spr‼“ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlrex;
      sprlre sprlrex__local20_14 = sprlrex = new sprlre();
      sprlrex__local20_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlrex__local20_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprooe(this.spr_u203C_));
      sprlrex__local20_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprooe(this.spr_u2026_));
      sprlrex__local20_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprlqe(this.spr_u2031_));
      return new sprpse(sprlrex__local20_14);
   }

   public static com.spire.presentation.packages.sprnhb spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprnhb);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprnhb)(null);
         } else {
            com.spire.presentation.packages.sprnhb recoveredValue3 = new com.spire.presentation.packages.sprnhb((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprnhb)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprnhb recoveredValue4 = (com.spire.presentation.packages.sprnhb)(arg0);
         return (com.spire.presentation.packages.sprnhb)(recoveredValue4);
      }
   }

   

   public int spr_u2449__u2046_/* $VF was: spr⑉⁆ */() {
      return this.spr_u2026_;
   }

   public int spr_u2444__u00AC_/* $VF was: spr⑄¬ */() {
      return this.spr_u203C_;
   }


   private sprnhb(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprtzd recoveredValue1 = (com.spire.presentation.packages.sprtzd)((java.lang.Object)(recoveredValue0));
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.spra recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprooe recoveredValue3 = (com.spire.presentation.packages.sprooe)((java.lang.Object)(recoveredValue2));
      java.math.BigInteger recoveredValue4 = ((com.spire.presentation.packages.sprooe)(recoveredValue3)).spr_u2540_();
      java.math.BigInteger recoveredValue5 = recoveredValue4;
      int recoveredValue6 = ((java.math.BigInteger)(recoveredValue5)).intValue();
      this.spr_u203C_ = recoveredValue6;
      com.spire.presentation.packages.spra recoveredValue7 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(2));
      com.spire.presentation.packages.sprooe recoveredValue8 = (com.spire.presentation.packages.sprooe)((java.lang.Object)(recoveredValue7));
      java.math.BigInteger recoveredValue9 = ((com.spire.presentation.packages.sprooe)(recoveredValue8)).spr_u2540_();
      java.math.BigInteger recoveredValue10 = recoveredValue9;
      int recoveredValue11 = ((java.math.BigInteger)(recoveredValue10)).intValue();
      this.spr_u2026_ = recoveredValue11;
      com.spire.presentation.packages.spra recoveredValue12 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(3));
      com.spire.presentation.packages.sprxue recoveredValue13 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue12));
      byte[] recoveredValue14 = ((com.spire.presentation.packages.sprxue)(recoveredValue13)).spr_u222D__u21C6_();
      this.spr_u2031_ = recoveredValue14;
      return;
   }

   public sprnhb(com.spire.presentation.packages.sprtzd arg0, int arg1, int arg2, com.spire.presentation.packages.sprjta arg3) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u203C_ = arg1;
      this.spr_u2026_ = arg2;
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprjta)(arg3)).spr_u2018_();
      this.spr_u2031_ = recoveredValue0;
      return;
   }
}
