package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprxpb implements sprdb {
   public final sprlb spr_u203C_;
   public final sprpib spr_u201D_;
   public final sprllb spr_u2031_;

   @Override
   public BigInteger[] spr_u25A5__uFEFF__u2014_/* $VF was: spr▥﻿— */(BigInteger biginteger) {
      int i = this.spr_u2031_.spr_u25CF__u203B_/* $VF was: spr●※ */();
      BigInteger biginteger1 = this.spr_u2109__u203C_/* $VF was: spr℉‼ */(biginteger, this.spr_u2031_.spr_u2120__u203C_/* $VF was: spr℠‼ */(), i);
      BigInteger biginteger2 = this.spr_u2109__u203C_/* $VF was: spr℉‼ */(biginteger, this.spr_u2031_.spr_u25A1__u203C_/* $VF was: spr□‼ */(), i);
      BigInteger[] abiginteger = this.spr_u2031_.spr_u2588__u203B_/* $VF was: spr█※ */();
      BigInteger[] abiginteger1 = this.spr_u2031_.spr_u21C7__u203C_/* $VF was: spr⇇‼ */();
      BigInteger biginteger3 = biginteger.subtract(biginteger1.multiply(abiginteger[0]).add(biginteger2.multiply(abiginteger1[0])));
      BigInteger biginteger4 = biginteger1.multiply(abiginteger[1]).add(biginteger2.multiply(abiginteger1[1])).negate();
      BigInteger[] abiginteger2 = new BigInteger[2];
      boolean flag = true;
      abiginteger2[0] = biginteger3;
      abiginteger2[1] = biginteger4;
      return abiginteger2;
   }

   @Override
   public boolean spr_u3180_() {
      return true;
   }

   @Override
   public sprlb spr_u2592_/* $VF was: spr▒ */() {
      return this.spr_u203C_;
   }

   public BigInteger spr_u2109__u203C_/* $VF was: spr℉‼ */(BigInteger biginteger, BigInteger biginteger1, int i) {
      boolean flag = biginteger1.signum() < 0;
      BigInteger biginteger3 = biginteger.multiply(biginteger1.abs());
      boolean flag1 = biginteger3.testBit(i - 1);
      BigInteger biginteger2 = biginteger3.shiftRight(i);
      if (flag1) {
         biginteger2 = biginteger2.add(sprpb.spr_u2020_);
      }

      return flag ? biginteger2.negate() : biginteger2;
   }

   public sprxpb(sprpib sprpib, sprllb sprllb) {
      this.spr_u201D_ = sprpib;
      this.spr_u2031_ = sprllb;
      this.spr_u203C_ = new sprcsb(sprpib.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(sprllb.spr_u2556__u203C_/* $VF was: spr╖‼ */()));
   }
}
