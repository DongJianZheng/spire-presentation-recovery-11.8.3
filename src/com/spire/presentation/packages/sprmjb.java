package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.security.spec.ECFieldF2m;
import java.security.spec.ECFieldFp;

public class sprmjb extends ECParameterSpec {
   private String spr_u2031_;

   public sprmjb(String s, sprpib sprpib, sprrlb sprrlb, BigInteger biginteger, BigInteger biginteger1) {
      super(spr_u2508__u2030_/* $VF was: spr┈‰ */(sprpib, null), spr_u2243__u2030_/* $VF was: spr≃‰ */(sprrlb), biginteger, biginteger1.intValue());
      this.spr_u2031_ = s;
   }

   public sprmjb(String s, sprpib sprpib, sprrlb sprrlb, BigInteger biginteger) {
      super(spr_u2508__u2030_/* $VF was: spr┈‰ */(sprpib, null), spr_u2243__u2030_/* $VF was: spr≃‰ */(sprrlb), biginteger, 1);
      this.spr_u2031_ = s;
   }

   public sprmjb(String s, EllipticCurve ellipticcurve, ECPoint ecpoint, BigInteger biginteger, BigInteger biginteger1) {
      super(ellipticcurve, ecpoint, biginteger, biginteger1.intValue());
      this.spr_u2031_ = s;
   }

   public sprmjb(String s, sprpib sprpib, sprrlb sprrlb, BigInteger biginteger, BigInteger biginteger1, byte[] abyte) {
      super(spr_u2508__u2030_/* $VF was: spr┈‰ */(sprpib, abyte), spr_u2243__u2030_/* $VF was: spr≃‰ */(sprrlb), biginteger, biginteger1.intValue());
      this.spr_u2031_ = s;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   public sprmjb(String s, EllipticCurve ellipticcurve, ECPoint ecpoint, BigInteger biginteger) {
      super(ellipticcurve, ecpoint, biginteger, 1);
      this.spr_u2031_ = s;
   }

   private static EllipticCurve spr_u2508__u2030_(sprpib arg0, byte[] arg1) {
      if (sprunb.spr_u257A__u2030_(arg0)) {
         return new EllipticCurve(new ECFieldFp(arg0.spr_u2580__u2020_().spr_u2518_()), arg0.spr_u2026__u00A9_().spr_u2158__u203C_(), arg0.spr_u2512__u00AC_().spr_u2158__u203C_(), arg1);
      } else {
         sprktb var2;
         if ((var2 = (sprktb)arg0).spr_u257A__u2020_()) {
            int[] var5 = new int[1];
            boolean var6 = true;
            var5[0] = var2.spr_u244A__u2030_();
            int[] var4 = var5;
            return new EllipticCurve(new ECFieldF2m(var2.spr_u21AE__u2042_(), var4), arg0.spr_u2026__u00A9_().spr_u2158__u203C_(), arg0.spr_u2512__u00AC_().spr_u2158__u203C_(), arg1);
         } else {
            int[] var10000 = new int[3];
            boolean var10002 = true;
            var10000[0] = var2.spr_u2585__u2030_();
            var10000[1] = var2.spr_uFE3B__u2031_();
            var10000[2] = var2.spr_u244A__u2030_();
            int[] var3 = var10000;
            return new EllipticCurve(new ECFieldF2m(var2.spr_u21AE__u2042_(), var3), arg0.spr_u2026__u00A9_().spr_u2158__u203C_(), arg0.spr_u2512__u00AC_().spr_u2158__u203C_(), arg1);
         }
      }
   }

   private static ECPoint spr_u2243__u2030_(sprrlb arg0) {
      arg0 = arg0.spr_u253D__u203C_();
      return new ECPoint(arg0.spr_u25A8__u203B_().spr_u2158__u203C_(), arg0.spr_u2578__u203C_().spr_u2158__u203C_());
   }
}
