package com.spire.presentation.packages;

@sprtea
public class spryfn {
   private static final int spr_u203C_ = 65521;
   private static final int spr_u201D_ = 3800;
   private static final int spr_u2031_ = 16;

   public static long spr_u258F__u2503_/* $VF was: spr▏┃ */(byte[] abyte, int i, int j) {
      long k = 1L;
      long[] along1 = new long[1];
      boolean flag = true;
      along1[0] = k;
      long[] along = along1;
      spr_u251B__u2504_/* $VF was: spr┛┄ */(along, abyte, i, j);
      return k = along[0];
   }

   public static void spr_u251B__u2504_/* $VF was: spr┛┄ */(long[] along, byte[] abyte, int i, int j) {
      long k;
      long l = (k = along[0]) & 4294967295L & 65535L;
      long i1 = (k & 4294967295L) >> 16;

      for (int l1 = j; l1 > 0; l1 = j) {
         int j1 = Math.min(j, 3800);
         j -= j1;

         while (--j1 >= 0) {
            long k1 = l & 4294967295L;
            int i2 = abyte[i] & 255;
            i++;
            l = k1 + (i2 & 127 & 4294967295L);
            i1 = (i1 & 4294967295L) + (l & 4294967295L);
         }

         l = (l & 4294967295L) % 65521L;
         i1 = (i1 & 4294967295L) % 65521L;
      }

      k = i1 << 16 & 4294967295L | l & 4294967295L;
      along[0] = k & 4294967295L;
   }
}
