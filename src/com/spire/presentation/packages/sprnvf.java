package com.spire.presentation.packages;

public class sprnvf {
   public byte[] spr_u2026_;
   private long[] spr_u203C_;
   public long[] spr_u201D_;
   public long spr_u2031_;

   public sprnvf() {
      long[] along1 = new long[24];
      boolean flag2 = true;
      along1[0] = 1L;
      along1[1] = 32898L;
      along1[2] = -9223372036854742902L;
      along1[3] = -9223372034707259392L;
      along1[4] = 32907L;
      along1[5] = 2147483649L;
      along1[6] = -9223372034707259263L;
      along1[7] = -9223372036854743031L;
      along1[8] = 138L;
      along1[9] = 136L;
      along1[10] = 2147516425L;
      along1[11] = 2147483658L;
      along1[12] = 2147516555L;
      along1[13] = -9223372036854775669L;
      along1[14] = -9223372036854742903L;
      along1[15] = -9223372036854743037L;
      along1[16] = -9223372036854743038L;
      along1[17] = -9223372036854775680L;
      along1[18] = 32778L;
      along1[19] = -9223372034707292150L;
      along1[20] = -9223372034707259263L;
      along1[21] = -9223372036854742912L;
      along1[22] = 2147483649L;
      along1[23] = -9223372034707259384L;
      this.spr_u203C_ = along1;
      long[] along = new long[25];
      boolean flag1 = true;
      this.spr_u201D_ = along;
      byte[] abyte = new byte[200];
      boolean flag = true;
      this.spr_u2026_ = abyte;
      this.spr_u2031_ = 0L;
   }

   public void spr_u2593__u224C_/* $VF was: spr▓≌ */(byte[] abyte, int i, int j) {
      int l = i;
      int k = (int)this.spr_u2031_;

      while (j > 0) {
         if (k == 136) {
            this.spr_u2542__u224C_/* $VF was: spr╂≌ */(this.spr_u201D_);
            k = 0;
         }

         int i1;
         if ((i1 = 136 - k) > j) {
            i1 = j;
         }

         j -= i1;
         int j1 = i1;

         while (true) {
            i1--;
            if (j1 <= 0) {
               break;
            }

            int k1 = l++;
            byte b0 = (byte)(this.spr_u201D_[k >> 3] >>> ((k & 7) << 3));
            k++;
            abyte[k1] = b0;
            j1 = i1;
         }
      }

      this.spr_u2031_ = k;
   }

   public void spr_u2542__u224C_/* $VF was: spr╂≌ */(long[] along) {
      byte b1 = 0;
      along[1] = ~along[1];
      along[2] = ~along[2];
      along[8] = ~along[8];
      along[12] = ~along[12];
      along[17] = ~along[17];
      along[20] = ~along[20];

      for (byte b0 = 0; b1 < 24; b1 = b0) {
         long j1 = along[1] ^ along[6];
         long k1 = along[11] ^ along[16];
         long j4;
         j1 = (j4 = j1 ^ along[21] ^ k1) << 1 | j4 >>> 63;
         long l1 = along[4] ^ along[9];
         long i2 = along[14] ^ along[19];
         j1 ^= along[24];
         l1 ^= i2;
         long i = j1 ^ l1;
         j1 = along[2] ^ along[7];
         k1 = along[12] ^ along[17];
         long k4;
         j1 = (k4 = j1 ^ along[22] ^ k1) << 1 | k4 >>> 63;
         l1 = along[0] ^ along[5];
         i2 = along[10] ^ along[15];
         j1 ^= along[20];
         l1 ^= i2;
         long j = j1 ^ l1;
         j1 = along[3] ^ along[8];
         k1 = along[13] ^ along[18];
         long l4;
         j1 = (l4 = j1 ^ along[23] ^ k1) << 1 | l4 >>> 63;
         l1 = along[1] ^ along[6];
         i2 = along[11] ^ along[16];
         j1 ^= along[21];
         l1 ^= i2;
         long k = j1 ^ l1;
         j1 = along[4] ^ along[9];
         k1 = along[14] ^ along[19];
         long i5;
         j1 = (i5 = j1 ^ along[24] ^ k1) << 1 | i5 >>> 63;
         l1 = along[2] ^ along[7];
         i2 = along[12] ^ along[17];
         j1 ^= along[22];
         l1 ^= i2;
         long l = j1 ^ l1;
         j1 = along[0] ^ along[5];
         k1 = along[10] ^ along[15];
         long j5;
         j1 = (j5 = j1 ^ along[20] ^ k1) << 1 | j5 >>> 63;
         l1 = along[3] ^ along[8];
         i2 = along[13] ^ along[18];
         j1 ^= along[23];
         l1 ^= i2;
         long i1 = j1 ^ l1;
         along[0] ^= i;
         along[5] ^= i;
         along[10] ^= i;
         along[15] ^= i;
         along[20] ^= i;
         along[1] ^= j;
         along[6] ^= j;
         along[11] ^= j;
         along[16] ^= j;
         along[21] ^= j;
         along[2] ^= k;
         along[7] ^= k;
         along[12] ^= k;
         along[17] ^= k;
         along[22] ^= k;
         along[3] ^= l;
         along[8] ^= l;
         along[13] ^= l;
         along[18] ^= l;
         along[23] ^= l;
         along[4] ^= i1;
         along[9] ^= i1;
         along[14] ^= i1;
         along[19] ^= i1;
         along[24] ^= i1;
         along[5] = along[5] << 36 | along[5] >>> 28;
         along[10] = along[10] << 3 | along[10] >>> 61;
         along[15] = along[15] << 41 | along[15] >>> 23;
         along[20] = along[20] << 18 | along[20] >>> 46;
         along[1] = along[1] << 1 | along[1] >>> 63;
         along[6] = along[6] << 44 | along[6] >>> 20;
         along[11] = along[11] << 10 | along[11] >>> 54;
         along[16] = along[16] << 45 | along[16] >>> 19;
         along[21] = along[21] << 2 | along[21] >>> 62;
         along[2] = along[2] << 62 | along[2] >>> 2;
         along[7] = along[7] << 6 | along[7] >>> 58;
         along[12] = along[12] << 43 | along[12] >>> 21;
         along[17] = along[17] << 15 | along[17] >>> 49;
         along[22] = along[22] << 61 | along[22] >>> 3;
         along[3] = along[3] << 28 | along[3] >>> 36;
         along[8] = along[8] << 55 | along[8] >>> 9;
         along[13] = along[13] << 25 | along[13] >>> 39;
         along[18] = along[18] << 21 | along[18] >>> 43;
         along[23] = along[23] << 56 | along[23] >>> 8;
         along[4] = along[4] << 27 | along[4] >>> 37;
         along[9] = along[9] << 20 | along[9] >>> 44;
         along[14] = along[14] << 39 | along[14] >>> 25;
         along[19] = along[19] << 8 | along[19] >>> 56;
         along[24] = along[24] << 14 | along[24] >>> 50;
         long i4 = ~along[12];
         long k2 = along[6] | along[12];
         long l2 = along[0] ^ k2;
         k2 = i4 | along[18];
         long i3 = along[6] ^ k2;
         k2 = along[18] & along[24];
         long j3 = along[12] ^ k2;
         k2 = along[24] | along[0];
         long k3 = along[18] ^ k2;
         k2 = along[0] & along[6];
         long l3 = along[24] ^ k2;
         along[0] = l2;
         along[6] = i3;
         along[12] = j3;
         along[18] = k3;
         along[24] = l3;
         i4 = ~along[22];
         k2 = along[9] | along[10];
         l2 = along[3] ^ k2;
         k2 = along[10] & along[16];
         i3 = along[9] ^ k2;
         k2 = along[16] | i4;
         j3 = along[10] ^ k2;
         k2 = along[22] | along[3];
         k3 = along[16] ^ k2;
         k2 = along[3] & along[9];
         l3 = along[22] ^ k2;
         along[3] = l2;
         along[9] = i3;
         along[10] = j3;
         along[16] = k3;
         along[22] = l3;
         i4 = ~along[19];
         k2 = along[7] | along[13];
         l2 = along[1] ^ k2;
         k2 = along[13] & along[19];
         i3 = along[7] ^ k2;
         k2 = i4 & along[20];
         j3 = along[13] ^ k2;
         k2 = along[20] | along[1];
         k3 = i4 ^ k2;
         k2 = along[1] & along[7];
         l3 = along[20] ^ k2;
         along[1] = l2;
         along[7] = i3;
         along[13] = j3;
         along[19] = k3;
         along[20] = l3;
         i4 = ~along[17];
         k2 = along[5] & along[11];
         l2 = along[4] ^ k2;
         k2 = along[11] | along[17];
         i3 = along[5] ^ k2;
         k2 = i4 | along[23];
         j3 = along[11] ^ k2;
         k2 = along[23] & along[4];
         k3 = i4 ^ k2;
         k2 = along[4] | along[5];
         l3 = along[23] ^ k2;
         along[4] = l2;
         along[5] = i3;
         along[11] = j3;
         along[17] = k3;
         along[23] = l3;
         k2 = (i4 = ~along[8]) & along[14];
         l2 = along[2] ^ k2;
         k2 = along[14] | along[15];
         i3 = i4 ^ k2;
         k2 = along[15] & along[21];
         j3 = along[14] ^ k2;
         k2 = along[21] | along[2];
         k3 = along[15] ^ k2;
         k2 = along[2] & along[8];
         l3 = along[21] ^ k2;
         along[2] = l2;
         along[8] = i3;
         along[14] = j3;
         along[15] = k3;
         along[21] = l3;
         along[0] ^= this.spr_u203C_[b0 + 0];
         j1 = along[6] ^ along[9];
         k1 = along[7] ^ along[5];
         long k5;
         j1 = (k5 = j1 ^ along[8] ^ k1) << 1 | k5 >>> 63;
         l1 = along[24] ^ along[22];
         i2 = along[20] ^ along[23];
         j1 ^= along[21];
         l1 ^= i2;
         i = j1 ^ l1;
         j1 = along[12] ^ along[10];
         k1 = along[13] ^ along[11];
         long l5;
         j1 = (l5 = j1 ^ along[14] ^ k1) << 1 | l5 >>> 63;
         l1 = along[0] ^ along[3];
         i2 = along[1] ^ along[4];
         j1 ^= along[2];
         l1 ^= i2;
         j = j1 ^ l1;
         j1 = along[18] ^ along[16];
         k1 = along[19] ^ along[17];
         long i6;
         j1 = (i6 = j1 ^ along[15] ^ k1) << 1 | i6 >>> 63;
         l1 = along[6] ^ along[9];
         i2 = along[7] ^ along[5];
         j1 ^= along[8];
         l1 ^= i2;
         k = j1 ^ l1;
         j1 = along[24] ^ along[22];
         k1 = along[20] ^ along[23];
         long j6;
         j1 = (j6 = j1 ^ along[21] ^ k1) << 1 | j6 >>> 63;
         l1 = along[12] ^ along[10];
         i2 = along[13] ^ along[11];
         j1 ^= along[14];
         l1 ^= i2;
         l = j1 ^ l1;
         j1 = along[0] ^ along[3];
         k1 = along[1] ^ along[4];
         long k6;
         j1 = (k6 = j1 ^ along[2] ^ k1) << 1 | k6 >>> 63;
         l1 = along[18] ^ along[16];
         i2 = along[19] ^ along[17];
         j1 ^= along[15];
         l1 ^= i2;
         i1 = j1 ^ l1;
         along[0] ^= i;
         along[3] ^= i;
         along[1] ^= i;
         along[4] ^= i;
         along[2] ^= i;
         along[6] ^= j;
         along[9] ^= j;
         along[7] ^= j;
         along[5] ^= j;
         along[8] ^= j;
         along[12] ^= k;
         along[10] ^= k;
         along[13] ^= k;
         along[11] ^= k;
         along[14] ^= k;
         along[18] ^= l;
         along[16] ^= l;
         along[19] ^= l;
         along[17] ^= l;
         along[15] ^= l;
         along[24] ^= i1;
         along[22] ^= i1;
         along[20] ^= i1;
         along[23] ^= i1;
         along[21] ^= i1;
         along[3] = along[3] << 36 | along[3] >>> 28;
         along[1] = along[1] << 3 | along[1] >>> 61;
         along[4] = along[4] << 41 | along[4] >>> 23;
         along[2] = along[2] << 18 | along[2] >>> 46;
         along[6] = along[6] << 1 | along[6] >>> 63;
         along[9] = along[9] << 44 | along[9] >>> 20;
         along[7] = along[7] << 10 | along[7] >>> 54;
         along[5] = along[5] << 45 | along[5] >>> 19;
         along[8] = along[8] << 2 | along[8] >>> 62;
         along[12] = along[12] << 62 | along[12] >>> 2;
         along[10] = along[10] << 6 | along[10] >>> 58;
         along[13] = along[13] << 43 | along[13] >>> 21;
         along[11] = along[11] << 15 | along[11] >>> 49;
         along[14] = along[14] << 61 | along[14] >>> 3;
         along[18] = along[18] << 28 | along[18] >>> 36;
         along[16] = along[16] << 55 | along[16] >>> 9;
         along[19] = along[19] << 25 | along[19] >>> 39;
         along[17] = along[17] << 21 | along[17] >>> 43;
         along[15] = along[15] << 56 | along[15] >>> 8;
         along[24] = along[24] << 27 | along[24] >>> 37;
         along[22] = along[22] << 20 | along[22] >>> 44;
         along[20] = along[20] << 39 | along[20] >>> 25;
         along[23] = along[23] << 8 | along[23] >>> 56;
         along[21] = along[21] << 14 | along[21] >>> 50;
         i4 = ~along[13];
         k2 = along[9] | along[13];
         l2 = along[0] ^ k2;
         k2 = i4 | along[17];
         i3 = along[9] ^ k2;
         k2 = along[17] & along[21];
         j3 = along[13] ^ k2;
         k2 = along[21] | along[0];
         k3 = along[17] ^ k2;
         k2 = along[0] & along[9];
         l3 = along[21] ^ k2;
         along[0] = l2;
         along[9] = i3;
         along[13] = j3;
         along[17] = k3;
         along[21] = l3;
         i4 = ~along[14];
         k2 = along[22] | along[1];
         l2 = along[18] ^ k2;
         k2 = along[1] & along[5];
         i3 = along[22] ^ k2;
         k2 = along[5] | i4;
         j3 = along[1] ^ k2;
         k2 = along[14] | along[18];
         k3 = along[5] ^ k2;
         k2 = along[18] & along[22];
         l3 = along[14] ^ k2;
         along[18] = l2;
         along[22] = i3;
         along[1] = j3;
         along[5] = k3;
         along[14] = l3;
         i4 = ~along[23];
         k2 = along[10] | along[19];
         l2 = along[6] ^ k2;
         k2 = along[19] & along[23];
         i3 = along[10] ^ k2;
         k2 = i4 & along[2];
         j3 = along[19] ^ k2;
         k2 = along[2] | along[6];
         k3 = i4 ^ k2;
         k2 = along[6] & along[10];
         l3 = along[2] ^ k2;
         along[6] = l2;
         along[10] = i3;
         along[19] = j3;
         along[23] = k3;
         along[2] = l3;
         i4 = ~along[11];
         k2 = along[3] & along[7];
         l2 = along[24] ^ k2;
         k2 = along[7] | along[11];
         i3 = along[3] ^ k2;
         k2 = i4 | along[15];
         j3 = along[7] ^ k2;
         k2 = along[15] & along[24];
         k3 = i4 ^ k2;
         k2 = along[24] | along[3];
         l3 = along[15] ^ k2;
         along[24] = l2;
         along[3] = i3;
         along[7] = j3;
         along[11] = k3;
         along[15] = l3;
         k2 = (i4 = ~along[16]) & along[20];
         l2 = along[12] ^ k2;
         k2 = along[20] | along[4];
         i3 = i4 ^ k2;
         k2 = along[4] & along[8];
         j3 = along[20] ^ k2;
         k2 = along[8] | along[12];
         k3 = along[4] ^ k2;
         k2 = along[12] & along[16];
         l3 = along[8] ^ k2;
         along[12] = l2;
         along[16] = i3;
         along[20] = j3;
         along[4] = k3;
         along[8] = l3;
         along[0] ^= this.spr_u203C_[b0 + 1];
         long j2 = along[5];
         along[5] = along[18];
         along[18] = along[11];
         along[11] = along[10];
         along[10] = along[6];
         along[6] = along[22];
         along[22] = along[20];
         along[20] = along[12];
         along[12] = along[19];
         along[19] = along[15];
         along[15] = along[24];
         along[24] = along[8];
         along[8] = j2;
         j2 = along[1];
         along[1] = along[9];
         along[9] = along[14];
         along[14] = along[2];
         along[2] = along[13];
         along[13] = along[23];
         along[23] = along[4];
         along[4] = along[21];
         along[21] = along[16];
         along[16] = along[3];
         along[3] = along[17];
         along[17] = along[7];
         b0 += 2;
         along[7] = j2;
      }

      along[1] = ~along[1];
      along[2] = ~along[2];
      along[8] = ~along[8];
      along[12] = ~along[12];
      along[17] = ~along[17];
      along[20] = ~along[20];
   }

   public void spr_u2508__u224C_/* $VF was: spr┈≌ */() {
      int j = 0;
      this.spr_u2031_ = 0L;

      for (int i = 0; j < this.spr_u201D_.length; j = i) {
         this.spr_u201D_[i++] = 0L;
      }
   }

   public void spr_u2551__u224C_/* $VF was: spr║≌ */() {
      int i = (int)this.spr_u2031_;
      this.spr_u201D_[i >> 3] = this.spr_u201D_[i >> 3] ^ 31L << ((i & 7) << 3);
      this.spr_u201D_[16] = this.spr_u201D_[16] ^ Long.MIN_VALUE;
      this.spr_u2031_ = 136L;
   }

   public void spr_u2446__u224C_/* $VF was: spr⑆≌ */(byte[] abyte, int i, int j) {
      long k = this.spr_u2031_;

      while (j > 0) {
         long l;
         if ((l = 136L - k) > j) {
            l = j;
         }

         long i1;
         for (long k1 = i1 = 0L; k1 < l; k1 = ++i1) {
            long j1 = i1 + k;
            this.spr_u201D_[(int)(j1 >> 3)] = this.spr_u201D_[(int)(j1 >> 3)] ^ (abyte[i + (int)i1] & 255L) << (int)((j1 & 7L) << 3);
         }

         k += l;
         i = (int)(i + l);
         j = (int)(j - l);
         if (k == 136L) {
            this.spr_u2542__u224C_/* $VF was: spr╂≌ */(this.spr_u201D_);
            k = 0L;
         }
      }

      this.spr_u2031_ = k;
   }
}
