package com.spire.presentation.packages;

import java.math.BigInteger;

public abstract class sprdih {
   public static boolean spr_u2580__u233A_/* $VF was: spr▀⌺ */(long[] along) {
      int i;
      for (int j = i = 0; j < 5; j = ++i) {
         if (along[i] != 0L) {
            return false;
         }
      }

      return true;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 3 ^ 2;
      int l1 = 1 << 3 ^ 4;
      int i2 = 4 << 3 ^ 4;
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

   public static boolean spr_u2242__u233B_/* $VF was: spr≂⌻ */(long[] along, long[] along1) {
      int i;
      for (int j = i = 4; j >= 0; j = --i) {
         if (along[i] != along1[i]) {
            return false;
         }
      }

      return true;
   }

   public static void spr_u251E__u233A_/* $VF was: spr┞⌺ */(long[] along, long[] along1) {
      along1[0] = along[0];
      along1[1] = along[1];
      along1[2] = along[2];
      along1[3] = along[3];
      along1[4] = along[4];
   }

   public static BigInteger spr_u233B__u233A_/* $VF was: spr⌻⌺ */(long[] along) {
      byte[] abyte1 = new byte[40];
      boolean flag = true;
      byte[] abyte = abyte1;

      int i;
      for (int k = i = 0; k < 5; k = ++i) {
         long j;
         if ((j = along[i]) != 0L) {
            sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(j, abyte, 4 - i << 3);
         }
      }

      return new BigInteger(1, abyte);
   }

   public static boolean spr_u25D0__u233A_/* $VF was: spr◐⌺ */(long[] along) {
      if (along[0] != 1L) {
         return false;
      }

      int i;
      for (int j = i = 1; j < 5; j = ++i) {
         if (along[i] != 0L) {
            return false;
         }
      }

      return true;
   }

   public static long[] spr_u2328__u233A_/* $VF was: spr⌨⌺ */() {
      long[] along = new long[5];
      boolean flag = true;
      return along;
   }

   public static long[] spr_uFE3C__u233A_/* $VF was: spr︼⌺ */(BigInteger biginteger) {
      if (biginteger.signum() >= 0 && biginteger.bitLength() <= 320) {
         long[] along = spr_u2328__u233A_/* $VF was: spr⌨⌺ */();

         int i;
         for (int j = i = 0; j < 5; j = i) {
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

   public static void spr_u2019__u233A_/* $VF was: spr’⌺ */(long[] along, int i, long[] along1, int j) {
      along1[j + 0] = along[i + 0];
      along1[j + 1] = along[i + 1];
      along1[j + 2] = along[i + 2];
      along1[j + 3] = along[i + 3];
      along1[j + 4] = along[i + 4];
   }

   public static long[] spr_u250C__u233A_/* $VF was: spr┌⌺ */() {
      long[] along = new long[10];
      boolean flag = true;
      return along;
   }
}
