package com.spire.presentation.packages;

public class sproce extends sprkra implements sprm {
   private spra spr_u2247_;
   private sprtzd spr_u222D_;
   private boolean spr_u2031_ ;

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre;
      (sprlre = new sprlre()).spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u222D_);
      if (this.spr_u2247_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprdpe(true, 0, this.spr_u2247_));
      }

      return this.spr_u2031_ ? new sprjve(sprlre) : new sprhle(sprlre);
   }

   public sprtzd spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() {
      return this.spr_u222D_;
   }

   public static com.spire.presentation.packages.sproce spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sproce);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sproce)(null);
         } else {
            com.spire.presentation.packages.sproce recoveredValue3 = new com.spire.presentation.packages.sproce((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sproce)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sproce recoveredValue4 = (com.spire.presentation.packages.sproce)(arg0);
         return (com.spire.presentation.packages.sproce)(recoveredValue4);
      }
   }

   

   public spra spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */() {
      return this.spr_u2247_;
   }


   private sproce(com.spire.presentation.packages.sprbne arg0) {
      super();
      this.spr_u2031_ = ((1 & 1) != 0);
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = ((java.util.Enumeration)(recoveredValue0)).nextElement();
      com.spire.presentation.packages.sprtzd recoveredValue3 = (com.spire.presentation.packages.sprtzd)((java.lang.Object)(recoveredValue2));
      this.spr_u222D_ = recoveredValue3;
      boolean recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
      if ((recoveredValue4 ? 1 : 0) == 0) {
         boolean recoveredValue5 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprjve);
         this.spr_u2031_ = recoveredValue5;
         return;
      } else {
         java.lang.Object recoveredValue6 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
         com.spire.presentation.packages.spryte recoveredValue7 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue6));
         com.spire.presentation.packages.sprvva recoveredValue8 = ((com.spire.presentation.packages.spryte)(recoveredValue7)).spr_u2514__u2022_();
         this.spr_u2247_ = recoveredValue8;
         boolean recoveredValue9 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprjve);
         this.spr_u2031_ = recoveredValue9;
         return;
      }
   }

   public sproce(com.spire.presentation.packages.sprtzd arg0, com.spire.presentation.packages.spra arg1) {
      super();
      this.spr_u2031_ = ((1 & 1) != 0);
      this.spr_u222D_ = arg0;
      this.spr_u2247_ = arg1;
      return;
   }
}
