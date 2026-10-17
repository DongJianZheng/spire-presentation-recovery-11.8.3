package com.spire.presentation.packages;

public class sprhaf {
   private int spr_u203C_;
   private sprgf spr_u201D_;
   private int spr_u2031_;

   public int spr_u2539__u203B_/* $VF was: spr┹※ */(int i) {
      int j = 1;

      byte b0;
      for (byte b1 = b0 = 2; b1 < i; b1 = b0) {
         j++;
         b0 <<= 1;
      }

      return j;
   }

   public int spr_u253E__u203B_/* $VF was: spr┾※ */() {
      int i;
      int j;
      int k = this.spr_u2539__u203B_/* $VF was: spr┹※ */(((j = (((i = this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()) << 3) + (this.spr_u2031_ - 1)) / this.spr_u2031_) << this.spr_u2031_) + 1);
      j += (k + this.spr_u2031_ - 1) / this.spr_u2031_;
      return i * j;
   }

   public sprhaf(sprgf sprgf, int i) {
      this.spr_u2031_ = i;
      this.spr_u201D_ = sprgf;
      this.spr_u203C_ = this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
   }

   public byte[] spr_u2538__u2042_/* $VF was: spr┸⁂ */(byte[] abyte, byte[] abyte1) {
      byte[] abyte7 = new byte[this.spr_u203C_];
      int k15 = 1;
      byte[] abyte2 = abyte7;
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
      int i;
      int j = this.spr_u2539__u203B_/* $VF was: spr┹※ */(((i = ((this.spr_u203C_ << 3) + (this.spr_u2031_ - 1)) / this.spr_u2031_) << this.spr_u2031_) + 1);
      int k = i + (j + this.spr_u2031_ - 1) / this.spr_u2031_;
      int l = this.spr_u203C_ * k;
      if (l != abyte1.length) {
         return null;
      }

      byte[] abyte6 = new byte[l];
      byte b0 = 1;
      byte[] abyte3 = abyte6;
      int i1 = 0;
      int j1 = 0;
      if (8 % this.spr_u2031_ == 0) {
         int l1 = 8 / this.spr_u2031_;
         int i2 = (1 << this.spr_u2031_) - 1;

         int j2;
         int k2;
         for (int k10 = j2 = 0; k10 < abyte2.length; k10 = ++j2) {
            for (int l10 = k2 = 0; l10 < l1; l10 = ++k2) {
               int k1 = abyte2[j2] & i2;
               i1 += k1;
               this.spr_u257D__u222D_/* $VF was: spr╽∭ */(abyte1, j1 * this.spr_u203C_, i2 - k1, abyte3, j1 * this.spr_u203C_);
               b0 = (byte)(abyte2[j2] >>> this.spr_u2031_);
               j1++;
               abyte2[j2] = b0;
            }
         }

         i1 = (i << this.spr_u2031_) - i1;

         for (int i11 = j2 = 0; i11 < j; i11 = j2 += this.spr_u2031_) {
            int i5 = i1 & i2;
            this.spr_u257D__u222D_/* $VF was: spr╽∭ */(abyte1, j1 * this.spr_u203C_, i2 - i5, abyte3, j1 * this.spr_u203C_);
            j1++;
            i1 >>>= this.spr_u2031_;
         }
      } else if (this.spr_u2031_ < 8) {
         int i6 = this.spr_u203C_ / this.spr_u2031_;
         int k6 = (1 << this.spr_u2031_) - 1;
         int l2 = 0;

         int i3;
         for (int j11 = i3 = 0; j11 < i6; j11 = ++i3) {
            long i7 = 0L;

            int j3;
            for (int k11 = j3 = 0; k11 < this.spr_u2031_; k11 = ++j3) {
               int k14 = (abyte2[l2] & 255) << (j3 << 3);
               l2++;
               i7 ^= k14;
            }

            for (int l11 = j3 = 0; l11 < 8; l11 = ++j3) {
               int j5 = (int)(i7 & k6);
               i1 += j5;
               this.spr_u257D__u222D_/* $VF was: spr╽∭ */(abyte1, j1 * this.spr_u203C_, k6 - j5, abyte3, j1 * this.spr_u203C_);
               j1++;
               i7 >>>= this.spr_u2031_;
            }
         }

         i6 = this.spr_u203C_ % this.spr_u2031_;
         long j7 = 0L;

         for (int i12 = i3 = 0; i12 < i6; i12 = ++i3) {
            int l14 = (abyte2[l2] & 255) << (i3 << 3);
            l2++;
            j7 ^= l14;
         }

         i6 <<= 3;

         for (int j12 = i3 = 0; j12 < i6; j12 = i3 += this.spr_u2031_) {
            int k5 = (int)(j7 & k6);
            i1 += k5;
            this.spr_u257D__u222D_/* $VF was: spr╽∭ */(abyte1, j1 * this.spr_u203C_, k6 - k5, abyte3, j1 * this.spr_u203C_);
            j1++;
            j7 >>>= this.spr_u2031_;
         }

         i1 = (i << this.spr_u2031_) - i1;

         for (int k12 = i3 = 0; k12 < j; k12 = i3 += this.spr_u2031_) {
            int l5 = i1 & k6;
            this.spr_u257D__u222D_/* $VF was: spr╽∭ */(abyte1, j1 * this.spr_u203C_, k6 - l5, abyte3, j1 * this.spr_u203C_);
            j1++;
            i1 >>>= this.spr_u2031_;
         }
      } else if (this.spr_u2031_ < 57) {
         int j6 = (this.spr_u203C_ << 3) - this.spr_u2031_;
         int l6 = (1 << this.spr_u2031_) - 1;
         abyte6 = new byte[this.spr_u203C_];
         boolean flag = true;
         byte[] abyte5 = abyte6;

         int k3;
         for (int l12 = k3 = 0; l12 <= j6; l12 = k3) {
            int l3 = k3 >>> 3;
            int j4 = k3 % 8;
            int i4 = (k3 += this.spr_u2031_) + 7 >>> 3;
            long k7 = 0L;
            int k4 = 0;

            int l4;
            for (int i13 = l4 = l3; i13 < i4; i13 = ++l4) {
               int i15 = (abyte2[l4] & 255) << (k4 << 3);
               k4++;
               k7 ^= i15;
            }

            long l7;
            long k8 = (l7 = k7 >>> j4) & l6;
            i1 = (int)(i1 + k8);
            long j13 = k8;
            System.arraycopy(abyte1, j1 * this.spr_u203C_, abyte5, 0, this.spr_u203C_);

            while (j13 < l6) {
               this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte5, 0, abyte5.length);
               this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte5, 0);
               j13 = ++k8;
            }

            k15 = j1 * this.spr_u203C_;
            j1++;
            System.arraycopy(abyte5, 0, abyte3, k15, this.spr_u203C_);
         }

         int j9;
         if ((j9 = k3 >>> 3) < this.spr_u203C_) {
            int k9 = k3 % 8;
            long i8 = 0L;
            int l9 = 0;

            int i10;
            for (int k13 = i10 = j9; k13 < this.spr_u203C_; k13 = ++i10) {
               int j15 = (abyte2[i10] & 255) << (l9 << 3);
               l9++;
               i8 ^= j15;
            }

            long j8;
            long l8 = (j8 = i8 >>> k9) & l6;
            i1 = (int)(i1 + l8);
            long l13 = l8;
            System.arraycopy(abyte1, j1 * this.spr_u203C_, abyte5, 0, this.spr_u203C_);

            while (l13 < l6) {
               this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte5, 0, abyte5.length);
               this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte5, 0);
               l13 = ++l8;
            }

            k15 = j1 * this.spr_u203C_;
            j1++;
            System.arraycopy(abyte5, 0, abyte3, k15, this.spr_u203C_);
         }

         i1 = (i << this.spr_u2031_) - i1;

         int j10;
         for (int i14 = j10 = 0; i14 < j; i14 = j10 += this.spr_u2031_) {
            long i9;
            long j14 = i9 = i1 & l6;
            System.arraycopy(abyte1, j1 * this.spr_u203C_, abyte5, 0, this.spr_u203C_);

            while (j14 < l6) {
               this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte5, 0, abyte5.length);
               this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte5, 0);
               j14 = ++i9;
            }

            System.arraycopy(abyte5, 0, abyte3, j1 * this.spr_u203C_, this.spr_u203C_);
            j1++;
            i1 >>>= this.spr_u2031_;
         }
      }

      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
      abyte7 = new byte[this.spr_u203C_];
      boolean flag1 = true;
      byte[] abyte4 = abyte7;
      this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte4, 0);
      return abyte4;
   }

   private void spr_u257D__u222D_(byte[] arg0, int arg1, int arg2, byte[] arg3, int arg4) {
      if (arg2 < 1) {
         System.arraycopy(arg0, arg1, arg3, arg4, this.spr_u203C_);
      } else {
         this.spr_u201D_.spr_u2449_(arg0, arg1, this.spr_u203C_);
         this.spr_u201D_.spr_u257E_(arg3, arg4);

         while(true) {
            --arg2;
            if (arg2 <= 0) {
               return;
            }

            this.spr_u201D_.spr_u2449_(arg3, arg4, this.spr_u203C_);
            this.spr_u201D_.spr_u257E_(arg3, arg4);
         }
      }
   }
}
