package com.spire.presentation.packages;

public abstract class sprlnh {
   public static void spr_u25CD__u2339_/* $VF was: spr◍⌹ */(int[] aint, int i, byte[] abyte) {
      int[] aint2 = new int[aint.length * 2];
      int l2 = 1;
      int[] aint1 = aint2;
      int j = aint[aint.length - 1] >> 31;
      int k = aint.length;
      int l = aint1.length;

      while (--k >= 0) {
         l--;
         int i1 = aint[k];
         l2 = l;
         int i3 = i1 >>> 16 | j << 16;
         l--;
         aint1[l2] = i3;
         j = i1;
         aint1[l] = i1;
      }

      j = 32 - i;
      k = 0;
      l = 0;

      int i2;
      for (int j2 = i2 = 0; j2 < aint1.length; k -= 16) {
         int j1 = aint1[i2];
         int k2 = k;

         while (k2 < 16) {
            int k1;
            if (((k1 = j1 >>> k) & 1) == l) {
               k2 = ++k;
            } else {
               int l1;
               l = (l1 = (k1 | 1) << j) >>> 31;
               abyte[(i2 << 4) + k] = (byte)(l1 >> j);
               k2 = k += i;
            }
         }

         j2 = ++i2;
      }
   }
}
