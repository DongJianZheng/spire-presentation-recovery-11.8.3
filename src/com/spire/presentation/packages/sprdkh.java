package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprdkh extends sprqqe {
   private static final BigInteger spr_u2026_ = BigInteger.valueOf(255L);
   private final BigInteger spr_u203C_;
   public static final sprdkh spr_u201D_ = new sprdkh(2L);
   public static final sprdkh spr_u2031_ = new sprdkh(1L);

   public static com.spire.presentation.packages.sprdkh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprdkh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprdkh)(null);
         } else {
            com.spire.presentation.packages.sprdkh recoveredValue3 = new com.spire.presentation.packages.sprdkh((com.spire.presentation.packages.sprktm)((com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprdkh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprdkh recoveredValue4 = (com.spire.presentation.packages.sprdkh)(arg0);
         return (com.spire.presentation.packages.sprdkh)(recoveredValue4);
      }
   }

   

   

   public BigInteger spr_u2584__u232D_/* $VF was: spr▄⌭ */() {
      return this.spr_u203C_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprktm(this.spr_u203C_);
   }

   


    private static  BigInteger spr_u2581__u232B_(BigInteger arg0) {
        if (arg0.signum() < 0) {
            throw new IllegalArgumentException(sprjqc.spr_u2156__u201C_("Q\fK\u0018BMK\bT\u001e\u0007\u0019O\fIM\u0017"));
        }
        if (arg0.compareTo(spr_u2026_) > 0) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprlyy.spr_u2156__u201C_("?h%|,),q*l,m:)")).append(spr_u2026_).toString());
        }
        return arg0;
    }


   public sprdkh(long arg0) {
      java.math.BigInteger recoveredValue0 = java.math.BigInteger.valueOf((long)(arg0));
      this((java.math.BigInteger)(recoveredValue0));
      return;
   }

   public sprdkh(java.math.BigInteger arg0) {
      super();
      java.math.BigInteger recoveredValue0 = com.spire.presentation.packages.sprdkh.spr_u2581__u232B_((java.math.BigInteger)(arg0));
      this.spr_u203C_ = recoveredValue0;
      return;
   }

   public sprdkh(byte[] arg0) {
      java.math.BigInteger recoveredValue1 = new java.math.BigInteger((byte[])(arg0));
      this((java.math.BigInteger)(recoveredValue1));
      return;
   }

   private sprdkh(com.spire.presentation.packages.sprktm arg0) {
      java.math.BigInteger recoveredValue0 = ((com.spire.presentation.packages.sprktm)(arg0)).spr_u2540_();
      this((java.math.BigInteger)(recoveredValue0));
      return;
   }
}
