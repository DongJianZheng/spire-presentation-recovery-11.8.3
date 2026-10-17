package com.spire.presentation.packages;

public class sprmbb {
   private int spr_u00B6_;
   private spruab spr_u201C_;
   private int spr_u2018_;
   private int spr_u2020_;
   private byte[][] spr_u2026_;
   private int spr_u203C_;
   private sprlc spr_u201D_;
   private int spr_u2031_;

   public byte[][] spr_u25D1__u2042_/* $VF was: spr◑⁂ */() {
      return this.spr_u2026_;
   }

   public byte[] spr_u2157_/* $VF was: spr⅗ */() {
      byte[] abyte4 = new byte[this.spr_u2031_ * this.spr_u2020_];
      int j1 = 1;
      byte[] abyte = abyte4;
      byte[] abyte3 = new byte[this.spr_u2020_];
      boolean flag1 = true;
      int i = 1 << this.spr_u203C_;

      int j;
      for (int l = j = 0; l < this.spr_u2031_; l = j) {
         this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2026_[j], 0, this.spr_u2026_[j].length);
         abyte4 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
         j1 = 1;
         byte[] abyte1 = abyte4;
         this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
         int k = 2;

         for (int i1 = k; i1 < i; i1 = k) {
            this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
            abyte4 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
            j1 = 1;
            abyte1 = abyte4;
            k++;
            this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
         }

         j1 = this.spr_u2020_ * j;
         j++;
         System.arraycopy(abyte1, 0, abyte, j1, this.spr_u2020_);
      }

      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      abyte4 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte2 = abyte4;
      this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
      return abyte2;
   }

   public int spr_u2539__u203B_/* $VF was: spr┹※ */(int i) {
      int j = 1;

      byte b0;
      for (byte b1 = b0 = 2; b1 < i; b1 = b0) {
         j++;
         b0 <<= 1;
      }

      return j;
   }

   public sprmbb(byte[] abyte, sprlc sprlc, int i) {
      this.spr_u203C_ = i;
      this.spr_u201D_ = sprlc;
      this.spr_u201C_ = new spruab(this.spr_u201D_);
      this.spr_u2020_ = this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      this.spr_u00B6_ = (int)Math.ceil((double)(this.spr_u2020_ << 3) / i);
      this.spr_u2018_ = this.spr_u2539__u203B_/* $VF was: spr┹※ */((this.spr_u00B6_ << i) + 1);
      this.spr_u2031_ = this.spr_u00B6_ + (int)Math.ceil((double)this.spr_u2018_ / i);
      this.spr_u2026_ = new byte[this.spr_u2031_][this.spr_u2020_];
      byte[] abyte4 = new byte[this.spr_u2020_];
      boolean flag = true;
      byte[] abyte1 = abyte4;
      System.arraycopy(abyte, 0, abyte1, 0, abyte1.length);

      int j;
      for (int k = j = 0; k < this.spr_u2031_; k = j) {
         byte[][] abyte2 = this.spr_u2026_;
         int l = j;
         byte[] abyte3 = this.spr_u201C_.spr_u250A__u203B_/* $VF was: spr┊※ */(abyte1);
         j++;
         abyte2[l] = abyte3;
      }
   }

   public byte[] spr_u2030__u203B_/* $VF was: spr‰※ */(byte[] abyte) {
      byte[] abyte10 = new byte[this.spr_u2031_ * this.spr_u2020_];
      boolean flag5 = true;
      byte[] abyte1 = abyte10;
      byte[] abyte9 = new byte[this.spr_u2020_];
      int l14 = 1;
      int i = 0;
      int j = 0;
      int k = 0;
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      abyte9 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      l14 = 1;
      byte[] abyte2 = abyte9;
      this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
      if (8 % this.spr_u203C_ == 0) {
         int l = 8 / this.spr_u203C_;
         int i1 = (1 << this.spr_u203C_) - 1;
         byte[] abyte8 = new byte[this.spr_u2020_];
         boolean flag = true;
         byte[] abyte3 = abyte8;

         int j1;
         int k1;
         for (int k8 = j1 = 0; k8 < abyte2.length; k8 = ++j1) {
            for (int l8 = k1 = 0; l8 < l; l8 = ++k1) {
               k = abyte2[j1] & i1;
               j += k;
               System.arraycopy(this.spr_u2026_[i], 0, abyte3, 0, this.spr_u2020_);

               for (int i9 = k; i9 > 0; i9 = k) {
                  this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
                  abyte9 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
                  l14 = 1;
                  abyte3 = abyte9;
                  k--;
                  this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte3, 0);
               }

               System.arraycopy(abyte3, 0, abyte1, i * this.spr_u2020_, this.spr_u2020_);
               byte b0 = (byte)(abyte2[j1] >>> this.spr_u203C_);
               i++;
               abyte2[j1] = b0;
            }
         }

         j = (this.spr_u00B6_ << this.spr_u203C_) - j;

         for (int j9 = j1 = 0; j9 < this.spr_u2018_; j9 = j1 += this.spr_u203C_) {
            int k9 = k = j & i1;
            System.arraycopy(this.spr_u2026_[i], 0, abyte3, 0, this.spr_u2020_);

            while (k9 > 0) {
               this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
               abyte9 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
               l14 = 1;
               abyte3 = abyte9;
               k--;
               this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte3, 0);
               k9 = k;
            }

            System.arraycopy(abyte3, 0, abyte1, i * this.spr_u2020_, this.spr_u2020_);
            i++;
            j >>>= this.spr_u203C_;
         }
      } else if (this.spr_u203C_ < 8) {
         int l3 = this.spr_u2020_ / this.spr_u203C_;
         int j4 = (1 << this.spr_u203C_) - 1;
         byte[] abyte6 = new byte[this.spr_u2020_];
         boolean flag1 = true;
         byte[] abyte4 = abyte6;
         int l1 = 0;

         int i2;
         for (int l9 = i2 = 0; l9 < l3; l9 = ++i2) {
            long l4 = 0L;

            int j2;
            for (int i10 = j2 = 0; i10 < this.spr_u203C_; i10 = ++j2) {
               int l13 = (abyte2[l1] & 255) << (j2 << 3);
               l1++;
               l4 ^= l13;
            }

            for (int j10 = j2 = 0; j10 < 8; j10 = ++j2) {
               k = (int)(l4 & j4);
               j += k;
               int k10 = k;
               System.arraycopy(this.spr_u2026_[i], 0, abyte4, 0, this.spr_u2020_);

               while (k10 > 0) {
                  this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte4, 0, abyte4.length);
                  abyte9 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
                  l14 = 1;
                  abyte4 = abyte9;
                  k--;
                  this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte4, 0);
                  k10 = k;
               }

               System.arraycopy(abyte4, 0, abyte1, i * this.spr_u2020_, this.spr_u2020_);
               i++;
               l4 >>>= this.spr_u203C_;
            }
         }

         l3 = this.spr_u2020_ % this.spr_u203C_;
         long i5 = 0L;

         for (int l10 = i2 = 0; l10 < l3; l10 = ++i2) {
            int i14 = (abyte2[l1] & 255) << (i2 << 3);
            l1++;
            i5 ^= i14;
         }

         l3 <<= 3;

         for (int i11 = i2 = 0; i11 < l3; i11 = i2 += this.spr_u203C_) {
            k = (int)(i5 & j4);
            j += k;
            int j11 = k;
            System.arraycopy(this.spr_u2026_[i], 0, abyte4, 0, this.spr_u2020_);

            while (j11 > 0) {
               this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte4, 0, abyte4.length);
               abyte9 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
               l14 = 1;
               abyte4 = abyte9;
               k--;
               this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte4, 0);
               j11 = k;
            }

            System.arraycopy(abyte4, 0, abyte1, i * this.spr_u2020_, this.spr_u2020_);
            i++;
            i5 >>>= this.spr_u203C_;
         }

         j = (this.spr_u00B6_ << this.spr_u203C_) - j;

         for (int k11 = i2 = 0; k11 < this.spr_u2018_; k11 = i2 += this.spr_u203C_) {
            int l11 = k = j & j4;
            System.arraycopy(this.spr_u2026_[i], 0, abyte4, 0, this.spr_u2020_);

            while (l11 > 0) {
               this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte4, 0, abyte4.length);
               abyte9 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
               l14 = 1;
               abyte4 = abyte9;
               k--;
               this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte4, 0);
               l11 = k;
            }

            System.arraycopy(abyte4, 0, abyte1, i * this.spr_u2020_, this.spr_u2020_);
            i++;
            j >>>= this.spr_u203C_;
         }
      } else if (this.spr_u203C_ < 57) {
         int i4 = (this.spr_u2020_ << 3) - this.spr_u203C_;
         int k4 = (1 << this.spr_u203C_) - 1;
         byte[] abyte7 = new byte[this.spr_u2020_];
         boolean flag2 = true;
         byte[] abyte5 = abyte7;

         int i7;
         for (int i12 = i7 = 0; i12 <= i4; i12 = i7) {
            int k2 = i7 >>> 3;
            int i3 = i7 % 8;
            int l2 = (i7 += this.spr_u203C_) + 7 >>> 3;
            long j5 = 0L;
            int j3 = 0;

            int k3;
            for (int j12 = k3 = k2; j12 < l2; j12 = ++k3) {
               int j14 = (abyte2[k3] & 255) << (j3 << 3);
               j3++;
               j5 ^= j14;
            }

            long k5;
            long j6 = (k5 = j5 >>> i3) & k4;
            j = (int)(j + j6);
            long k12 = j6;
            System.arraycopy(this.spr_u2026_[i], 0, abyte5, 0, this.spr_u2020_);

            while (k12 > 0L) {
               this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte5, 0, abyte5.length);
               abyte9 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
               l14 = 1;
               abyte5 = abyte9;
               this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte5, 0);
               k12 = --j6;
            }

            l14 = i * this.spr_u2020_;
            i++;
            System.arraycopy(abyte5, 0, abyte1, l14, this.spr_u2020_);
         }

         int j7;
         if ((j7 = i7 >>> 3) < this.spr_u2020_) {
            int k7 = i7 % 8;
            long l5 = 0L;
            int l7 = 0;

            int i8;
            for (int l12 = i8 = j7; l12 < this.spr_u2020_; l12 = ++i8) {
               int k14 = (abyte2[i8] & 255) << (l7 << 3);
               l7++;
               l5 ^= k14;
            }

            long i6;
            long k6 = (i6 = l5 >>> k7) & k4;
            j = (int)(j + k6);
            long i13 = k6;
            System.arraycopy(this.spr_u2026_[i], 0, abyte5, 0, this.spr_u2020_);

            while (i13 > 0L) {
               this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte5, 0, abyte5.length);
               abyte9 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
               boolean flag3 = true;
               abyte5 = abyte9;
               this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte5, 0);
               i13 = --k6;
            }

            l14 = i * this.spr_u2020_;
            i++;
            System.arraycopy(abyte5, 0, abyte1, l14, this.spr_u2020_);
         }

         j = (this.spr_u00B6_ << this.spr_u203C_) - j;

         int j8;
         for (int j13 = j8 = 0; j13 < this.spr_u2018_; j13 = j8 += this.spr_u203C_) {
            long l6;
            long k13 = l6 = j & k4;
            System.arraycopy(this.spr_u2026_[i], 0, abyte5, 0, this.spr_u2020_);

            while (k13 > 0L) {
               this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte5, 0, abyte5.length);
               abyte9 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
               boolean flag4 = true;
               abyte5 = abyte9;
               this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte5, 0);
               k13 = --l6;
            }

            System.arraycopy(abyte5, 0, abyte1, i * this.spr_u2020_, this.spr_u2020_);
            i++;
            j >>>= this.spr_u203C_;
         }
      }

      return abyte1;
   }
}
