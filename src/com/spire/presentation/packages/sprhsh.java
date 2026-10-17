package com.spire.presentation.packages;

import java.security.SecureRandom;

public abstract class sprhsh {
   public static final int spr_u2026_ = 32;
   private static final int spr_u203C_ = 486662;
   public static final int spr_u201D_ = 32;
   private static final int spr_u2031_ = 121666;

   public static void spr_uFE3B__u233A_/* $VF was: spr︻⌺ */(byte[] abyte, int i, byte[] abyte1, int j) {
      spr_u00A9__u233C_/* $VF was: spr©⌼ */(abyte, i, abyte1, j);
   }

   public static void spr_u215D__u233B_/* $VF was: spr⅝⌻ */(byte[] abyte, int i, byte[] abyte1, int j, byte[] abyte2, int k) {
      int[] aint8 = new int[8];
      boolean flag = true;
      int[] aint = aint8;
      spr_u222F__u233C_/* $VF was: spr∯⌼ */(abyte, i, aint);
      int[] aint1 = sprmyh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprmyh.spr_u2476__u233A_/* $VF was: spr⑶⌺ */(abyte1, j, aint1);
      int[] aint2 = sprmyh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprmyh.spr_u2594__u233A_/* $VF was: spr▔⌺ */(aint1, 0, aint2, 0);
      int[] aint3;
      (aint3 = sprmyh.spr_u2447__u203B_/* $VF was: spr⑇※ */())[0] = 1;
      int[] aint4;
      (aint4 = sprmyh.spr_u2447__u203B_/* $VF was: spr⑇※ */())[0] = 1;
      int[] aint5 = sprmyh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      int[] aint6 = sprmyh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      int[] aint7 = sprmyh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      int l = 254;
      int i1 = 1;

      do {
         sprmyh.spr_u21A1__u233B_/* $VF was: spr↡⌻ */(aint4, aint5, aint6, aint4);
         sprmyh.spr_u21A1__u233B_/* $VF was: spr↡⌻ */(aint2, aint3, aint5, aint2);
         sprmyh.spr_u215E__u2042_/* $VF was: spr⅞⁂ */(aint6, aint2, aint6);
         sprmyh.spr_u215E__u2042_/* $VF was: spr⅞⁂ */(aint4, aint5, aint4);
         sprmyh.spr_u2527__u233A_/* $VF was: spr┧⌺ */(aint5, aint5);
         sprmyh.spr_u2527__u233A_/* $VF was: spr┧⌺ */(aint2, aint2);
         sprmyh.spr_u2555__u2042_/* $VF was: spr╕⁂ */(aint5, aint2, aint7);
         sprmyh.spr_u252D__u233A_/* $VF was: spr┭⌺ */(aint7, 121666, aint3);
         sprmyh.spr_u2247__u203B_/* $VF was: spr≇※ */(aint3, aint2, aint3);
         sprmyh.spr_u215E__u2042_/* $VF was: spr⅞⁂ */(aint3, aint7, aint3);
         sprmyh.spr_u215E__u2042_/* $VF was: spr⅞⁂ */(aint2, aint5, aint2);
         sprmyh.spr_u21A1__u233B_/* $VF was: spr↡⌻ */(aint6, aint4, aint4, aint5);
         sprmyh.spr_u2527__u233A_/* $VF was: spr┧⌺ */(aint4, aint4);
         l--;
         sprmyh.spr_u2527__u233A_/* $VF was: spr┧⌺ */(aint5, aint5);
         sprmyh.spr_u215E__u2042_/* $VF was: spr⅞⁂ */(aint5, aint1, aint5);
         int j1 = l >>> 5;
         int k1 = l & 31;
         int l1 = aint[j1] >>> k1 & 1;
         int i2;
         sprmyh.spr_u21AE__u233B_/* $VF was: spr↮⌻ */(i2 = i1 ^ l1, aint2, aint4);
         sprmyh.spr_u21AE__u233B_/* $VF was: spr↮⌻ */(i2, aint3, aint5);
         i1 = l1;
      } while (l >= 3);

      int j2;
      for (int k2 = j2 = 0; k2 < 3; k2 = j2) {
         j2++;
         spr_u2508__u233B_/* $VF was: spr┈⌻ */(aint2, aint3);
      }

      sprmyh.spr_u21AE__u233A_/* $VF was: spr↮⌺ */(aint3, aint3);
      sprmyh.spr_u215E__u2042_/* $VF was: spr⅞⁂ */(aint2, aint3, aint2);
      sprmyh.spr_u2544__u233A_/* $VF was: spr╄⌺ */(aint2);
      sprmyh.spr_u2103__u233A_/* $VF was: spr℃⌺ */(aint2, abyte2, k);
   }

   public static void spr_uFE3C__u233B_/* $VF was: spr︼⌻ */() {
      sprjrh.spr_uFE3C__u233B_/* $VF was: spr︼⌻ */();
   }

   public static void spr_u252B__u233A_/* $VF was: spr┫⌺ */(SecureRandom securerandom, byte[] abyte) {
      if (abyte.length != 32) {
         throw new IllegalArgumentException("k");
      }

      securerandom.nextBytes(abyte);
      abyte[0] = (byte)(abyte[0] & 248);
      abyte[31] = (byte)(abyte[31] & 127);
      abyte[31] = (byte)(abyte[31] | 64);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 3;
      int l1 = 3 << 3 ^ 4;
      int i2 = 4 << 4 ^ 1;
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

   public static void spr_u00A9__u233C_/* $VF was: spr©⌼ */(byte[] abyte, int i, byte[] abyte1, int j) {
      int[] aint = sprmyh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      int[] aint1 = sprmyh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprjrh.spr_u00AC__u233B_/* $VF was: spr¬⌻ */(sprxuh.spr_u2584__u2022_/* $VF was: spr▄• */(), abyte, i, aint, aint1);
      sprmyh.spr_u21A1__u233B_/* $VF was: spr↡⌻ */(aint1, aint, aint, aint1);
      sprmyh.spr_u21AE__u233A_/* $VF was: spr↮⌺ */(aint1, aint1);
      sprmyh.spr_u215E__u2042_/* $VF was: spr⅞⁂ */(aint, aint1, aint);
      sprmyh.spr_u2544__u233A_/* $VF was: spr╄⌺ */(aint);
      sprmyh.spr_u2103__u233A_/* $VF was: spr℃⌺ */(aint, abyte1, j);
   }

   public static boolean spr_u2446__u233C_/* $VF was: spr⑆⌼ */(byte[] abyte, int i, byte[] abyte1, int j, byte[] abyte2, int k) {
      spr_u215D__u233B_/* $VF was: spr⅝⌻ */(abyte, i, abyte1, j, abyte2, k);
      return !sproze.spr_u258D__u222C_/* $VF was: spr▍∬ */(abyte2, k, 32);
   }

   private static void spr_u2508__u233B_(int[] arg0, int[] arg1) {
      int[] recoveredValue0 = com.spire.presentation.packages.sprmyh.spr_u2447__u203B_();
      int[] recoveredValue1 = recoveredValue0;
      int[] recoveredValue2 = com.spire.presentation.packages.sprmyh.spr_u2447__u203B_();
      int[] recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprmyh.spr_u21A1__u233B_((int[])(arg0), (int[])(arg1), (int[])(recoveredValue1), (int[])(recoveredValue3));
      com.spire.presentation.packages.sprmyh.spr_u2527__u233A_((int[])(recoveredValue1), (int[])(recoveredValue1));
      com.spire.presentation.packages.sprmyh.spr_u2527__u233A_((int[])(recoveredValue3), (int[])(recoveredValue3));
      com.spire.presentation.packages.sprmyh.spr_u215E__u2042_((int[])(recoveredValue1), (int[])(recoveredValue3), (int[])(arg0));
      com.spire.presentation.packages.sprmyh.spr_u2555__u2042_((int[])(recoveredValue1), (int[])(recoveredValue3), (int[])(recoveredValue1));
      com.spire.presentation.packages.sprmyh.spr_u252D__u233A_((int[])(recoveredValue1), (int)(121666), (int[])(arg1));
      com.spire.presentation.packages.sprmyh.spr_u2247__u203B_((int[])(arg1), (int[])(recoveredValue3), (int[])(arg1));
      com.spire.presentation.packages.sprmyh.spr_u215E__u2042_((int[])(arg1), (int[])(recoveredValue1), (int[])(arg1));
      return;
   }

   private static void spr_u222F__u233C_(byte[] arg0, int arg1, int[] arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= 8) {
            int recoveredValue4 = arg2[0];
            int recoveredValue5 = (recoveredValue4 & -8);
            arg2[0] = recoveredValue5;
            int recoveredValue6 = arg2[7];
            int recoveredValue7 = (recoveredValue6 & 2147483647);
            arg2[7] = recoveredValue7;
            int recoveredValue8 = arg2[7];
            int recoveredValue9 = (recoveredValue8 | 1073741824);
            arg2[7] = recoveredValue9;
            return;
         } else {
            int recoveredValue10 = (recoveredValue1 * 4);
            int recoveredValue11 = (arg1 + recoveredValue10);
            int recoveredValue12 = com.spire.presentation.packages.sprhsh.spr_u2020__u233B_((byte[])(arg0), (int)(recoveredValue11));
            int recoveredValue13 = recoveredValue1 + (1);
            arg2[recoveredValue1] = recoveredValue12;
            int recoveredValue14 = (int)(recoveredValue13);
            int recoveredValue15 = (int)(recoveredValue13);
            recoveredValue1 = recoveredValue14;
            recoveredValue2 = recoveredValue15;
            continue looprecoveredValue3;
         }
      }
   }

   private static int spr_u2020__u233B_(byte[] arg0, int arg1) {
      byte recoveredValue0 = arg0[arg1];
      int recoveredValue1 = (recoveredValue0 & 255);
      int recoveredValue2 = arg1 + (1);
      int recoveredValue3 = recoveredValue1;
      byte recoveredValue4 = arg0[recoveredValue2];
      int recoveredValue5 = (recoveredValue4 & 255);
      int recoveredValue6 = (recoveredValue5 << 8);
      int recoveredValue7 = (recoveredValue1 | recoveredValue6);
      int recoveredValue8 = recoveredValue2 + (1);
      int recoveredValue9 = recoveredValue7;
      byte recoveredValue10 = arg0[recoveredValue8];
      int recoveredValue11 = (recoveredValue10 & 255);
      int recoveredValue12 = (recoveredValue11 << 16);
      int recoveredValue13 = (recoveredValue7 | recoveredValue12);
      int recoveredValue14 = recoveredValue8 + (1);
      int recoveredValue15 = recoveredValue13;
      byte recoveredValue16 = arg0[recoveredValue14];
      int recoveredValue17 = (recoveredValue16 << 24);
      int recoveredValue18 = (recoveredValue13 | recoveredValue17);
      int recoveredValue19 = recoveredValue18;
      return (int)(recoveredValue18);
   }
}
