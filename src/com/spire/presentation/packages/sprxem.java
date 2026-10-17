package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprxem extends sprqqe {
   public sprktm spr_u203C_;
   public sprktm spr_u201D_;
   public sprktm spr_u2031_;

   public BigInteger spr_u2523__u2046_/* $VF was: spr┣⁆ */() {
      return this.spr_u2031_.spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
   }

   

   public static com.spire.presentation.packages.sprxem spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprxem);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprxem)(null);
         } else {
            com.spire.presentation.packages.sprxem recoveredValue3 = new com.spire.presentation.packages.sprxem((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprxem)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprxem recoveredValue4 = (com.spire.presentation.packages.sprxem)(arg0);
         return (com.spire.presentation.packages.sprxem)(recoveredValue4);
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(3);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      return new sprcen(sprrvm);
   }

   public static sprxem spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }

   public BigInteger spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return this.spr_u203C_.spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
   }

   public BigInteger spr_u2584__u2020_/* $VF was: spr▄† */() {
      return this.spr_u201D_.spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
   }


   public sprxem(java.math.BigInteger arg0, java.math.BigInteger arg1, java.math.BigInteger arg2) {
      super();
      com.spire.presentation.packages.sprktm recoveredValue1 = new com.spire.presentation.packages.sprktm((java.math.BigInteger)(arg0));
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.sprktm recoveredValue3 = new com.spire.presentation.packages.sprktm((java.math.BigInteger)(arg1));
      this.spr_u203C_ = recoveredValue3;
      com.spire.presentation.packages.sprktm recoveredValue5 = new com.spire.presentation.packages.sprktm((java.math.BigInteger)(arg2));
      this.spr_u201D_ = recoveredValue5;
      return;
   }

   private sprxem(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 3)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprugb.spr_u2156__u201C_((java.lang.String)(("L1jp}5\u007f%k>m5.#g*kj."))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      }
      java.util.Enumeration recoveredValue11 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue12 = recoveredValue11;
      java.lang.Object recoveredValue13 = ((java.util.Enumeration)(recoveredValue12)).nextElement();
      com.spire.presentation.packages.sprktm recoveredValue14 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue13));
      this.spr_u2031_ = recoveredValue14;
      java.lang.Object recoveredValue15 = ((java.util.Enumeration)(recoveredValue12)).nextElement();
      com.spire.presentation.packages.sprktm recoveredValue16 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue15));
      this.spr_u203C_ = recoveredValue16;
      java.lang.Object recoveredValue17 = ((java.util.Enumeration)(recoveredValue11)).nextElement();
      com.spire.presentation.packages.sprktm recoveredValue18 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue17));
      this.spr_u201D_ = recoveredValue18;
      return;
   }
}
