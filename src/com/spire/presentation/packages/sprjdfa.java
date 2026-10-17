package com.spire.presentation.packages;

public final class sprjdfa {
   public static final long spr_u203C_ = 1L;
   private static final int spr_u201D_ = 5552;
   private static final long spr_u2031_ = 65521L;

   public static long spr_u222C__u2505_/* $VF was: spr∬┅ */(long i, byte[] abyte, int j, int k) {
      if (abyte == null) {
         return 1L;
      }

      long l = i & 4294967295L & 65535L;
      long i1 = (i & 4294967295L) >> 16 & 65535L;

      for (int k10 = k; k10 > 0; k10 = k) {
         int j1 = k < 5552 ? k : 5552;
         k -= j1;

         for (int j5 = j1; j5 >= 16; j5 = j1) {
            long k5 = l & 4294967295L;
            int l10 = abyte[j] & 255;
            j++;
            long k1 = k5 + l10;
            i1 = (i1 & 4294967295L) + (k1 & 4294967295L);
            long l5 = k1 & 4294967295L;
            l10 = abyte[j] & 255;
            j++;
            long l1 = l5 + l10;
            i1 = (i1 & 4294967295L) + (l1 & 4294967295L);
            long i6 = l1 & 4294967295L;
            l10 = abyte[j] & 255;
            j++;
            long i2 = i6 + l10;
            i1 = (i1 & 4294967295L) + (i2 & 4294967295L);
            long j6 = i2 & 4294967295L;
            l10 = abyte[j] & 255;
            j++;
            long j2 = j6 + l10;
            i1 = (i1 & 4294967295L) + (j2 & 4294967295L);
            long k6 = j2 & 4294967295L;
            l10 = abyte[j] & 255;
            j++;
            long k2 = k6 + l10;
            i1 = (i1 & 4294967295L) + (k2 & 4294967295L);
            long l6 = k2 & 4294967295L;
            l10 = abyte[j] & 255;
            j++;
            long l2 = l6 + l10;
            i1 = (i1 & 4294967295L) + (l2 & 4294967295L);
            long i7 = l2 & 4294967295L;
            l10 = abyte[j] & 255;
            j++;
            long i3 = i7 + l10;
            i1 = (i1 & 4294967295L) + (i3 & 4294967295L);
            long j7 = i3 & 4294967295L;
            l10 = abyte[j] & 255;
            j++;
            long j3 = j7 + l10;
            i1 = (i1 & 4294967295L) + (j3 & 4294967295L);
            long k7 = j3 & 4294967295L;
            l10 = abyte[j] & 255;
            j++;
            long k3 = k7 + l10;
            i1 = (i1 & 4294967295L) + (k3 & 4294967295L);
            long l7 = k3 & 4294967295L;
            l10 = abyte[j] & 255;
            j++;
            long l3 = l7 + l10;
            i1 = (i1 & 4294967295L) + (l3 & 4294967295L);
            long i8 = l3 & 4294967295L;
            l10 = abyte[j] & 255;
            j++;
            long i4 = i8 + l10;
            i1 = (i1 & 4294967295L) + (i4 & 4294967295L);
            long j8 = i4 & 4294967295L;
            l10 = abyte[j] & 255;
            j++;
            long j4 = j8 + l10;
            i1 = (i1 & 4294967295L) + (j4 & 4294967295L);
            long k8 = j4 & 4294967295L;
            l10 = abyte[j] & 255;
            j++;
            long k4 = k8 + l10;
            i1 = (i1 & 4294967295L) + (k4 & 4294967295L);
            long l8 = k4 & 4294967295L;
            l10 = abyte[j] & 255;
            j++;
            long l4 = l8 + l10;
            i1 = (i1 & 4294967295L) + (l4 & 4294967295L);
            long i9 = l4 & 4294967295L;
            l10 = abyte[j] & 255;
            j++;
            long i5 = i9 + l10;
            i1 = (i1 & 4294967295L) + (i5 & 4294967295L);
            long j9 = i5 & 4294967295L;
            l10 = abyte[j] & 255;
            j++;
            l = j9 + l10;
            long k9 = i1 & 4294967295L;
            j1 -= 16;
            i1 = k9 + (l & 4294967295L);
         }

         if (j1 != 0) {
            do {
               long l9 = l & 4294967295L;
               int j10 = abyte[j] & 255;
               j++;
               l = l9 + j10;
               long i10 = i1 & 4294967295L;
               j1--;
               i1 = i10 + (l & 4294967295L);
            } while (j1 != 0);
         }

         l = (l & 4294967295L) % 65521L;
         i1 = (i1 & 4294967295L) % 65521L;
      }

      return i1 << 16 & 4294967295L | l & 4294967295L;
   }
}
