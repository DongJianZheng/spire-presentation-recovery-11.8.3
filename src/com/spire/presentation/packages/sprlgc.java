package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;

public class sprlgc implements sprec {
   @Override
   public byte[] spr_u232C__uFEFF__u2014_/* $VF was: spr⌬﻿— */(BigInteger biginteger, BigInteger biginteger1) throws IOException {
      byte[] abyte = this.spr_u2553__u2031_/* $VF was: spr╓‱ */(biginteger);
      byte[] abyte1 = this.spr_u2553__u2031_/* $VF was: spr╓‱ */(biginteger1);
      byte[] abyte2;
      byte[] abyte3;
      if (abyte.length > abyte1.length) {
         abyte3 = new byte[abyte.length * 2];
         boolean flag1 = true;
         abyte2 = abyte3;
         abyte3 = abyte;
      } else {
         abyte3 = new byte[abyte1.length * 2];
         boolean flag = true;
         abyte2 = abyte3;
         abyte3 = abyte;
      }

      System.arraycopy(abyte3, 0, abyte2, abyte2.length / 2 - abyte.length, abyte.length);
      System.arraycopy(abyte1, 0, abyte2, abyte2.length - abyte1.length, abyte1.length);
      return abyte2;
   }

   @Override
   public BigInteger[] spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(byte[] abyte) throws IOException {
      BigInteger[] abiginteger1 = new BigInteger[2];
      boolean flag = true;
      BigInteger[] abiginteger = abiginteger1;
      byte[] abyte3 = new byte[abyte.length / 2];
      flag = true;
      byte[] abyte1 = abyte3;
      byte[] abyte4 = new byte[abyte.length / 2];
      flag = true;
      byte[] abyte2 = abyte4;
      System.arraycopy(abyte, 0, abyte1, 0, abyte1.length);
      System.arraycopy(abyte, abyte1.length, abyte2, 0, abyte2.length);
      boolean flag1 = false;
      abiginteger[0] = new BigInteger(1, abyte1);
      abiginteger[1] = new BigInteger(1, abyte2);
      return abiginteger;
   }

   private sprlgc() {
      super();
   }

   public sprlgc(sprwkc ignored) {
      this();
   }

   private byte[] spr_u2553__u2031_(java.math.BigInteger arg0) {
      byte[] recoveredValue0 = ((java.math.BigInteger)(arg0)).toByteArray();
      byte[] recoveredValue1 = recoveredValue0;
      byte recoveredValue2 = recoveredValue0[0];
      if (recoveredValue2 != 0) {
         return (byte[])(recoveredValue1);
      } else {
         int recoveredValue3 = recoveredValue1.length;
         int recoveredValue4 = (recoveredValue3 - 1);
         byte[] recoveredValue5 = new byte[recoveredValue4];
         byte[] recoveredValue6 = recoveredValue5;
         int recoveredValue7 = recoveredValue6.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(1), (java.lang.Object)(recoveredValue6), (int)(0), (int)(recoveredValue7));
         return (byte[])(recoveredValue6);
      }
   }
}
