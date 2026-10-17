package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprfvm extends sprqqe {
   private BigInteger spr_u201D_;
   private BigInteger spr_u2031_;

   public BigInteger spr_u2542__uFE3B_/* $VF was: spr╂︻ */() {
      return this.spr_u201D_;
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(this.spr_u2542__uFE3B_/* $VF was: spr╂︻ */()));
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(this.spr_u2157__uFE34_/* $VF was: spr⅗︴ */()));
      return new sprcen(sprrvm);
   }

   public static com.spire.presentation.packages.sprfvm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprfvm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprfvm)(null);
         } else {
            com.spire.presentation.packages.sprfvm recoveredValue3 = new com.spire.presentation.packages.sprfvm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprfvm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprfvm recoveredValue4 = (com.spire.presentation.packages.sprfvm)(arg0);
         return (com.spire.presentation.packages.sprfvm)(recoveredValue4);
      }
   }

   public BigInteger spr_u2157__uFE34_/* $VF was: spr⅗︴ */() {
      return this.spr_u2031_;
   }

   public static sprfvm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }


   public sprfvm(java.math.BigInteger arg0, java.math.BigInteger arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }

   private sprfvm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spraqy.spr_u2156__u201C_((java.lang.String)(("\u0011X7\u0019 \\\"L6W0\\sJ:C6\u0003s"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      }
      java.util.Enumeration recoveredValue11 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue12 = recoveredValue11;
      java.lang.Object recoveredValue13 = ((java.util.Enumeration)(recoveredValue12)).nextElement();
      com.spire.presentation.packages.sprktm recoveredValue14 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue13));
      java.math.BigInteger recoveredValue15 = ((com.spire.presentation.packages.sprktm)(recoveredValue14)).spr_u322C__u20DD__u21C6_();
      this.spr_u201D_ = recoveredValue15;
      java.lang.Object recoveredValue16 = ((java.util.Enumeration)(recoveredValue11)).nextElement();
      com.spire.presentation.packages.sprktm recoveredValue17 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue16));
      java.math.BigInteger recoveredValue18 = ((com.spire.presentation.packages.sprktm)(recoveredValue17)).spr_u322C__u20DD__u21C6_();
      this.spr_u2031_ = recoveredValue18;
      return;
   }
}
