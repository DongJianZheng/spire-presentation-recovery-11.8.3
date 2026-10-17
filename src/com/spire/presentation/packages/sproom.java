package com.spire.presentation.packages;

import java.math.BigInteger;

public class sproom extends sprqqe {
   public sprktm spr_u203C_;
   public sprktm spr_u201D_;
   public sprktm spr_u2031_;

   public BigInteger spr_u2535__uFE3C_/* $VF was: spr┵︼ */() {
      return this.spr_u203C_ == null ? null : this.spr_u203C_.spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
   }

   public BigInteger spr_u2584__u2020_/* $VF was: spr▄† */() {
      return this.spr_u201D_.spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
   }

   public BigInteger spr_u2523__u2046_/* $VF was: spr┣⁆ */() {
      return this.spr_u2031_.spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
   }

   public static com.spire.presentation.packages.sproom spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sproom);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sproom)(null);
         } else {
            com.spire.presentation.packages.sproom recoveredValue3 = new com.spire.presentation.packages.sproom((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sproom)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sproom recoveredValue4 = (com.spire.presentation.packages.sproom)(arg0);
         return (com.spire.presentation.packages.sproom)(recoveredValue4);
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvmx;
      sprrvm sprrvmx__local33_14 = sprrvmx = new sprrvm(3);
      sprrvmx__local33_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      sprrvmx__local33_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      if (this.spr_u2535__uFE3C_/* $VF was: spr┵︼ */() != null) {
         sprrvmx__local33_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      }

      return new sprcen(sprrvmx__local33_14);
   }

   


   private sproom(com.spire.presentation.packages.sprszm arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = ((java.util.Enumeration)(recoveredValue0)).nextElement();
      com.spire.presentation.packages.sprktm recoveredValue3 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u2031_ = recoveredValue3;
      java.lang.Object recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
      com.spire.presentation.packages.sprktm recoveredValue5 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
      this.spr_u201D_ = recoveredValue5;
      boolean recoveredValue6 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
      if ((recoveredValue6 ? 1 : 0) == 0) {
         this.spr_u203C_ = null;
         return;
      } else {
         java.lang.Object recoveredValue7 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
         com.spire.presentation.packages.sprktm recoveredValue8 = (com.spire.presentation.packages.sprktm)((java.lang.Object)(recoveredValue7));
         this.spr_u203C_ = recoveredValue8;
         return;
      }
   }

   public sproom(java.math.BigInteger arg0, java.math.BigInteger arg1, int arg2) {
      super();
      com.spire.presentation.packages.sprktm recoveredValue1 = new com.spire.presentation.packages.sprktm((java.math.BigInteger)(arg0));
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.sprktm recoveredValue3 = new com.spire.presentation.packages.sprktm((java.math.BigInteger)(arg1));
      this.spr_u201D_ = recoveredValue3;
      if (arg2 == 0) {
         this.spr_u203C_ = null;
         return;
      } else {
         com.spire.presentation.packages.sprktm recoveredValue6 = new com.spire.presentation.packages.sprktm((long)(((long)(arg2))));
         this.spr_u203C_ = recoveredValue6;
         return;
      }
   }
}
