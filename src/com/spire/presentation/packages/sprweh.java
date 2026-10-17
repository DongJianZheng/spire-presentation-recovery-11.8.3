package com.spire.presentation.packages;

import java.math.BigInteger;

public abstract class sprweh {
   public static boolean spr_u25D0__u233A_/* $VF was: spr◐⌺ */(long[] along) {
      if (along[0] != 1L) {
         return false;
      }

      int i;
      for (int j = i = 1; j < 7; j = ++i) {
         if (along[i] != 0L) {
            return false;
         }
      }

      return true;
   }

   public static void spr_u215E__u2042_/* $VF was: spr⅞⁂ */(int[] aint, int[] aint1, int[] aint2) {
      sprekh.spr_u215E__u2042_/* $VF was: spr⅞⁂ */(aint, aint1, aint2);
      sprekh.spr_u25A6__u2042_/* $VF was: spr▦⁂ */(aint, 7, aint1, 7, aint2, 14);
      int i;
      int j = (i = sprekh.spr_u2510__u2042_/* $VF was: spr┐⁂ */(aint2, 7, aint2, 14)) + sprekh.spr_u2102__u2042_/* $VF was: sprℂ⁂ */(aint2, 0, aint2, 7, 0);
      i += sprekh.spr_u2102__u2042_/* $VF was: sprℂ⁂ */(aint2, 21, aint2, 14, j);
      int[] aint3 = sprekh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      int[] aint4 = sprekh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      boolean flag = sprekh.spr_u2546__u2042_/* $VF was: spr╆⁂ */(aint, 7, aint, 0, aint3, 0) != sprekh.spr_u2546__u2042_/* $VF was: spr╆⁂ */(aint1, 7, aint1, 0, aint4, 0);
      int[] aint5 = sprekh.spr_u00B6__u203B_/* $VF was: spr¶※ */();
      sprekh.spr_u215E__u2042_/* $VF was: spr⅞⁂ */(aint3, aint4, aint5);
      i += flag ? sprvih.spr_u2529__u203B_/* $VF was: spr┩※ */(14, aint5, 0, aint2, 7) : sprvih.spr_u2543__u203C_/* $VF was: spr╃‼ */(14, aint5, 0, aint2, 7);
      sprvih.spr_u2587__u203C_/* $VF was: spr▇‼ */(28, i, aint2, 21);
   }

   public static long[] spr_u2328__u233A_/* $VF was: spr⌨⌺ */() {
      long[] along = new long[7];
      boolean flag = true;
      return along;
   }

   public static void spr_u2327__u203B_/* $VF was: spr⌧※ */(int[] aint, int[] aint1) {
      sprekh.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint, aint1);
      sprekh.spr_u2521__u2042_/* $VF was: spr┡⁂ */(aint, 7, aint1, 14);
      int i;
      int j = (i = sprekh.spr_u2510__u2042_/* $VF was: spr┐⁂ */(aint1, 7, aint1, 14)) + sprekh.spr_u2102__u2042_/* $VF was: sprℂ⁂ */(aint1, 0, aint1, 7, 0);
      i += sprekh.spr_u2102__u2042_/* $VF was: sprℂ⁂ */(aint1, 21, aint1, 14, j);
      int[] aint2 = sprekh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprekh.spr_u2546__u2042_/* $VF was: spr╆⁂ */(aint, 7, aint, 0, aint2, 0);
      int[] aint3 = sprekh.spr_u00B6__u203B_/* $VF was: spr¶※ */();
      sprekh.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint2, aint3);
      i += sprvih.spr_u2543__u203C_/* $VF was: spr╃‼ */(14, aint3, 0, aint1, 7);
      sprvih.spr_u2587__u203C_/* $VF was: spr▇‼ */(28, i, aint1, 21);
   }

   public static boolean spr_u2242__u233B_/* $VF was: spr≂⌻ */(long[] along, long[] along1) {
      int i;
      for (int j = i = 6; j >= 0; j = --i) {
         if (along[i] != along1[i]) {
            return false;
         }
      }

      return true;
   }

   public static long[] spr_u250C__u233A_/* $VF was: spr┌⌺ */() {
      long[] along = new long[14];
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
   }

   public static long[] spr_uFE3C__u233A_/* $VF was: spr︼⌺ */(BigInteger biginteger) {
      if (biginteger.signum() >= 0 && biginteger.bitLength() <= 448) {
         long[] along = spr_u2328__u233A_/* $VF was: spr⌨⌺ */();

         int i;
         for (int j = i = 0; j < 7; j = i) {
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

   public static void spr_u251E__u233A_/* $VF was: spr┞⌺ */(long[] along, long[] along1) {
      along1[0] = along[0];
      along1[1] = along[1];
      along1[2] = along[2];
      along1[3] = along[3];
      along1[4] = along[4];
      along1[5] = along[5];
      along1[6] = along[6];
   }

   public static boolean spr_u2580__u233A_/* $VF was: spr▀⌺ */(long[] along) {
      int i;
      for (int j = i = 0; j < 7; j = ++i) {
         if (along[i] != 0L) {
            return false;
         }
      }

      return true;
   }

   public static BigInteger spr_u233B__u233A_/* $VF was: spr⌻⌺ */(long[] along) {
      byte[] abyte1 = new byte[56];
      boolean flag = true;
      byte[] abyte = abyte1;

      int i;
      for (int k = i = 0; k < 7; k = ++i) {
         long j;
         if ((j = along[i]) != 0L) {
            sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(j, abyte, 6 - i << 3);
         }
      }

      return new BigInteger(1, abyte);
   }
}
