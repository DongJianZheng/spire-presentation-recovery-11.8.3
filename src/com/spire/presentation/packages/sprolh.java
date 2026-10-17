package com.spire.presentation.packages;

import java.math.BigInteger;

public abstract class sprolh {
   public static long[] spr_u2328__u233A_/* $VF was: spr⌨⌺ */() {
      long[] along = new long[9];
      boolean flag = true;
      return along;
   }

   public static boolean spr_u2242__u233B_/* $VF was: spr≂⌻ */(long[] along, long[] along1) {
      int i;
      for (int j = i = 8; j >= 0; j = --i) {
         if (along[i] != along1[i]) {
            return false;
         }
      }

      return true;
   }

   public static long[] spr_u250C__u233A_/* $VF was: spr┌⌺ */() {
      long[] along = new long[18];
      boolean flag = true;
      return along;
   }

   public static void spr_u2019__u233A_/* $VF was: spr’⌺ */(long[] along, int i, long[] along1, int j) {
      along1[j + 0] = along[i + 0];
      along1[j + 1] = along[i + 1];
      along1[j + 2] = along[i + 2];
      along1[j + 3] = along[i + 3];
      along1[j + 4] = along[i + 4];
      along1[j + 5] = along[i + 5];
      along1[j + 6] = along[i + 6];
      along1[j + 7] = along[i + 7];
      along1[j + 8] = along[i + 8];
   }

   public static void spr_u251E__u233A_/* $VF was: spr┞⌺ */(long[] along, long[] along1) {
      along1[0] = along[0];
      along1[1] = along[1];
      along1[2] = along[2];
      along1[3] = along[3];
      along1[4] = along[4];
      along1[5] = along[5];
      along1[6] = along[6];
      along1[7] = along[7];
      along1[8] = along[8];
   }

   public static long[] spr_uFE3C__u233A_/* $VF was: spr︼⌺ */(BigInteger biginteger) {
      if (biginteger.signum() >= 0 && biginteger.bitLength() <= 576) {
         long[] along = spr_u2328__u233A_/* $VF was: spr⌨⌺ */();

         int i;
         for (int j = i = 0; j < 9; j = i) {
            int k = i;
            long l = biginteger.longValue();
            i++;
            along[k] = l;
            biginteger = biginteger.shiftRight(64);
         }

         return along;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public static boolean spr_u2580__u233A_/* $VF was: spr▀⌺ */(long[] along) {
      int i;
      for (int j = i = 0; j < 9; j = ++i) {
         if (along[i] != 0L) {
            return false;
         }
      }

      return true;
   }

   public static boolean spr_u25D0__u233A_/* $VF was: spr◐⌺ */(long[] along) {
      if (along[0] != 1L) {
         return false;
      }

      int i;
      for (int j = i = 1; j < 9; j = ++i) {
         if (along[i] != 0L) {
            return false;
         }
      }

      return true;
   }

   public static BigInteger spr_u233B__u233A_/* $VF was: spr⌻⌺ */(long[] along) {
      byte[] abyte1 = new byte[72];
      boolean flag = true;
      byte[] abyte = abyte1;

      int i;
      for (int k = i = 0; k < 9; k = ++i) {
         long j;
         if ((j = along[i]) != 0L) {
            sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(j, abyte, 8 - i << 3);
         }
      }

      return new BigInteger(1, abyte);
   }
}
