package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public final class sprvpa {
   private static final int spr_u201D_ = 1000;
   private static final BigInteger spr_u2031_ = BigInteger.valueOf(0L);

   public static BigInteger spr_u250B__u2021_/* $VF was: spr┋‡ */(byte[] abyte, int i, int j) {
      byte[] abyte1 = abyte;
      if (i != 0 || j != abyte.length) {
         byte[] abyte2 = new byte[j];
         boolean flag = true;
         abyte1 = abyte2;
         System.arraycopy(abyte, i, abyte1, 0, j);
      }

      return new BigInteger(1, abyte1);
   }

   public static byte[] spr_u2517__u201D_/* $VF was: spr┗” */(int i, BigInteger biginteger) {
      byte[] abyte;
      if ((abyte = biginteger.toByteArray()).length == i) {
         return abyte;
      }

      int j = abyte[0] == 0 ? 1 : 0;
      int k;
      if ((k = abyte.length - j) > i) {
         throw new IllegalArgumentException(
            sprsdn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004[\u0016A\u0013N\u0005KWC\u0012A\u0010[\u001f\u000f\u0012W\u0014J\u0012K\u0012KWI\u0018]WY\u0016C\u0002J")
         );
      }

      byte[] abyte2 = new byte[i];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(abyte, j, abyte1, abyte1.length - k, k);
      return abyte1;
   }

   public static BigInteger spr_u2109__u201D_/* $VF was: spr℉” */(BigInteger biginteger, BigInteger biginteger1, SecureRandom securerandom) {
      int i;
      if ((i = biginteger.compareTo(biginteger1)) >= 0) {
         if (i > 0) {
            throw new IllegalArgumentException(sprnnp.spr_u2156__u201C_/* $VF was: spr⅖“ */("o3!0o~%?1~&1<~*;h9:;)*-,h* ?&~o3)&o"));
         } else {
            return biginteger;
         }
      } else {
         if (biginteger.bitLength() > biginteger1.bitLength() / 2) {
            return spr_u2109__u201D_/* $VF was: spr℉” */(spr_u2031_, biginteger1.subtract(biginteger), securerandom).add(biginteger);
         }

         int j;
         for (int k = j = 0; k < 1000; k = ++j) {
            BigInteger biginteger2;
            if ((biginteger2 = new BigInteger(biginteger1.bitLength(), securerandom)).compareTo(biginteger) >= 0 && biginteger2.compareTo(biginteger1) <= 0) {
               return biginteger2;
            }
         }

         return new BigInteger(biginteger1.subtract(biginteger).bitLength() - 1, securerandom).add(biginteger);
      }
   }

   public static byte[] spr_u2508__u201D_/* $VF was: spr┈” */(BigInteger biginteger) {
      byte[] abyte;
      if ((abyte = biginteger.toByteArray())[0] == 0) {
         byte[] abyte2 = new byte[abyte.length - 1];
         boolean flag = true;
         byte[] abyte1 = abyte2;
         System.arraycopy(abyte, 1, abyte1, 0, abyte1.length);
         return abyte1;
      } else {
         return abyte;
      }
   }

   public static BigInteger spr_u2518__u2021_/* $VF was: spr┘‡ */(byte[] abyte) {
      return new BigInteger(1, abyte);
   }
}
