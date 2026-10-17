package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprkde extends sprkra {
   public sprooe spr_u203C_;
   public spraoe spr_u201D_;
   public sprooe spr_u2031_;

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      return new sprpse(sprlre);
   }

   public static com.spire.presentation.packages.sprkde spr_u2531__u201C_(java.lang.Object arg0) {
      if (arg0 == null) {
         com.spire.presentation.packages.sprkde recoveredValue0 = (com.spire.presentation.packages.sprkde)((java.lang.Object)(arg0));
         return (com.spire.presentation.packages.sprkde)(recoveredValue0);
      } else {
         boolean recoveredValue1 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprkde);
         if (!((recoveredValue1 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprkde recoveredValue2 = (com.spire.presentation.packages.sprkde)((java.lang.Object)(arg0));
            return (com.spire.presentation.packages.sprkde)(recoveredValue2);
         }
         boolean recoveredValue3 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprbne);
         if (!((recoveredValue3 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprkde recoveredValue6 = new com.spire.presentation.packages.sprkde((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprkde)(recoveredValue6);
         }
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprwry.spr_u2156__u201C_((java.lang.String)(("H/V/R6SaR#W$^5\u001d(SaZ$I\bS2I S\"X"))))));
         throw recoveredValue10;
      }
   }

   public String spr_u2550__u21AE_/* $VF was: spr═↮ */() {
      return this.spr_u201D_.spr_u2327_/* $VF was: spr⌧ */();
   }

   

   public BigInteger spr_u2555__uFE3B_/* $VF was: spr╕︻ */() {
      return this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
   }

   public BigInteger spr_u2159__u00B6_/* $VF was: spr⅙¶ */() {
      return this.spr_u203C_.spr_u2540_/* $VF was: spr╀ */();
   }


   public sprkde(java.lang.String arg0, int arg1, int arg2) {
      super();
      com.spire.presentation.packages.spraoe recoveredValue1 = new com.spire.presentation.packages.spraoe((java.lang.String)(arg0), (boolean)(((1 & 1) != 0)));
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.sprooe recoveredValue4 = new com.spire.presentation.packages.sprooe((long)(((long)(arg1))));
      this.spr_u203C_ = recoveredValue4;
      com.spire.presentation.packages.sprooe recoveredValue7 = new com.spire.presentation.packages.sprooe((long)(((long)(arg2))));
      this.spr_u2031_ = recoveredValue7;
      return;
   }

   private sprkde(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 3)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprnkp.spr_u2156__u201C_((java.lang.String)(("&\r\u0000L\u0017\t\u0015\u0019\u0001\u0002\u0007\tD\u001f\r\u0016\u0001VD"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      }
      java.util.Enumeration recoveredValue11 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue12 = recoveredValue11;
      java.lang.Object recoveredValue13 = ((java.util.Enumeration)(recoveredValue12)).nextElement();
      com.spire.presentation.packages.spraoe recoveredValue14 = com.spire.presentation.packages.spraoe.spr_u2531__u201C_((java.lang.Object)(recoveredValue13));
      this.spr_u201D_ = recoveredValue14;
      java.lang.Object recoveredValue15 = ((java.util.Enumeration)(recoveredValue12)).nextElement();
      com.spire.presentation.packages.sprooe recoveredValue16 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue15));
      this.spr_u203C_ = recoveredValue16;
      java.lang.Object recoveredValue17 = ((java.util.Enumeration)(recoveredValue11)).nextElement();
      com.spire.presentation.packages.sprooe recoveredValue18 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue17));
      this.spr_u2031_ = recoveredValue18;
      return;
   }
}
