package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprldd implements sprtn {
   private sprib spr_u2020_;
   private static final BigInteger spr_u2026_ = BigInteger.valueOf(1L);
   private sprmtc spr_u203C_;
   private SecureRandom spr_u201D_;
   private static final BigInteger spr_u2031_ = BigInteger.valueOf(0L);

   @Override
   public sprt spr_u253A__uFEFF__u2014_/* $VF was: spr┺﻿— */(byte[] abyte, int i, int j) throws IllegalArgumentException {
      if (this.spr_u203C_.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */()) {
         throw new IllegalArgumentException(
            sprebb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f\u0001>\u00185\u0017|\u001f9\r|\u00069\u0005)\u001d.\u00118T:\u001b.T9\u001a?\u0006%\u0004(\u001d3\u001a")
         );
      }

      BigInteger biginteger = this.spr_u203C_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */();
      BigInteger biginteger1 = this.spr_u203C_.spr_u2555__uFE3B_/* $VF was: spr╕︻ */();
      BigInteger biginteger2;
      BigInteger biginteger3 = (biginteger2 = sprvpa.spr_u2109__u201D_/* $VF was: spr℉” */(spr_u2031_, biginteger.subtract(spr_u2026_), this.spr_u201D_)).modPow(biginteger1, biginteger);
      byte[] abyte1;
      System.arraycopy(abyte1 = sprvpa.spr_u2517__u201D_/* $VF was: spr┗” */((biginteger.bitLength() + 7) / 8, biginteger3), 0, abyte, i, abyte1.length);
      return this.spr_u252D__uFE3C_/* $VF was: spr┭︼ */(biginteger, biginteger2, j);
   }

   @Override
   public sprt spr_u2504__uFEFF__u2014_/* $VF was: spr┄﻿— */(byte[] abyte, int i, int j, int k) throws IllegalArgumentException {
      if (!this.spr_u203C_.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */()) {
         throw new IllegalArgumentException(sprrzp.spr_u2156__u201C_/* $VF was: spr⅖“ */("dW]SUQQ\u0005_@M\u0005F@EP]WQA\u0014C[W\u0014AQFF\\DQ]JZ"));
      }

      BigInteger biginteger = this.spr_u203C_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */();
      BigInteger biginteger1 = this.spr_u203C_.spr_u2555__uFE3B_/* $VF was: spr╕︻ */();
      byte[] abyte2 = new byte[j];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(abyte, i, abyte1, 0, abyte1.length);
      BigInteger biginteger2 = new BigInteger(1, abyte1).modPow(biginteger1, biginteger);
      return this.spr_u252D__uFE3C_/* $VF was: spr┭︼ */(biginteger, biginteger2, k);
   }

   public sprt spr_u25CF__uFE3B_/* $VF was: spr●︻ */(byte[] abyte, int i) {
      return this.spr_u253A__uFEFF__u2014_/* $VF was: spr┺﻿— */(abyte, 0, i);
   }

   @Override
   public void spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprt sprt) throws IllegalArgumentException {
      if (!(sprt instanceof sprmtc)) {
         throw new IllegalArgumentException(sprebb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e'\u001dT7\u0011%T.\u0011-\u00015\u00069\u0010"));
      }

      this.spr_u203C_ = (sprmtc)sprt;
   }

   public sprnld spr_u252D__uFE3C_/* $VF was: spr┭︼ */(BigInteger biginteger, BigInteger biginteger1, int i) {
      byte[] abyte = sprvpa.spr_u2517__u201D_/* $VF was: spr┗” */((biginteger.bitLength() + 7) / 8, biginteger1);
      this.spr_u2020_.spr_u222D__uFEFF__u2014_/* $VF was: spr∭﻿— */(new sprxed(abyte, null));
      byte[] abyte2 = new byte[i];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u2020_.spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(abyte1, 0, abyte1.length);
      return new sprnld(abyte1);
   }

   public sprt spr_u2103__uFE3B_/* $VF was: spr℃︻ */(byte[] abyte, int i) {
      return this.spr_u2504__uFEFF__u2014_/* $VF was: spr┄﻿— */(abyte, 0, abyte.length, i);
   }

   public sprldd(sprib sprib, SecureRandom securerandom) {
      this.spr_u2020_ = sprib;
      this.spr_u201D_ = securerandom;
   }
}
