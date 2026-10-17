package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprzde extends sprkra {
   public sprooe spr_u203C_;
   public sprooe spr_u201D_;
   public sprooe spr_u2031_;

   public BigInteger spr_u2523__u2046_/* $VF was: spr┣⁆ */() {
      return this.spr_u2031_.spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
   }

   public static com.spire.presentation.packages.sprzde spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprzde);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprzde)(null);
         } else {
            com.spire.presentation.packages.sprzde recoveredValue3 = new com.spire.presentation.packages.sprzde((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprzde)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprzde recoveredValue4 = (com.spire.presentation.packages.sprzde)(arg0);
         return (com.spire.presentation.packages.sprzde)(recoveredValue4);
      }
   }

   public BigInteger spr_u2584__u2020_/* $VF was: spr▄† */() {
      return this.spr_u201D_.spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
   }

   public BigInteger spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return this.spr_u203C_.spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      return new sprpse(sprlre);
   }

   public static sprzde spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   


   private sprzde(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 3)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprrgda.spr_u2156__u201C_((java.lang.String)(("\u0007j!+6n4~ e&nex,q 1e"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      }
      java.util.Enumeration recoveredValue11 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue12 = recoveredValue11;
      java.lang.Object recoveredValue13 = ((java.util.Enumeration)(recoveredValue12)).nextElement();
      com.spire.presentation.packages.sprooe recoveredValue14 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue13));
      this.spr_u2031_ = recoveredValue14;
      java.lang.Object recoveredValue15 = ((java.util.Enumeration)(recoveredValue12)).nextElement();
      com.spire.presentation.packages.sprooe recoveredValue16 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue15));
      this.spr_u203C_ = recoveredValue16;
      java.lang.Object recoveredValue17 = ((java.util.Enumeration)(recoveredValue11)).nextElement();
      com.spire.presentation.packages.sprooe recoveredValue18 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue17));
      this.spr_u201D_ = recoveredValue18;
      return;
   }

   public sprzde(java.math.BigInteger arg0, java.math.BigInteger arg1, java.math.BigInteger arg2) {
      super();
      com.spire.presentation.packages.sprooe recoveredValue1 = new com.spire.presentation.packages.sprooe((java.math.BigInteger)(arg0));
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.sprooe recoveredValue3 = new com.spire.presentation.packages.sprooe((java.math.BigInteger)(arg1));
      this.spr_u203C_ = recoveredValue3;
      com.spire.presentation.packages.sprooe recoveredValue5 = new com.spire.presentation.packages.sprooe((java.math.BigInteger)(arg2));
      this.spr_u201D_ = recoveredValue5;
      return;
   }
}
