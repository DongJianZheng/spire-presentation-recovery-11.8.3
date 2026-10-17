package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprfae extends sprkra {
   private BigInteger spr_u201D_;
   private BigInteger spr_u2031_;

   public BigInteger spr_u2157__uFE34_/* $VF was: spr⅗︴ */() {
      return this.spr_u201D_;
   }

   public static sprfae spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   public BigInteger spr_u2542__uFE3B_/* $VF was: spr╂︻ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprooe(this.spr_u2542__uFE3B_/* $VF was: spr╂︻ */()));
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprooe(this.spr_u2157__uFE34_/* $VF was: spr⅗︴ */()));
      return new sprpse(sprlre);
   }

   

   public static com.spire.presentation.packages.sprfae spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprfae);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprfae)(null);
         } else {
            com.spire.presentation.packages.sprfae recoveredValue3 = new com.spire.presentation.packages.sprfae((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprfae)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprfae recoveredValue4 = (com.spire.presentation.packages.sprfae)(arg0);
         return (com.spire.presentation.packages.sprfae)(recoveredValue4);
      }
   }


   public sprfae(java.math.BigInteger arg0, java.math.BigInteger arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }

   private sprfae(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprrzz.spr_u2156__u201C_((java.lang.String)(("\u0000G&\u00061C3S'H!CbU+\\'\u001cb"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      }
      java.util.Enumeration recoveredValue11 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue12 = recoveredValue11;
      java.lang.Object recoveredValue13 = ((java.util.Enumeration)(recoveredValue12)).nextElement();
      com.spire.presentation.packages.sprooe recoveredValue14 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue13));
      java.math.BigInteger recoveredValue15 = ((com.spire.presentation.packages.sprooe)(recoveredValue14)).spr_u322C__u20DD__u21C6_();
      this.spr_u2031_ = recoveredValue15;
      java.lang.Object recoveredValue16 = ((java.util.Enumeration)(recoveredValue11)).nextElement();
      com.spire.presentation.packages.sprooe recoveredValue17 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue16));
      java.math.BigInteger recoveredValue18 = ((com.spire.presentation.packages.sprooe)(recoveredValue17)).spr_u322C__u20DD__u21C6_();
      this.spr_u201D_ = recoveredValue18;
      return;
   }
}
