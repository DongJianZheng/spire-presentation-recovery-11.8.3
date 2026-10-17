package com.spire.presentation.packages;

import java.math.BigInteger;

public abstract class sprybh extends sprqqe {
   public final BigInteger spr_u2031_;

   public sprybh(sprktm sprktm) {
      this(sprktm.spr_u2540_/* $VF was: spr╀ */());
   }

   public sprybh(int i) {
      this(BigInteger.valueOf(i));
   }

   public abstract void spr_u25A0__u232C_/* $VF was: spr■⌬ */();

   public sprybh(BigInteger biginteger) {
      this.spr_u2031_ = biginteger;
      this.spr_u25A0__u232C_/* $VF was: spr■⌬ */();
   }

   public sprybh(long i) {
      this(BigInteger.valueOf(i));
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprktm(this.spr_u2031_);
   }

   public BigInteger spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }
}
