package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprlxh implements sprfo<BigInteger> {
   private final int spr_u201D_;
   private final BigInteger spr_u2031_;

   public sprlxh(int i, BigInteger biginteger) {
      this.spr_u201D_ = i;
      this.spr_u2031_ = biginteger;
   }

   @Override
   public byte spr_u2583_/* $VF was: spr▃ */() {
      return 4;
   }

   @Override
   public long spr_u2031__u2013_/* $VF was: spr‱– */() {
      int i;
      return (i = this.spr_u2031_.toByteArray().length) % 8 == 0 ? i : i + (8 - i % 8);
   }

   @Override
   public sprfo spr_u2242__u2013_/* $VF was: spr≂– */() {
      return this;
   }

   @Override
   public int spr_u232E__u00AC_/* $VF was: spr⌮¬ */() {
      return this.spr_u201D_;
   }

   public BigInteger spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }
}
