package com.spire.presentation.packages;

import java.math.BigInteger;

public final class sprtze {
   public static void spr_u253B__u2046_/* $VF was: spr┻⁆ */(BigInteger[] abiginteger, BigInteger biginteger) {
      int i;
      for (int j = i = abiginteger.length - 1; j >= 0; j = i) {
         abiginteger[i--] = biginteger;
      }
   }

   public static int[] spr_uFE3B__u2042_/* $VF was: spr︻⁂ */(int i, BigInteger[] abiginteger) {
      BigInteger biginteger = BigInteger.valueOf(i);
      int[] aint1 = new int[abiginteger.length];
      int i1 = 1;
      int[] aint = aint1;

      int j;
      for (int k = j = 0; k < abiginteger.length; k = j) {
         int l = j;
         i1 = abiginteger[j].mod(biginteger).intValue();
         j++;
         aint[l] = i1;
      }

      return aint;
   }

   public static BigInteger[] spr_u222C__u2046_/* $VF was: spr∬⁆ */(BigInteger[] abiginteger, int i, int j) {
      BigInteger[] abiginteger2 = new BigInteger[j - i];
      boolean flag = true;
      BigInteger[] abiginteger1 = abiginteger2;
      System.arraycopy(abiginteger, i, abiginteger1, 0, j - i);
      return abiginteger1;
   }

   public static byte[] spr_u2513__u2046_/* $VF was: spr┓⁆ */(BigInteger biginteger) {
      byte[] abyte;
      if ((abyte = biginteger.toByteArray()).length != 1 && (biginteger.bitLength() & 7) == 0) {
         byte[] abyte2 = new byte[biginteger.bitLength() >> 3];
         boolean flag = true;
         byte[] abyte1 = abyte2;
         System.arraycopy(abyte, 1, abyte1, 0, abyte1.length);
         return abyte1;
      } else {
         return abyte;
      }
   }

   public static int[] spr_u250D__u2046_/* $VF was: spr┍⁆ */(BigInteger[] abiginteger) {
      int[] aint1 = new int[abiginteger.length];
      int l = 1;
      int[] aint = aint1;

      int i;
      for (int j = i = 0; j < abiginteger.length; j = i) {
         int k = i;
         l = abiginteger[i].intValue();
         i++;
         aint[k] = l;
      }

      return aint;
   }

   public static boolean spr_u00A7__u2042_/* $VF was: spr§⁂ */(BigInteger[] abiginteger, BigInteger[] abiginteger1) {
      int i = 0;
      if (abiginteger.length != abiginteger1.length) {
         return false;
      }

      int j;
      for (int k = j = 0; k < abiginteger.length; k = j) {
         BigInteger biginteger = abiginteger[j];
         BigInteger biginteger1 = abiginteger1[j];
         j++;
         i |= biginteger.compareTo(biginteger1);
      }

      return i == 0;
   }
}
