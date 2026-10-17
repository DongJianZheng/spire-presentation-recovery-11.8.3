package com.spire.presentation.packages;

public class sprzgb {
   private int spr_u201D_;
   private sprlc spr_u2031_;

   public int spr_u2539__u203B_/* $VF was: spr┹※ */(int i) {
      int j = 1;

      byte b0;
      for (byte b1 = b0 = 2; b1 < i; b1 = b0) {
         j++;
         b0 <<= 1;
      }

      return j;
   }

   public sprzgb(sprlc sprlc, int i) {
      this.spr_u201D_ = i;
      this.spr_u2031_ = sprlc;
   }

   public byte[] spr_u2538__u2042_/* $VF was: spr┸⁂ */(byte[] abyte, byte[] abyte1) {
      int i;
      byte[] abyte9 = new byte[i = this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag3 = true;
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      abyte9 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      flag3 = true;
      byte[] abyte2 = abyte9;
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
      int j;
      int k = this.spr_u2539__u203B_/* $VF was: spr┹※ */(((j = ((i << 3) + (this.spr_u201D_ - 1)) / this.spr_u201D_) << this.spr_u201D_) + 1);
      int l = j + (k + this.spr_u201D_ - 1) / this.spr_u201D_;
      int i1 = i * l;
      if (i1 != abyte1.length) {
         return null;
      }

      byte[] abyte8 = new byte[i1];
      byte b0 = 1;
      byte[] abyte3 = abyte8;
      int j1 = 0;
      int k1 = 0;
      if (8 % this.spr_u201D_ == 0) {
         int i2 = 8 / this.spr_u201D_;
         int j2 = (1 << this.spr_u201D_) - 1;
         abyte8 = new byte[i];
         b0 = 1;
         byte[] abyte4 = abyte8;

         int k2;
         int l2;
         for (int l10 = k2 = 0; l10 < abyte2.length; l10 = ++k2) {
            for (int i11 = l2 = 0; i11 < i2; i11 = ++l2) {
               int l1 = abyte2[k2] & j2;
               j1 += l1;
               System.arraycopy(abyte1, k1 * i, abyte4, 0, i);

               for (int j11 = l1; j11 < j2; j11 = l1) {
                  this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte4, 0, abyte4.length);
                  abyte9 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
                  flag3 = true;
                  abyte4 = abyte9;
                  l1++;
                  this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte4, 0);
               }

               System.arraycopy(abyte4, 0, abyte3, k1 * i, i);
               b0 = (byte)(abyte2[k2] >>> this.spr_u201D_);
               k1++;
               abyte2[k2] = b0;
            }
         }

         j1 = (j << this.spr_u201D_) - j1;

         for (int k11 = k2 = 0; k11 < k; k11 = k2 += this.spr_u201D_) {
            int i5;
            int l11 = i5 = j1 & j2;
            System.arraycopy(abyte1, k1 * i, abyte4, 0, i);

            while (l11 < j2) {
               this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte4, 0, abyte4.length);
               abyte9 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
               flag3 = true;
               abyte4 = abyte9;
               i5++;
               this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte4, 0);
               l11 = i5;
            }

            System.arraycopy(abyte4, 0, abyte3, k1 * i, i);
            k1++;
            j1 >>>= this.spr_u201D_;
         }
      } else if (this.spr_u201D_ < 8) {
         int i6 = i / this.spr_u201D_;
         int k6 = (1 << this.spr_u201D_) - 1;
         abyte8 = new byte[i];
         boolean flag = true;
         byte[] abyte6 = abyte8;
         int i3 = 0;

         int j3;
         for (int i12 = j3 = 0; i12 < i6; i12 = ++j3) {
            long i7 = 0L;

            int k3;
            for (int j12 = k3 = 0; j12 < this.spr_u201D_; j12 = ++k3) {
               int i16 = (abyte2[i3] & 255) << (k3 << 3);
               i3++;
               i7 ^= i16;
            }

            for (int k12 = k3 = 0; k12 < 8; k12 = ++k3) {
               int j5 = (int)(i7 & k6);
               j1 += j5;
               int l12 = j5;
               System.arraycopy(abyte1, k1 * i, abyte6, 0, i);

               while (l12 < k6) {
                  this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte6, 0, abyte6.length);
                  abyte9 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
                  flag3 = true;
                  abyte6 = abyte9;
                  j5++;
                  this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte6, 0);
                  l12 = j5;
               }

               System.arraycopy(abyte6, 0, abyte3, k1 * i, i);
               k1++;
               i7 >>>= this.spr_u201D_;
            }
         }

         i6 = i % this.spr_u201D_;
         long j7 = 0L;

         for (int i13 = j3 = 0; i13 < i6; i13 = ++j3) {
            int j16 = (abyte2[i3] & 255) << (j3 << 3);
            i3++;
            j7 ^= j16;
         }

         i6 <<= 3;

         for (int j13 = j3 = 0; j13 < i6; j13 = j3 += this.spr_u201D_) {
            int k5 = (int)(j7 & k6);
            j1 += k5;
            int k13 = k5;
            System.arraycopy(abyte1, k1 * i, abyte6, 0, i);

            while (k13 < k6) {
               this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte6, 0, abyte6.length);
               abyte9 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
               flag3 = true;
               abyte6 = abyte9;
               k5++;
               this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte6, 0);
               k13 = k5;
            }

            System.arraycopy(abyte6, 0, abyte3, k1 * i, i);
            k1++;
            j7 >>>= this.spr_u201D_;
         }

         j1 = (j << this.spr_u201D_) - j1;

         for (int l13 = j3 = 0; l13 < k; l13 = j3 += this.spr_u201D_) {
            int l5;
            int i14 = l5 = j1 & k6;
            System.arraycopy(abyte1, k1 * i, abyte6, 0, i);

            while (i14 < k6) {
               this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte6, 0, abyte6.length);
               abyte9 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
               flag3 = true;
               abyte6 = abyte9;
               l5++;
               this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte6, 0);
               i14 = l5;
            }

            System.arraycopy(abyte6, 0, abyte3, k1 * i, i);
            k1++;
            j1 >>>= this.spr_u201D_;
         }
      } else if (this.spr_u201D_ < 57) {
         int j6 = (i << 3) - this.spr_u201D_;
         int l6 = (1 << this.spr_u201D_) - 1;
         abyte8 = new byte[i];
         boolean flag1 = true;
         byte[] abyte7 = abyte8;

         int j9;
         for (int j14 = j9 = 0; j14 <= j6; j14 = j9) {
            int l3 = j9 >>> 3;
            int j4 = j9 % 8;
            int i4 = (j9 += this.spr_u201D_) + 7 >>> 3;
            long k7 = 0L;
            int k4 = 0;

            int l4;
            for (int k14 = l4 = l3; k14 < i4; k14 = ++l4) {
               int k16 = (abyte2[l4] & 255) << (k4 << 3);
               k4++;
               k7 ^= k16;
            }

            long l7;
            long k8 = (l7 = k7 >>> j4) & l6;
            j1 = (int)(j1 + k8);
            long l14 = k8;
            System.arraycopy(abyte1, k1 * i, abyte7, 0, i);

            while (l14 < l6) {
               this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte7, 0, abyte7.length);
               abyte9 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
               flag3 = true;
               abyte7 = abyte9;
               this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte7, 0);
               l14 = ++k8;
            }

            System.arraycopy(abyte7, 0, abyte3, k1++ * i, i);
         }

         int k9;
         if ((k9 = j9 >>> 3) < i) {
            int l9 = j9 % 8;
            long i8 = 0L;
            int i10 = 0;

            int j10;
            for (int i15 = j10 = k9; i15 < i; i15 = ++j10) {
               int l16 = (abyte2[j10] & 255) << (i10 << 3);
               i10++;
               i8 ^= l16;
            }

            long j8;
            long l8 = (j8 = i8 >>> l9) & l6;
            j1 = (int)(j1 + l8);
            long j15 = l8;
            System.arraycopy(abyte1, k1 * i, abyte7, 0, i);

            while (j15 < l6) {
               this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte7, 0, abyte7.length);
               abyte9 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
               flag3 = true;
               abyte7 = abyte9;
               this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte7, 0);
               j15 = ++l8;
            }

            System.arraycopy(abyte7, 0, abyte3, k1++ * i, i);
         }

         j1 = (j << this.spr_u201D_) - j1;

         int k10;
         for (int k15 = k10 = 0; k15 < k; k15 = k10 += this.spr_u201D_) {
            long i9;
            long l15 = i9 = j1 & l6;
            System.arraycopy(abyte1, k1 * i, abyte7, 0, i);

            while (l15 < l6) {
               this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte7, 0, abyte7.length);
               abyte9 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
               flag3 = true;
               abyte7 = abyte9;
               this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte7, 0);
               l15 = ++i9;
            }

            System.arraycopy(abyte7, 0, abyte3, k1 * i, i);
            k1++;
            j1 >>>= this.spr_u201D_;
         }
      }

      abyte8 = new byte[i];
      boolean flag2 = true;
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
      abyte9 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      flag3 = true;
      byte[] abyte5 = abyte9;
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte5, 0);
      return abyte5;
   }

   public int spr_u253E__u203B_/* $VF was: spr┾※ */() {
      int i;
      int j;
      int k = this.spr_u2539__u203B_/* $VF was: spr┹※ */(((j = (((i = this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()) << 3) + (this.spr_u201D_ - 1)) / this.spr_u201D_) << this.spr_u201D_) + 1);
      j += (k + this.spr_u201D_ - 1) / this.spr_u201D_;
      return i * j;
   }
}
