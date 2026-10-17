package com.spire.presentation.packages;

public class sprsnq {
   public static long spr_u203C__u252C_/* $VF was: spr‼┬ */(long i, long j) {
      int k = 1;
      if (i < 0L) {
         i = -i;
         k = -1;
      }

      if (j < 0L) {
         j = -j;
         k = -k;
      }

      long l;
      int i1;
      if (j == 0L) {
         l = 2147483647L;
         i1 = k;
      } else {
         l = ((i << 16) + (j >> 1)) / j;
         i1 = k;
      }

      return i1 < 0 ? -l : l;
   }

   public static long spr_u2527__u252C_/* $VF was: spr┧┬ */(long i) {
      return spr_u222D__u252C_/* $VF was: spr∭┬ */(i + 32L);
   }

   public static long spr_u2510__u252C_/* $VF was: spr┐┬ */(long i) {
      return spr_u222D__u252C_/* $VF was: spr∭┬ */(i + 63L);
   }

   public static long spr_u258B__u252D_/* $VF was: spr▋┭ */(long i, long j) {
      int k = 1;
      if (i < 0L) {
         i = -i;
         k = -1;
      }

      if (j < 0L) {
         j = -j;
         k = -k;
      }

      long l = i * j + 32768L >> 16;
      return k > 0 ? l : -l;
   }

   public static long spr_u2587__u252D_/* $VF was: spr▇┭ */(long i, long j) {
      return spr_u2551__u252D_/* $VF was: spr║┭ */((i & 4294967295L) + ((j & 4294967295L) - 1L), j);
   }

   public static long spr_u2551__u252D_/* $VF was: spr║┭ */(long i, long j) {
      return i & 4294967295L & ~((j & 4294967295L) - 1L);
   }

   public static long spr_u222D__u252C_/* $VF was: spr∭┬ */(long i) {
      return i & -64L;
   }
}
