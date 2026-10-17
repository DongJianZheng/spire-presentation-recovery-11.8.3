package com.spire.presentation.packages;


import com.spire.presentation.packages.sprlc;
import com.spire.presentation.packages.sprspq;
import com.spire.presentation.packages.sprvmd;
import com.spire.presentation.packages.sprvpa;
import java.math.BigInteger;
import java.security.SecureRandom;

public class sprjnd {
   private static BigInteger spr_u201D_ = BigInteger.valueOf(0L);
   private static BigInteger spr_u2031_ = BigInteger.valueOf(1L);

   public static BigInteger spr_u2158__u06E9_/* $VF was: spr⅘۩ */(sprlc sprlc, BigInteger biginteger, BigInteger biginteger1) {
      byte[] abyte = spr_u250A__u06E9_/* $VF was: spr┊۩ */(biginteger1, (biginteger.bitLength() + 7) / 8);
      sprlc.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      byte[] abyte2 = new byte[sprlc.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      sprlc.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
      return new BigInteger(1, abyte1);
   }

   public static BigInteger spr_u2019__u06E9_/* $VF was: spr’۩ */(BigInteger biginteger, BigInteger biginteger1) throws sprvmd {
      if ((biginteger1 = biginteger1.mod(biginteger)).equals(spr_u201D_)) {
         throw new sprvmd(sprspq.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u0015Y\u001aC\u0012K[_\u000eM\u0017F\u0018\u000f\rN\u0017Z\u001e\u0015[\u001f"));
      } else {
         return biginteger1;
      }
   }

   public static BigInteger spr_u251B__u21A1_/* $VF was: spr┛↡ */(
      sprlc sprlc, BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, BigInteger biginteger3
   ) {
      return spr_u252C__u06E9_/* $VF was: spr┬۩ */(sprlc, biginteger, biginteger1, biginteger2, biginteger3);
   }

   public static BigInteger spr_u2447__u06E9_/* $VF was: spr⑇۩ */(sprlc sprlc, BigInteger biginteger, BigInteger biginteger1) {
      return spr_u2590__u06E9_/* $VF was: spr▐۩ */(sprlc, biginteger, biginteger, biginteger1);
   }

   public static BigInteger spr_u2528__u06E9_/* $VF was: spr┨۩ */(sprlc sprlc, BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2) {
      return spr_u2590__u06E9_/* $VF was: spr▐۩ */(sprlc, biginteger, biginteger1, biginteger2);
   }

   public static BigInteger spr_u2595__u06E9_/* $VF was: spr▕۩ */(sprlc sprlc, BigInteger biginteger, BigInteger biginteger1, SecureRandom securerandom) {
      int i = Math.min(256, biginteger.bitLength() / 2);
      BigInteger biginteger2 = spr_u2031_.shiftLeft(i - 1);
      BigInteger biginteger3 = biginteger.subtract(spr_u2031_);
      return sprvpa.spr_u2109__u201D_/* $VF was: spr℉” */(biginteger2, biginteger3, securerandom);
   }

   public static BigInteger spr_u25A5__u06E9_/* $VF was: spr▥۩ */(
      sprlc sprlc, BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, BigInteger biginteger3
   ) {
      return spr_u252C__u06E9_/* $VF was: spr┬۩ */(sprlc, biginteger, biginteger1, biginteger2, biginteger3);
   }

   public static BigInteger spr_u233B__u21A1_/* $VF was: spr⌻↡ */(sprlc sprlc, BigInteger biginteger, byte[] abyte, byte[] abyte1, byte[] abyte2) {
      byte[] abyte4 = new byte[sprlc.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte3 = abyte4;
      sprlc.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      sprlc.spr_u244A_/* $VF was: spr⑊ */((byte)58);
      sprlc.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
      sprlc.spr_u257E_/* $VF was: spr╾ */(abyte3, 0);
      sprlc.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      sprlc.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
      sprlc.spr_u257E_/* $VF was: spr╾ */(abyte3, 0);
      return new BigInteger(1, abyte3);
   }


   private static java.math.BigInteger spr_u252C__u06E9_(com.spire.presentation.packages.sprlc arg0, java.math.BigInteger arg1, java.math.BigInteger arg2, java.math.BigInteger arg3, java.math.BigInteger arg4) {
      int recoveredValue0 = ((java.math.BigInteger)(arg1)).bitLength();
      int recoveredValue1 = (recoveredValue0 + 7);
      int recoveredValue2 = (recoveredValue1 / 8);
      int recoveredValue3 = recoveredValue2;
      byte[] recoveredValue4 = com.spire.presentation.packages.sprjnd.spr_u250A__u06E9_((java.math.BigInteger)(arg2), (int)(recoveredValue2));
      byte[] recoveredValue5 = recoveredValue4;
      byte[] recoveredValue6 = com.spire.presentation.packages.sprjnd.spr_u250A__u06E9_((java.math.BigInteger)(arg3), (int)(recoveredValue3));
      byte[] recoveredValue7 = recoveredValue6;
      byte[] recoveredValue8 = com.spire.presentation.packages.sprjnd.spr_u250A__u06E9_((java.math.BigInteger)(arg4), (int)(recoveredValue3));
      byte[] recoveredValue9 = recoveredValue8;
      int recoveredValue10 = recoveredValue5.length;
      ((com.spire.presentation.packages.sprlc)(arg0)).spr_u2449_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue10));
      int recoveredValue11 = recoveredValue7.length;
      ((com.spire.presentation.packages.sprlc)(arg0)).spr_u2449_((byte[])(recoveredValue7), (int)(0), (int)(recoveredValue11));
      int recoveredValue12 = recoveredValue9.length;
      ((com.spire.presentation.packages.sprlc)(arg0)).spr_u2449_((byte[])(recoveredValue9), (int)(0), (int)(recoveredValue12));
      int recoveredValue13 = ((com.spire.presentation.packages.sprlc)(arg0)).spr_u2522__uFEFF__u2014_();
      byte[] recoveredValue14 = new byte[recoveredValue13];
      byte[] recoveredValue15 = recoveredValue14;
      int recoveredValue16 = ((com.spire.presentation.packages.sprlc)(arg0)).spr_u257E_((byte[])(recoveredValue14), (int)(0));
      java.math.BigInteger recoveredValue18 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue15));
      return (java.math.BigInteger)(recoveredValue18);
   }

   private static byte[] spr_u250A__u06E9_(java.math.BigInteger arg0, int arg1) {
      byte[] recoveredValue0 = com.spire.presentation.packages.sprvpa.spr_u2508__u201D_((java.math.BigInteger)(arg0));
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = recoveredValue0.length;
      if (recoveredValue2 >= arg1) {
         return (byte[])(recoveredValue1);
      } else {
         byte[] recoveredValue3 = new byte[arg1];
         byte[] recoveredValue4 = recoveredValue3;
         int recoveredValue5 = recoveredValue1.length;
         int recoveredValue6 = (arg1 - recoveredValue5);
         int recoveredValue7 = recoveredValue1.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(0), (java.lang.Object)(recoveredValue4), (int)(recoveredValue6), (int)(recoveredValue7));
         byte[] recoveredValue8 = recoveredValue4;
         return (byte[])(recoveredValue8);
      }
   }

   private static java.math.BigInteger spr_u2590__u06E9_(com.spire.presentation.packages.sprlc arg0, java.math.BigInteger arg1, java.math.BigInteger arg2, java.math.BigInteger arg3) {
      int recoveredValue0 = ((java.math.BigInteger)(arg1)).bitLength();
      int recoveredValue1 = (recoveredValue0 + 7);
      int recoveredValue2 = (recoveredValue1 / 8);
      int recoveredValue3 = recoveredValue2;
      byte[] recoveredValue4 = com.spire.presentation.packages.sprjnd.spr_u250A__u06E9_((java.math.BigInteger)(arg2), (int)(recoveredValue2));
      byte[] recoveredValue5 = recoveredValue4;
      byte[] recoveredValue6 = com.spire.presentation.packages.sprjnd.spr_u250A__u06E9_((java.math.BigInteger)(arg3), (int)(recoveredValue3));
      byte[] recoveredValue7 = recoveredValue6;
      int recoveredValue8 = recoveredValue5.length;
      ((com.spire.presentation.packages.sprlc)(arg0)).spr_u2449_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue8));
      int recoveredValue9 = recoveredValue7.length;
      ((com.spire.presentation.packages.sprlc)(arg0)).spr_u2449_((byte[])(recoveredValue7), (int)(0), (int)(recoveredValue9));
      int recoveredValue10 = ((com.spire.presentation.packages.sprlc)(arg0)).spr_u2522__uFEFF__u2014_();
      byte[] recoveredValue11 = new byte[recoveredValue10];
      byte[] recoveredValue12 = recoveredValue11;
      int recoveredValue13 = ((com.spire.presentation.packages.sprlc)(arg0)).spr_u257E_((byte[])(recoveredValue11), (int)(0));
      java.math.BigInteger recoveredValue15 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue12));
      return (java.math.BigInteger)(recoveredValue15);
   }
}
