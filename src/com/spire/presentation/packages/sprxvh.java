package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.security.spec.ECField;

public class sprxvh extends ECParameterSpec {
   private String spr_u2031_;

   public sprxvh(String s, EllipticCurve ellipticcurve, ECPoint ecpoint, BigInteger biginteger, BigInteger biginteger1) {
      super(ellipticcurve, ecpoint, biginteger, biginteger1.intValue());
      this.spr_u2031_ = s;
   }

   public sprxvh(String s, sprgxh sprgxh, spreuh spreuh, BigInteger biginteger, BigInteger biginteger1, byte[] abyte) {
      super(spr_u2588__u233B_/* $VF was: spr█⌻ */(sprgxh, abyte), sprnlj.spr_u252E__u233E_/* $VF was: spr┮⌾ */(spreuh), biginteger, biginteger1.intValue());
      this.spr_u2031_ = s;
   }

   public sprxvh(String s, EllipticCurve ellipticcurve, ECPoint ecpoint, BigInteger biginteger) {
      super(ellipticcurve, ecpoint, biginteger, 1);
      this.spr_u2031_ = s;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 3;
      int l1 = 5 << 3 ^ 2;
      int i2 = 2 << 3;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public sprxvh(String s, sprgxh sprgxh, spreuh spreuh, BigInteger biginteger) {
      super(spr_u2588__u233B_/* $VF was: spr█⌻ */(sprgxh, null), sprnlj.spr_u252E__u233E_/* $VF was: spr┮⌾ */(spreuh), biginteger, 1);
      this.spr_u2031_ = s;
   }

   public sprxvh(String s, sprgxh sprgxh, spreuh spreuh, BigInteger biginteger, BigInteger biginteger1) {
      super(spr_u2588__u233B_/* $VF was: spr█⌻ */(sprgxh, null), sprnlj.spr_u252E__u233E_/* $VF was: spr┮⌾ */(spreuh), biginteger, biginteger1.intValue());
      this.spr_u2031_ = s;
   }

   private static EllipticCurve spr_u2588__u233B_(sprgxh arg0, byte[] arg1) {
      ECField var2 = spr_u2578__u233B_(arg0.spr_u2580__u2020_());
      BigInteger var3 = arg0.spr_u2026__u00A9_().spr_u2158__u203C_();
      BigInteger var4 = arg0.spr_u2512__u00AC_().spr_u2158__u203C_();
      return new EllipticCurve(var2, var3, var4, arg1);
   }

   private static java.security.spec.ECField spr_u2578__u233B_(com.spire.presentation.packages.sprjd arg0) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprmvh.spr_u2501__u233B_((com.spire.presentation.packages.sprjd)(arg0));
      if ((recoveredValue0 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprik recoveredValue1 = (com.spire.presentation.packages.sprik)(arg0);
         com.spire.presentation.packages.sprsk recoveredValue2 = ((com.spire.presentation.packages.sprik)(recoveredValue1)).spr_u2512_();
         com.spire.presentation.packages.sprsk recoveredValue3 = recoveredValue2;
         int[] recoveredValue4 = ((com.spire.presentation.packages.sprsk)(recoveredValue2)).spr_u2590_();
         int[] recoveredValue5 = recoveredValue4;
         int recoveredValue6 = recoveredValue5.length;
         int recoveredValue7 = (recoveredValue6 - 1);
         int[] recoveredValue8 = com.spire.presentation.packages.sproze.spr_u3004__u201D_((int[])(recoveredValue5), (int)(1), (int)(recoveredValue7));
         int[] recoveredValue9 = com.spire.presentation.packages.sproze.spr_u21A0__u222C_((int[])(recoveredValue8));
         int[] recoveredValue10 = recoveredValue9;
         java.security.spec.ECFieldF2m recoveredValue13 = new java.security.spec.ECFieldF2m((int)((((com.spire.presentation.packages.sprsk)(recoveredValue3)).spr_u2528_())), (int[])(recoveredValue10));
         return (java.security.spec.ECField)(recoveredValue13);
      } else {
         java.security.spec.ECFieldFp recoveredValue16 = new java.security.spec.ECFieldFp((java.math.BigInteger)((((com.spire.presentation.packages.sprjd)(arg0)).spr_u2518_())));
         return (java.security.spec.ECField)(recoveredValue16);
      }
   }
}
