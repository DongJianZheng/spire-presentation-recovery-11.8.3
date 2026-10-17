package com.spire.presentation.packages;


import java.security.SecureRandom;
import java.math.BigInteger;
import java.util.Random;

public class sprsaea {
   public static final int spr_u201D_ = 100;
   private static volatile Random spr_u2031_;

   public static byte[] spr_u2506__u215F_/* $VF was: spr┆⅟ */(BigInteger biginteger) {
      byte[] abyte;
      if ((abyte = biginteger.toByteArray())[0] != 0) {
         return abyte;
      }

      int i;
      byte[] abyte2 = new byte[(i = abyte.length) - 1];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(abyte, 1, abyte1, 0, i - 1);
      return abyte1;
   }

   public static boolean spr_u2580__u215E_/* $VF was: spr▀⅞ */(BigInteger biginteger, long i) {
      return biginteger.compareTo(BigInteger.valueOf(i)) > 0;
   }

   public static long spr_u254B__u215E_/* $VF was: spr╋⅞ */(BigInteger biginteger) {
      return biginteger.longValue();
   }

   public static int spr_u2243__u215E_/* $VF was: spr≃⅞ */(BigInteger biginteger, long i) {
      return spr_u2446__u215F_/* $VF was: spr⑆⅟ */(biginteger.mod(BigInteger.valueOf(i)));
   }

   public static BigInteger spr_u203B__u215F_/* $VF was: spr※⅟ */(BigInteger biginteger, int i) {
      return biginteger.subtract(BigInteger.valueOf(i));
   }

   public static boolean spr_u251D__u215F_/* $VF was: spr┝⅟ */(BigInteger biginteger, int i) {
      return biginteger.compareTo(BigInteger.valueOf(i)) > 0;
   }

   public static boolean spr_u25A5__u215E_/* $VF was: spr▥⅞ */(BigInteger biginteger, BigInteger biginteger1) {
      return biginteger.compareTo(biginteger1) < 0;
   }

   public static BigInteger spr_u2242__u215F_/* $VF was: spr≂⅟ */(int i) {
      return BigInteger.probablePrime(i, spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */());
   }

   public static BigInteger spr_u2512__u215F_/* $VF was: spr┒⅟ */(byte[] abyte) {
      return new BigInteger(1, abyte);
   }

   public static BigInteger spr_u322B__u20E1__u215E_/* $VF was: spr㈫⃡⅞ */(BigInteger biginteger, BigInteger biginteger1) {
      return biginteger.multiply(biginteger1);
   }

   public static boolean spr_u222D__u215E_/* $VF was: spr∭⅞ */(BigInteger biginteger, BigInteger biginteger1) {
      return biginteger.compareTo(biginteger1) <= 0;
   }

   public static BigInteger spr_u2327__u215F_/* $VF was: spr⌧⅟ */(BigInteger biginteger, BigInteger biginteger1) {
      return biginteger.add(biginteger1);
   }

   public static BigInteger spr_u252A__u215E_/* $VF was: spr┪⅞ */(BigInteger biginteger, long i) {
      return biginteger.divide(BigInteger.valueOf(i));
   }

   public static BigInteger spr_u2553__u215E_/* $VF was: spr╓⅞ */(BigInteger biginteger, BigInteger biginteger1) {
      return biginteger.mod(biginteger1);
   }

   public static BigInteger spr_u215C__u215E_/* $VF was: spr⅜⅞ */(BigInteger biginteger, long i) {
      return biginteger.multiply(BigInteger.valueOf(i));
   }

   public static BigInteger spr_u3180__u215E_/* $VF was: sprㆀ⅞ */(BigInteger biginteger, BigInteger biginteger1) {
      return biginteger.divide(biginteger1);
   }

   public static BigInteger spr_uFEFF__u2014__u215F_/* $VF was: spr﻿—⅟ */(int i) {
      return new BigInteger(i, spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */());
   }

   public static int spr_u2446__u215F_/* $VF was: spr⑆⅟ */(BigInteger biginteger) {
      return biginteger.intValue();
   }

   public static BigInteger spr_u252D__u215B_/* $VF was: spr┭⅛ */(String s) {
      return new BigInteger(s);
   }

   public static boolean spr_u2588__u215E_/* $VF was: spr█⅞ */(BigInteger biginteger, BigInteger biginteger1) {
      return biginteger.compareTo(biginteger1) > 0;
   }

   public static boolean spr_u2505__u215E_/* $VF was: spr┅⅞ */(BigInteger biginteger, int i) {
      return biginteger.equals(BigInteger.valueOf(i));
   }

   public static BigInteger spr_u25A7__u215E_/* $VF was: spr▧⅞ */(BigInteger biginteger, BigInteger biginteger1) {
      return biginteger.subtract(biginteger1);
   }

   public static BigInteger spr_u2540__u215E_/* $VF was: spr╀⅞ */(BigInteger biginteger, int i) {
      return biginteger.add(BigInteger.valueOf(i));
   }

   public static boolean spr_u21C6__u215E_/* $VF was: spr⇆⅞ */(BigInteger biginteger, BigInteger biginteger1) {
      return biginteger.equals(biginteger1);
   }

   public static BigInteger spr_u25D0__u203C_/* $VF was: spr◐‼ */(int i) {
      return BigInteger.valueOf(i);
   }

   public static boolean spr_u2153__u215E_/* $VF was: spr⅓⅞ */(BigInteger biginteger, BigInteger biginteger1) {
      return biginteger.compareTo(biginteger1) >= 0;
   }

   public static BigInteger spr_u2440__u215F_/* $VF was: spr⑀⅟ */(long i) {
      return BigInteger.valueOf(i);
   }

   private static /* synthetic */ Random spr_u21C6__uFEFF__u2014_() {
        if (spr_u2031_ == null) {
            spr_u2031_ = new SecureRandom();
        }
        return spr_u2031_;
    }
}
