package com.spire.presentation.packages;


import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprhdf;
import com.spire.presentation.packages.sprmml;
import com.spire.presentation.data.table.DataColumn;
import java.math.BigInteger;
import java.security.SecureRandom;

public class sprvbl {
   private static BigInteger spr_u201D_ = BigInteger.valueOf(1L);
   private static BigInteger spr_u2031_ = BigInteger.valueOf(0L);

   public static BigInteger spr_u2583__u246B_/* $VF was: spr▃⑫ */(sprgf sprgf, BigInteger biginteger, byte[] abyte, byte[] abyte1, byte[] abyte2) {
      byte[] abyte4 = new byte[sprgf.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte3 = abyte4;
      sprgf.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      sprgf.spr_u244A_/* $VF was: spr⑊ */((byte)58);
      sprgf.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
      sprgf.spr_u257E_/* $VF was: spr╾ */(abyte3, 0);
      sprgf.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      sprgf.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
      sprgf.spr_u257E_/* $VF was: spr╾ */(abyte3, 0);
      return new BigInteger(1, abyte3);
   }

   public static BigInteger spr_u2523__u246B_/* $VF was: spr┣⑫ */(sprgf sprgf, BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2) {
      return spr_u2508__u246B_/* $VF was: spr┈⑫ */(sprgf, biginteger, biginteger1, biginteger2);
   }

   public static BigInteger spr_u222C__u246B_/* $VF was: spr∬⑫ */(sprgf sprgf, BigInteger biginteger, BigInteger biginteger1, SecureRandom securerandom) {
      int i = Math.min(256, biginteger.bitLength() / 2);
      BigInteger biginteger2 = spr_u201D_.shiftLeft(i - 1);
      BigInteger biginteger3 = biginteger.subtract(spr_u201D_);
      return sprhdf.spr_u2109__u201D_/* $VF was: spr℉” */(biginteger2, biginteger3, securerandom);
   }

   public static BigInteger spr_u25A7__u246B_/* $VF was: spr▧⑫ */(sprgf sprgf, BigInteger biginteger, BigInteger biginteger1) {
      byte[] abyte = spr_u250A__u06E9_/* $VF was: spr┊۩ */(biginteger1, (biginteger.bitLength() + 7) / 8);
      sprgf.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      byte[] abyte2 = new byte[sprgf.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      sprgf.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
      return new BigInteger(1, abyte1);
   }

   public static BigInteger spr_u2525__u246B_/* $VF was: spr┥⑫ */(
      sprgf sprgf, BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, BigInteger biginteger3
   ) {
      return spr_u251F__u246B_/* $VF was: spr┟⑫ */(sprgf, biginteger, biginteger1, biginteger2, biginteger3);
   }

   public static BigInteger spr_u2516__u246B_/* $VF was: spr┖⑫ */(
      sprgf sprgf, BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, BigInteger biginteger3
   ) {
      return spr_u251F__u246B_/* $VF was: spr┟⑫ */(sprgf, biginteger, biginteger1, biginteger2, biginteger3);
   }

   public static BigInteger spr_u2019__u06E9_/* $VF was: spr’۩ */(BigInteger biginteger, BigInteger biginteger1) throws sprmml {
      if ((biginteger1 = biginteger1.mod(biginteger)).equals(spr_u2031_)) {
         throw new sprmml(
            DataColumn.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\u001f\u0004\u0010\u001e\u0018\u0016Q\u0002\u0004\u0010\u001d\u001b\u0012R\u0007\u0013\u001d\u0007\u0014HQB")
         );
      } else {
         return biginteger1;
      }
   }

   public static BigInteger spr_u25A8__u244A_/* $VF was: spr▨⑊ */(sprgf sprgf, BigInteger biginteger, BigInteger biginteger1) {
      return spr_u2508__u246B_/* $VF was: spr┈⑫ */(sprgf, biginteger, biginteger, biginteger1);
   }


   private static java.math.BigInteger spr_u2508__u246B_(com.spire.presentation.packages.sprgf arg0, java.math.BigInteger arg1, java.math.BigInteger arg2, java.math.BigInteger arg3) {
      int recoveredValue0 = ((java.math.BigInteger)(arg1)).bitLength();
      int recoveredValue1 = (recoveredValue0 + 7);
      int recoveredValue2 = (recoveredValue1 / 8);
      int recoveredValue3 = recoveredValue2;
      byte[] recoveredValue4 = com.spire.presentation.packages.sprvbl.spr_u250A__u06E9_((java.math.BigInteger)(arg2), (int)(recoveredValue2));
      byte[] recoveredValue5 = recoveredValue4;
      byte[] recoveredValue6 = com.spire.presentation.packages.sprvbl.spr_u250A__u06E9_((java.math.BigInteger)(arg3), (int)(recoveredValue3));
      byte[] recoveredValue7 = recoveredValue6;
      int recoveredValue8 = recoveredValue5.length;
      ((com.spire.presentation.packages.sprgf)(arg0)).spr_u2449_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue8));
      int recoveredValue9 = recoveredValue7.length;
      ((com.spire.presentation.packages.sprgf)(arg0)).spr_u2449_((byte[])(recoveredValue7), (int)(0), (int)(recoveredValue9));
      int recoveredValue10 = ((com.spire.presentation.packages.sprgf)(arg0)).spr_u2522__uFEFF__u2014_();
      byte[] recoveredValue11 = new byte[recoveredValue10];
      byte[] recoveredValue12 = recoveredValue11;
      int recoveredValue13 = ((com.spire.presentation.packages.sprgf)(arg0)).spr_u257E_((byte[])(recoveredValue11), (int)(0));
      java.math.BigInteger recoveredValue15 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue12));
      return (java.math.BigInteger)(recoveredValue15);
   }

   private static java.math.BigInteger spr_u251F__u246B_(com.spire.presentation.packages.sprgf arg0, java.math.BigInteger arg1, java.math.BigInteger arg2, java.math.BigInteger arg3, java.math.BigInteger arg4) {
      int recoveredValue0 = ((java.math.BigInteger)(arg1)).bitLength();
      int recoveredValue1 = (recoveredValue0 + 7);
      int recoveredValue2 = (recoveredValue1 / 8);
      int recoveredValue3 = recoveredValue2;
      byte[] recoveredValue4 = com.spire.presentation.packages.sprvbl.spr_u250A__u06E9_((java.math.BigInteger)(arg2), (int)(recoveredValue2));
      byte[] recoveredValue5 = recoveredValue4;
      byte[] recoveredValue6 = com.spire.presentation.packages.sprvbl.spr_u250A__u06E9_((java.math.BigInteger)(arg3), (int)(recoveredValue3));
      byte[] recoveredValue7 = recoveredValue6;
      byte[] recoveredValue8 = com.spire.presentation.packages.sprvbl.spr_u250A__u06E9_((java.math.BigInteger)(arg4), (int)(recoveredValue3));
      byte[] recoveredValue9 = recoveredValue8;
      int recoveredValue10 = recoveredValue5.length;
      ((com.spire.presentation.packages.sprgf)(arg0)).spr_u2449_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue10));
      int recoveredValue11 = recoveredValue7.length;
      ((com.spire.presentation.packages.sprgf)(arg0)).spr_u2449_((byte[])(recoveredValue7), (int)(0), (int)(recoveredValue11));
      int recoveredValue12 = recoveredValue9.length;
      ((com.spire.presentation.packages.sprgf)(arg0)).spr_u2449_((byte[])(recoveredValue9), (int)(0), (int)(recoveredValue12));
      int recoveredValue13 = ((com.spire.presentation.packages.sprgf)(arg0)).spr_u2522__uFEFF__u2014_();
      byte[] recoveredValue14 = new byte[recoveredValue13];
      byte[] recoveredValue15 = recoveredValue14;
      int recoveredValue16 = ((com.spire.presentation.packages.sprgf)(arg0)).spr_u257E_((byte[])(recoveredValue14), (int)(0));
      java.math.BigInteger recoveredValue18 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue15));
      return (java.math.BigInteger)(recoveredValue18);
   }

   private static byte[] spr_u250A__u06E9_(java.math.BigInteger arg0, int arg1) {
      byte[] recoveredValue0 = com.spire.presentation.packages.sprhdf.spr_u2508__u201D_((java.math.BigInteger)(arg0));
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
}
