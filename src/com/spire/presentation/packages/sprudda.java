package com.spire.presentation.packages;

public abstract class sprudda {
   public static void spr_u2591__u215A_/* $VF was: spr░⅚ */(long[] along, int i) {
      int j = 0;
      long k = 0L;
      long[] along1 = along;

      while (true) {
         long l = along1[j];
         int i1 = j;
         long j1 = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
            spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(l, 10) >> i, 10) | spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(k, 10), 10
         );
         j++;
         along[i1] = j1;
         if (j == 4) {
            return;
         }

         k = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(l, 10) << (32 - i & 31), 10);
         along1 = along;
      }
   }

   public static void spr_u25A0__uFE3B_/* $VF was: spr■︻ */(byte[] abyte, byte[] abyte1) {
      byte[] abyte2 = sprbvca.spr_u2535__u2158_/* $VF was: spr┵⅘ */(abyte);
      byte[] abyte4 = new byte[16];
      boolean flag1 = true;
      byte[] abyte3 = abyte4;

      int i;
      for (int k = i = 0; k < 16; k = ++i) {
         byte b0 = abyte1[i];

         int j;
         for (int l = j = 7; l >= 0; l = --j) {
            if ((spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6) & 1 << j) != 0) {
               spr_u322F__u20E0__u2159_/* $VF was: spr㈯⃠⅙ */(abyte3, abyte2);
            }

            boolean flag = (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte2[15], 6) & 1) != 0;
            spr_uFE34__u215A_/* $VF was: spr︴⅚ */(abyte2);
            if (flag) {
               abyte2[0] = (byte)(
                  spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte2[0], 6) ^ spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(225, 9), 6)
               );
            }
         }
      }

      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte3), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, 16);
   }

   public static void spr_u3020__u2446_/* $VF was: spr〠⑆ */(long[] along) {
      long i = along[3];
      spr_u2591__u215A_/* $VF was: spr░⅚ */(along, 8);

      int j;
      for (int k = j = 7; k >= 0; k = --j) {
         if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(i, 10) & 1 << j, 11) != 0L) {
            along[0] = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
               spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(along[0], 10) ^ spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(3774873600L >> 7 - j, 10), 10
            );
         }
      }
   }

   public static byte[] spr_u2122__uFE3C_/* $VF was: spr™︼ */() {
      byte[] abyte = new byte[16];
      boolean flag = true;
      abyte[0] = -128;
      return abyte;
   }

   public static long[] spr_u2516__u215A_/* $VF was: spr┖⅚ */() {
      long[] along = new long[4];
      boolean flag = true;
      along[0] = 2147483648L;
      return along;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 3;
      int k1 = 5 << 3 ^ 2 ^ 5;
      int l1 = 5 << 4 ^ 3 << 2 ^ 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public static void spr_u322C__u20DD__uFE3C_/* $VF was: spr㈬⃝︼ */(long[] along) {
      int i = 0;
      long j = 0L;
      long[] along1 = along;

      while (true) {
         long k = along1[i];
         int l = i;
         long i1 = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
            spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(k, 10) >> 1, 10) | spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(j, 10), 10
         );
         i++;
         along[l] = i1;
         if (i == 4) {
            return;
         }

         j = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(k, 10) << 31, 10);
         along1 = along;
      }
   }

   public static void spr_u322F__u20E0__u2159_/* $VF was: spr㈯⃠⅙ */(byte[] abyte, byte[] abyte1) {
      int i;
      for (int j = i = 15; j >= 0; j = i) {
         int k = i;
         byte b0 = (byte)(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[i], 6) ^ spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte1[i], 6));
         i--;
         abyte[k] = b0;
      }
   }

   public static long[] spr_u2102__u215A_/* $VF was: sprℂ⅚ */(byte[] abyte) {
      long[] along1 = new long[4];
      boolean flag = true;
      long[] along = along1;
      along[0] = sprdbda.spr_u2120__u215A_/* $VF was: spr℠⅚ */(abyte, 0);
      along[1] = sprdbda.spr_u2120__u215A_/* $VF was: spr℠⅚ */(abyte, 4);
      along[2] = sprdbda.spr_u2120__u215A_/* $VF was: spr℠⅚ */(abyte, 8);
      along[3] = sprdbda.spr_u2120__u215A_/* $VF was: spr℠⅚ */(abyte, 12);
      return along;
   }

   public static void spr_u2042__uFE3C_/* $VF was: spr⁂︼ */(long[] along, long[] along1) {
      int i;
      for (int j = i = 3; j >= 0; j = i) {
         int k = i;
         long l = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(along[i], 10) ^ spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(along1[i], 10), 10);
         i--;
         along[k] = l;
      }
   }

   public static void spr_u2156__u2446_/* $VF was: spr⅖⑆ */(long[] along) {
      boolean flag = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(along[3], 10) & 1L, 10) != 0L;
      spr_u322C__u20DD__uFE3C_/* $VF was: spr㈬⃝︼ */(along);
      if (flag) {
         along[0] = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(along[0], 10) ^ 3774873600L, 10);
      }
   }

   public static void spr_uFE34__u215A_/* $VF was: spr︴⅚ */(byte[] abyte) {
      int i = 0;
      byte b0 = 0;
      byte[] abyte1 = abyte;

      while (true) {
         byte b1 = abyte1[i];
         int j = i;
         byte b2 = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b1, 6) >> 1 | spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6), 9);
         i++;
         abyte[j] = b2;
         if (i == 16) {
            return;
         }

         b0 = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b1, 6) << 7, 9);
         abyte1 = abyte;
      }
   }
}
