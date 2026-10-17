package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprhfh extends sprqqe {
   private final BigInteger spr_u201D_;
   private static final BigInteger spr_u2031_ = BigInteger.valueOf(255L);

   public static com.spire.presentation.packages.sprhfh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprhfh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprhfh)(null);
         } else {
            com.spire.presentation.packages.sprhfh recoveredValue3 = new com.spire.presentation.packages.sprhfh((com.spire.presentation.packages.sprktm)((com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprhfh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprhfh recoveredValue4 = (com.spire.presentation.packages.sprhfh)(arg0);
         return (com.spire.presentation.packages.sprhfh)(recoveredValue4);
      }
   }

   

   public BigInteger spr_u2543__u2339_/* $VF was: spr╃⌹ */() {
      return this.spr_u201D_;
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprktm(this.spr_u201D_);
   }

   


   public sprhfh(java.math.BigInteger arg0) {
      super();
      int recoveredValue0 = ((java.math.BigInteger)(arg0)).signum();
      if (recoveredValue0 < 0) {
         java.lang.IllegalArgumentException recoveredValue12 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprcjaa.spr_u2156__u201C_((java.lang.String)(("\u0014B\u000eV\u0007\u0003"))))))))).append((java.lang.Object)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.sprwfq.spr_u2156__u201C_((java.lang.String)(("\u000f8Z#\\>K2\u000f8Iw]6A0Jw\u001fy\u0001y\u001db\u001a"))))))))).toString())));
         throw recoveredValue12;
      } else {
         java.math.BigInteger recoveredValue13 = com.spire.presentation.packages.sprhfh.spr_u2031_;
         int recoveredValue14 = ((java.math.BigInteger)(arg0)).compareTo((java.math.BigInteger)(recoveredValue13));
         if (!(recoveredValue14 <= 0)) {
            java.lang.IllegalArgumentException recoveredValue26 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprcjaa.spr_u2156__u201C_((java.lang.String)(("\u0014B\u000eV\u0007\u0003"))))))))).append((java.lang.Object)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.sprwfq.spr_u2156__u201C_((java.lang.String)(("\u000f8Z#\\>K2\u000f8Iw]6A0Jw\u001fy\u0001y\u001db\u001a"))))))))).toString())));
            throw recoveredValue26;
         }
         this.spr_u201D_ = arg0;
         return;
      }
   }

   private sprhfh(com.spire.presentation.packages.sprktm arg0) {
      java.math.BigInteger recoveredValue0 = ((com.spire.presentation.packages.sprktm)(arg0)).spr_u2540_();
      this((java.math.BigInteger)(recoveredValue0));
      return;
   }

   public sprhfh(long arg0) {
      java.math.BigInteger recoveredValue0 = java.math.BigInteger.valueOf((long)(arg0));
      this((java.math.BigInteger)(recoveredValue0));
      return;
   }

   public sprhfh(byte[] arg0) {
      java.math.BigInteger recoveredValue1 = new java.math.BigInteger((byte[])(arg0));
      this((java.math.BigInteger)(recoveredValue1));
      return;
   }
}
