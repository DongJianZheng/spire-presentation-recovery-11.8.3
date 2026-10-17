package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprmbe extends sprkra {
   public sprooe spr_u203C_;
   public sprooe spr_u201D_;
   public sprooe spr_u2031_;

   

   public BigInteger spr_u2523__u2046_/* $VF was: spr┣⁆ */() {
      return this.spr_u201D_.spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlrex;
      sprlre sprlrex__local27_14 = sprlrex = new sprlre();
      sprlrex__local27_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlrex__local27_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      if (this.spr_u2535__uFE3C_/* $VF was: spr┵︼ */() != null) {
         sprlrex__local27_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      }

      return new sprpse(sprlrex__local27_14);
   }

   public BigInteger spr_u2584__u2020_/* $VF was: spr▄† */() {
      return this.spr_u203C_.spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
   }

   public BigInteger spr_u2535__uFE3C_/* $VF was: spr┵︼ */() {
      return this.spr_u2031_ == null ? null : this.spr_u2031_.spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
   }

   public static com.spire.presentation.packages.sprmbe spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprmbe);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprmbe)(null);
         } else {
            com.spire.presentation.packages.sprmbe recoveredValue3 = new com.spire.presentation.packages.sprmbe((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprmbe)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprmbe recoveredValue4 = (com.spire.presentation.packages.sprmbe)(arg0);
         return (com.spire.presentation.packages.sprmbe)(recoveredValue4);
      }
   }


   public sprmbe(java.math.BigInteger arg0, java.math.BigInteger arg1, int arg2) {
      super();
      com.spire.presentation.packages.sprooe recoveredValue1 = new com.spire.presentation.packages.sprooe((java.math.BigInteger)(arg0));
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.sprooe recoveredValue3 = new com.spire.presentation.packages.sprooe((java.math.BigInteger)(arg1));
      this.spr_u203C_ = recoveredValue3;
      if (arg2 == 0) {
         this.spr_u2031_ = null;
         return;
      } else {
         com.spire.presentation.packages.sprooe recoveredValue6 = new com.spire.presentation.packages.sprooe((long)(((long)(arg2))));
         this.spr_u2031_ = recoveredValue6;
         return;
      }
   }

   private sprmbe(com.spire.presentation.packages.sprbne arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = ((java.util.Enumeration)(recoveredValue0)).nextElement();
      com.spire.presentation.packages.sprooe recoveredValue3 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u201D_ = recoveredValue3;
      java.lang.Object recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
      com.spire.presentation.packages.sprooe recoveredValue5 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
      this.spr_u203C_ = recoveredValue5;
      boolean recoveredValue6 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
      if ((recoveredValue6 ? 1 : 0) == 0) {
         this.spr_u2031_ = null;
         return;
      } else {
         java.lang.Object recoveredValue7 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
         com.spire.presentation.packages.sprooe recoveredValue8 = (com.spire.presentation.packages.sprooe)((java.lang.Object)(recoveredValue7));
         this.spr_u2031_ = recoveredValue8;
         return;
      }
   }
}
