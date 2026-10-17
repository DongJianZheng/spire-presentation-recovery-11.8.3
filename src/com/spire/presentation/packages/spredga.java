package com.spire.presentation.packages;

import java.util.Arrays;

public final class spredga {
   private static final int[] spr_u201D_;
   private static final char[] spr_u2031_ = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();

   public static final byte[] spr_u250A__u201D_/* $VF was: spr┊” */(String s) {
      int i = s != null ? s.length() : 0;
      if (i == 0) {
         byte[] abyte1 = new byte[0];
         boolean flag = true;
         return abyte1;
      }

      int j = 0;

      int k;
      for (int i3 = k = 0; i3 < i; i3 = ++k) {
         if (s.charAt(k) > spr_u201D_.length) {
            return s.getBytes();
         }

         if (spr_u201D_[s.charAt(k)] < 0) {
            j++;
         }
      }

      if ((i - j) % 4 != 0) {
         return null;
      }

      k = 0;
      int l = i;

      label71:
      while (true) {
         for (int j2 = l; j2 > 1 && spr_u201D_[s.charAt(--l)] <= 0; k++) {
            if (s.charAt(l) != '=') {
               continue label71;
            }

            j2 = l;
         }

         byte[] aint = new byte[l = ((i - j) * 6 >> 3) - k];
         int j3 = 1;
         byte[] abyte = (byte[])aint;
         int i1 = 0;
         int j1 = 0;

         while (j1 < l) {
            int k1 = 0;

            int l1;
            for (int k2 = l1 = 0; k2 < 4; k2 = ++l1) {
               int[] aint__int_owner_736 = spr_u201D_;
               char c0 = s.charAt(i1);
               i1++;
               int i2;
               if ((i2 = aint__int_owner_736[c0]) >= 0) {
                  k1 |= i2 << 18 - l1 * 6;
               } else {
                  l1--;
               }
            }

            int l2 = j1;
            j3 = k1 >> 16;
            j1++;
            abyte[l2] = (byte)j3;
            if (j1 < l) {
               l2 = j1;
               j3 = k1 >> 8;
               j1++;
               abyte[l2] = (byte)j3;
               if (j1 < l) {
                  l2 = j1;
                  byte b0 = (byte)k1;
                  j1++;
                  abyte[l2] = b0;
               }
            }
         }

         return abyte;
      }
   }

   public static final String spr_u253F__u2042__uFEFF__u2014_/* $VF was: spr┿⁂﻿— */(byte[] abyte, int i, int j, boolean k) {
      return new String(spr_u2588__u2042__uFEFF__u2014_/* $VF was: spr█⁂﻿— */(abyte, i, j, (boolean)k));
   }

   public static final String spr_u2020__u2042__uFEFF__u2014_/* $VF was: spr†⁂﻿— */(byte[] abyte, boolean i) {
      return spr_u253F__u2042__uFEFF__u2014_/* $VF was: spr┿⁂﻿— */(abyte, 0, abyte.length, (boolean)i);
   }

   static {
      int[] aint = new int[256];
      boolean flag = true;
      spr_u201D_ = aint;
      Arrays.fill(spr_u201D_, -1);
      int i = 0;
      int j = spr_u2031_.length;

      for (int k = i; k < j; k = i) {
         spr_u201D_[spr_u2031_[i]] = i++;
      }

      spr_u201D_[61] = 0;
   }

   public static final char[] spr_u2588__u2042__uFEFF__u2014_/* $VF was: spr█⁂﻿— */(byte[] abyte, int i, int j, boolean k) {
      if (abyte != null && abyte.length != 0) {
         int l = j;
         int i1 = j / 3 * 3;
         int j1;
         int k1;
         char[] achar1 = new char[k1 = (j1 = (l - 1) / 3 + 1 << 2) + (k ? (j1 - 1) / 76 << 1 : 0)];
         boolean flag = true;
         char[] achar = achar1;
         int l1 = i;
         int i2 = 0;
         int j2 = 0;

         while (l1 < i + i1) {
            int l2 = abyte[l1] & 255;
            l1++;
            int i3 = l2 << 16;
            int k3 = abyte[l1] & 255;
            l1++;
            int j3 = i3 | k3 << 8;
            k3 = abyte[l1] & 255;
            l1++;
            int k2 = j3 | k3;
            achar[i2++] = spr_u2031_[k2 >>> 18 & 63];
            achar[i2++] = spr_u2031_[k2 >>> 12 & 63];
            achar[i2++] = spr_u2031_[k2 >>> 6 & 63];
            achar[i2++] = spr_u2031_[k2 & 63];
            if (k) {
               if (++j2 == 19 && i2 < k1 - 2) {
                  achar[i2++] = '\r';
                  achar[i2++] = '\n';
                  j2 = 0;
               }
            }
         }

         if ((l1 = l - i1) > 0) {
            i2 = (abyte[i + i1] & 255) << 10 | (l1 == 2 ? (abyte[i + l - 1] & 255) << 2 : 0);
            achar[k1 - 4] = spr_u2031_[i2 >> 12];
            achar[k1 - 3] = spr_u2031_[i2 >>> 6 & 63];
            achar[k1 - 2] = l1 == 2 ? spr_u2031_[i2 & 63] : '=';
            achar[k1 - 1] = '=';
         }

         return achar;
      } else {
         char[] achar2 = new char[0];
         boolean flag1 = true;
         return achar2;
      }
   }
}
