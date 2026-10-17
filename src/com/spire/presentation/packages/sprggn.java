package com.spire.presentation.packages;

@sprtea
public final class sprggn {
   private static int spr_u201D_ = 65521;
   private static int spr_u2031_ = 5552;

   @sprtea
   public static long spr_u222C__u2505_/* $VF was: spr∬┅ */(long i, byte[] abyte, int j, int k) {
      if (abyte == null) {
         return 1L;
      }

      long l = i & 65535L;
      long i1 = i >> 16 & 65535L;

      int k1;
      for (int i6 = k1 = k; i6 > 0; i6 = k1) {
         int j1 = k1 < spr_u2031_ ? k1 : spr_u2031_;
         k1 -= j1;

         for (int k5 = j1; k5 >= 16; k5 = j1) {
            int j6 = abyte[j] & 255;
            j++;
            long l1 = l + (j6 & 0xFF);
            i1 += l1;
            j6 = abyte[j] & 255;
            j++;
            long i2 = l1 + (j6 & 0xFF);
            i1 += i2;
            j6 = abyte[j] & 255;
            j++;
            long j2 = i2 + (j6 & 0xFF);
            i1 += j2;
            j6 = abyte[j] & 255;
            j++;
            long k2 = j2 + (j6 & 0xFF);
            i1 += k2;
            j6 = abyte[j] & 255;
            j++;
            long l2 = k2 + (j6 & 0xFF);
            i1 += l2;
            j6 = abyte[j] & 255;
            j++;
            long i3 = l2 + (j6 & 0xFF);
            i1 += i3;
            j6 = abyte[j] & 255;
            j++;
            long j3 = i3 + (j6 & 0xFF);
            i1 += j3;
            j6 = abyte[j] & 255;
            j++;
            long k3 = j3 + (j6 & 0xFF);
            i1 += k3;
            j6 = abyte[j] & 255;
            j++;
            long l3 = k3 + (j6 & 0xFF);
            i1 += l3;
            j6 = abyte[j] & 255;
            j++;
            long i4 = l3 + (j6 & 0xFF);
            i1 += i4;
            j6 = abyte[j] & 255;
            j++;
            long j4 = i4 + (j6 & 0xFF);
            i1 += j4;
            j6 = abyte[j] & 255;
            j++;
            long k4 = j4 + (j6 & 0xFF);
            i1 += k4;
            j6 = abyte[j] & 255;
            j++;
            long l4 = k4 + (j6 & 0xFF);
            i1 += l4;
            j6 = abyte[j] & 255;
            j++;
            long i5 = l4 + (j6 & 0xFF);
            i1 += i5;
            j6 = abyte[j] & 255;
            j++;
            long j5 = i5 + (j6 & 0xFF);
            i1 += j5;
            j6 = abyte[j] & 255;
            j++;
            l = j5 + (j6 & 0xFF);
            j1 -= 16;
            i1 += l;
         }

         if (j1 != 0) {
            do {
               int l5 = abyte[j] & 255;
               j++;
               l += l5 & 0xFF;
               j1--;
               i1 += l;
            } while (j1 != 0);
         }

         l %= spr_u201D_;
         i1 %= spr_u201D_;
      }

      return i1 << 16 | l;
   }
}
