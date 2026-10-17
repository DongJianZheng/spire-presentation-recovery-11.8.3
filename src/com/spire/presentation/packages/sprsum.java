package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprsum extends sprqqe {
   public sprktm spr_u203C_;
   public sprktm spr_u201D_;
   public sprpfn spr_u2031_;

   public BigInteger spr_u2159__u00B6_/* $VF was: spr⅙¶ */() {
      return this.spr_u201D_.spr_u2540_/* $VF was: spr╀ */();
   }

   public BigInteger spr_u2555__uFE3B_/* $VF was: spr╕︻ */() {
      return this.spr_u203C_.spr_u2540_/* $VF was: spr╀ */();
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(3);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      return new sprcen(sprrvm);
   }

   public static com.spire.presentation.packages.sprsum spr_u2531__u201C_(java.lang.Object arg0) {
      if (arg0 == null) {
         com.spire.presentation.packages.sprsum recoveredValue0 = (com.spire.presentation.packages.sprsum)((java.lang.Object)(arg0));
         return (com.spire.presentation.packages.sprsum)(recoveredValue0);
      } else {
         boolean recoveredValue1 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprsum);
         if (!((recoveredValue1 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprsum recoveredValue2 = (com.spire.presentation.packages.sprsum)((java.lang.Object)(arg0));
            return (com.spire.presentation.packages.sprsum)(recoveredValue2);
         }
         boolean recoveredValue3 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprszm);
         if (!((recoveredValue3 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprsum recoveredValue6 = new com.spire.presentation.packages.sprsum((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprsum)(recoveredValue6);
         }
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprmhba.spr_u2156__u201C_((java.lang.String)(("p+n+j2kej'o f1%,keb q\fk6q$k&`"))))));
         throw recoveredValue10;
      }
   }

   

   public String spr_u2550__u21AE_/* $VF was: spr═↮ */() {
      return this.spr_u2031_.spr_u2327_/* $VF was: spr⌧ */();
   }


   private sprsum(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 3)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprakp.spr_u2156__u201C_((java.lang.String)(("x\u0005^DI\u0001K\u0011_\nY\u0001\u001a\u0017S\u001e_^\u001a"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      }
      java.util.Enumeration recoveredValue11 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue12 = recoveredValue11;
      java.lang.Object recoveredValue13 = ((java.util.Enumeration)(recoveredValue12)).nextElement();
      com.spire.presentation.packages.sprpfn recoveredValue14 = com.spire.presentation.packages.sprpfn.spr_u2531__u201C_((java.lang.Object)(recoveredValue13));
      this.spr_u2031_ = recoveredValue14;
      java.lang.Object recoveredValue15 = ((java.util.Enumeration)(recoveredValue12)).nextElement();
      com.spire.presentation.packages.sprktm recoveredValue16 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue15));
      this.spr_u201D_ = recoveredValue16;
      java.lang.Object recoveredValue17 = ((java.util.Enumeration)(recoveredValue11)).nextElement();
      com.spire.presentation.packages.sprktm recoveredValue18 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue17));
      this.spr_u203C_ = recoveredValue18;
      return;
   }

   public sprsum(java.lang.String arg0, int arg1, int arg2) {
      super();
      com.spire.presentation.packages.sprldn recoveredValue1 = new com.spire.presentation.packages.sprldn((java.lang.String)(arg0), (boolean)(((1 & 1) != 0)));
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.sprktm recoveredValue4 = new com.spire.presentation.packages.sprktm((long)(((long)(arg1))));
      this.spr_u201D_ = recoveredValue4;
      com.spire.presentation.packages.sprktm recoveredValue7 = new com.spire.presentation.packages.sprktm((long)(((long)(arg2))));
      this.spr_u203C_ = recoveredValue7;
      return;
   }
}
