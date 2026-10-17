package com.spire.presentation.packages;

public abstract class sprcgh {
   private static final long spr_u2031_ = 4294967295L;

   public static void spr_u2583__u203B_/* $VF was: spr▃※ */(int[] aint, int[] aint1) {
      int i;
      for (int j1 = i = 0; j1 < 8; j1 = i) {
         long j;
         long k = j = aint[0] & 4294967295L;

         int l;
         for (int i1 = l = 1; i1 < 8; i1 = l) {
            k += j * (aint1[l] & 4294967295L) + (aint[l] & 4294967295L);
            aint[l - 1] = (int)k;
            l++;
            k >>>= 32;
         }

         int k1 = (int)k;
         i++;
         aint[7] = k1;
      }

      if (sprmeh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint, aint1)) {
         sprmeh.spr_u2555__u2042_/* $VF was: spr╕⁂ */(aint, aint1, aint);
      }
   }

   public static void spr_u203B__u203C_/* $VF was: spr※‼ */(int[] aint, int[] aint1, int[] aint2, int[] aint3) {
      int i = 0;
      long j = aint1[0] & 4294967295L;

      int k;
      for (int l2 = k = 0; l2 < 8; l2 = k) {
         long l;
         long i1;
         long j1 = (i1 = (l = aint[k] & 4294967295L) * j + (aint2[0] & 4294967295L)) & 4294967295L;
         i1 = (i1 >>> 32) + j1;

         int k1;
         for (int j2 = k1 = 1; j2 < 8; j2 = k1) {
            long l1 = l * (aint1[k1] & 4294967295L);
            long i2 = j1 * (aint3[k1] & 4294967295L);
            i1 += (l1 & 4294967295L) + (i2 & 4294967295L) + (aint2[k1] & 4294967295L);
            aint2[k1 - 1] = (int)i1;
            long k2 = (i1 >>> 32) + (l1 >>> 32);
            k1++;
            i1 = k2 + (i2 >>> 32);
         }

         i1 += i & 4294967295L;
         aint2[7] = (int)i1;
         k++;
         i = (int)(i1 >>> 32);
      }

      if (i != 0 || sprmeh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint2, aint3)) {
         sprmeh.spr_u2555__u2042_/* $VF was: spr╕⁂ */(aint2, aint3, aint2);
      }
   }

   public static void spr_u258F__u203C_/* $VF was: spr▏‼ */(int[] aint, int[] aint1, int[] aint2, int[] aint3, int i) {
      int j = 0;
      long k = aint1[0] & 4294967295L;

      int l;
      for (int k3 = l = 0; k3 < 8; k3 = l) {
         long i1 = aint2[0] & 4294967295L;
         long j1;
         long k1;
         long l1;
         long i2;
         long j2 = (i2 = (int)(l1 = ((k1 = (j1 = aint[l] & 4294967295L) * k) & 4294967295L) + i1) * i & 4294967295L) * (aint3[0] & 4294967295L);
         long l2;
         l1 = ((l2 = l1 + (j2 & 4294967295L)) >>> 32) + (k1 >>> 32) + (j2 >>> 32);

         int k2;
         for (int i3 = k2 = 1; i3 < 8; i3 = k2) {
            k1 = j1 * (aint1[k2] & 4294967295L);
            j2 = i2 * (aint3[k2] & 4294967295L);
            l1 += (k1 & 4294967295L) + (j2 & 4294967295L) + (aint2[k2] & 4294967295L);
            aint2[k2 - 1] = (int)l1;
            long j3 = (l1 >>> 32) + (k1 >>> 32);
            k2++;
            l1 = j3 + (j2 >>> 32);
         }

         l1 += j & 4294967295L;
         aint2[7] = (int)l1;
         l++;
         j = (int)(l1 >>> 32);
      }

      if (j != 0 || sprmeh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint2, aint3)) {
         sprmeh.spr_u2555__u2042_/* $VF was: spr╕⁂ */(aint2, aint3, aint2);
      }
   }

   public static int spr_u2595__u203C_/* $VF was: spr▕‼ */(int i) {
      int j = i;
      j *= 2 - i * j;
      j *= 2 - i * j;
      j *= 2 - i * j;
      int k;
      return k = j * (2 - i * j);
   }

   public static void spr_u258F__u203B_/* $VF was: spr▏※ */(int[] aint, int[] aint1, int i) {
      int j;
      for (int l1 = j = 0; l1 < 8; l1 = j) {
         int k;
         long l;
         long i1 = (l = (k = aint[0]) * i & 4294967295L) * (aint1[0] & 4294967295L) + (k & 4294967295L) >>> 32;

         int j1;
         for (int k1 = j1 = 1; k1 < 8; k1 = j1) {
            i1 += l * (aint1[j1] & 4294967295L) + (aint[j1] & 4294967295L);
            aint[j1 - 1] = (int)i1;
            j1++;
            i1 >>>= 32;
         }

         int i2 = (int)i1;
         j++;
         aint[7] = i2;
      }

      if (sprmeh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint, aint1)) {
         sprmeh.spr_u2555__u2042_/* $VF was: spr╕⁂ */(aint, aint1, aint);
      }
   }
}
