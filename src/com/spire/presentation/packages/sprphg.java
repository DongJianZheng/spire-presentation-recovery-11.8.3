package com.spire.presentation.packages;

public abstract class sprphg {
   public final int spr_u2026_;
   public final int spr_u203C_;
   private static final long[] spr_u201D_;
   public final int spr_u2031_;

   static {
      long[] along = new long[6];
      boolean flag = true;
      along[0] = 6148914691236517205L;
      along[1] = 3689348814741910323L;
      along[2] = 1085102592571150095L;
      along[3] = 71777214294589695L;
      along[4] = 281470681808895L;
      along[5] = 4294967295L;
      spr_u201D_ = along;
   }

   public abstract void spr_u251B__u2327_/* $VF was: spr┛⌧ */(short[] ashort, byte[] abyte);

   public static void spr_u244A__u2327_/* $VF was: spr⑊⌧ */(long[] along, long[] along1, int i) {
      System.arraycopy(along1, i, along, i, 64);
      int j = 5;

      do {
         long k = spr_u201D_[j];
         int l = 1 << j;

         int i1;
         int j1;
         for (int k7 = i1 = i; k7 < i + 64; k7 = i1 += l * 2) {
            for (int j6 = j1 = i1; j6 < i1 + l; j6 = j1) {
               long k1 = along[j1 + 0];
               long l1 = along[j1 + 1];
               long i2 = along[j1 + 2];
               long j2 = along[j1 + 3];
               long k2 = along[j1 + l + 0];
               long l2 = along[j1 + l + 1];
               long i3 = along[j1 + l + 2];
               long j3 = along[j1 + l + 3];
               long k3 = (k1 >>> l ^ k2) & k;
               long l3 = (l1 >>> l ^ l2) & k;
               long i4 = (i2 >>> l ^ i3) & k;
               long j4 = (j2 >>> l ^ j3) & k;
               along[j1 + 0] = k1 ^ k3 << l;
               along[j1 + 1] = l1 ^ l3 << l;
               along[j1 + 2] = i2 ^ i4 << l;
               along[j1 + 3] = j2 ^ j4 << l;
               along[j1 + l + 0] = k2 ^ k3;
               along[j1 + l + 1] = l2 ^ l3;
               along[j1 + l + 2] = i3 ^ i4;
               int l7 = j1 + l + 3;
               long i8 = j3 ^ j4;
               j1 += 4;
               along[l7] = i8;
            }
         }
      } while (--j >= 2);

      do {
         long k4 = spr_u201D_[j];
         int l4 = 1 << j;

         int i5;
         int j5;
         for (int k6 = i5 = i; k6 < i + 64; k6 = i5 += l4 * 2) {
            for (int l6 = j5 = i5; l6 < i5 + l4; l6 = j5) {
               long k5 = along[j5 + 0];
               long l5 = along[j5 + l4];
               long i6 = (k5 >>> l4 ^ l5) & k4;
               along[j5 + 0] = k5 ^ i6 << l4;
               int i7 = j5 + l4;
               long j7 = l5 ^ i6;
               j5++;
               along[i7] = j7;
            }
         }
      } while (--j >= 0);
   }

   public sprphg(int i, int j, int k) {
      this.spr_u2026_ = i;
      this.spr_u203C_ = j;
      this.spr_u2031_ = k;
   }

   public static void spr_u2595__u2327_/* $VF was: spr▕⌧ */(long[] along, long[] along1) {
      spr_u244A__u2327_/* $VF was: spr⑊⌧ */(along, along1, 0);
   }
}
