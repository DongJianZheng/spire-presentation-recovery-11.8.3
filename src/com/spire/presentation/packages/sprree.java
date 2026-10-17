package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprree extends sprkra {
   private sprvje spr_u203C_;
   private sprooe spr_u201D_;
   private sprooe spr_u2031_;

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      return new sprpse(sprlre);
   }

   public BigInteger spr_u2159__u00B6_/* $VF was: spr⅙¶ */() {
      return this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
   }

   public static com.spire.presentation.packages.sprree spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprree);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprree)(null);
         } else {
            com.spire.presentation.packages.sprree recoveredValue3 = new com.spire.presentation.packages.sprree((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprree)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprree recoveredValue4 = (com.spire.presentation.packages.sprree)(arg0);
         return (com.spire.presentation.packages.sprree)(recoveredValue4);
      }
   }

   public sprvje spr_u2550__u21AE_/* $VF was: spr═↮ */() {
      return this.spr_u203C_;
   }

   public BigInteger spr_u2555__uFE3B_/* $VF was: spr╕︻ */() {
      return this.spr_u201D_.spr_u2540_/* $VF was: spr╀ */();
   }

   


   private sprree(com.spire.presentation.packages.sprbne arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = ((java.util.Enumeration)(recoveredValue0)).nextElement();
      com.spire.presentation.packages.sprvje recoveredValue3 = com.spire.presentation.packages.sprvje.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u203C_ = recoveredValue3;
      java.lang.Object recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
      com.spire.presentation.packages.sprooe recoveredValue5 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
      this.spr_u2031_ = recoveredValue5;
      java.lang.Object recoveredValue6 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
      com.spire.presentation.packages.sprooe recoveredValue7 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
      this.spr_u201D_ = recoveredValue7;
      return;
   }

   public sprree(com.spire.presentation.packages.sprvje arg0, int arg1, int arg2) {
      super();
      this.spr_u203C_ = arg0;
      com.spire.presentation.packages.sprooe recoveredValue2 = new com.spire.presentation.packages.sprooe((long)(((long)(arg1))));
      this.spr_u2031_ = recoveredValue2;
      com.spire.presentation.packages.sprooe recoveredValue5 = new com.spire.presentation.packages.sprooe((long)(((long)(arg2))));
      this.spr_u201D_ = recoveredValue5;
      return;
   }
}
