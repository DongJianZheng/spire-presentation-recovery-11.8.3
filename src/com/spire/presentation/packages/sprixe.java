package com.spire.presentation.packages;

public class sprixe {
   private int spr_u00B6_;
   private int spr_u201C_;
   private int spr_u2018_;
   private int spr_u2020_;
   private byte[][] spr_u2026_;
   private spraze spr_u203C_;
   private int spr_u201D_;
   private sprgf spr_u2031_;

   public byte[] spr_u2157_/* $VF was: spr⅗ */() {
      byte[] abyte2 = new byte[this.spr_u201C_ * this.spr_u00B6_];
      boolean flag = true;
      byte[] abyte = abyte2;
      int i = 0;
      int j = (1 << this.spr_u201D_) - 1;

      int k;
      for (int l = k = 0; l < this.spr_u201C_; l = k) {
         this.spr_u257F__u222D_/* $VF was: spr╿∭ */(k, j, abyte, i);
         k++;
         i += this.spr_u00B6_;
      }

      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      byte[] abyte3 = new byte[this.spr_u00B6_];
      boolean flag1 = true;
      byte[] abyte1 = abyte3;
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
      return abyte1;
   }

   public byte[] spr_u2030__u203B_/* $VF was: spr‰※ */(byte[] abyte) {
      byte[] abyte6 = new byte[this.spr_u201C_ * this.spr_u00B6_];
      boolean flag1 = true;
      byte[] abyte1 = abyte6;
      byte[] abyte5 = new byte[this.spr_u00B6_];
      int k13 = 1;
      byte[] abyte2 = abyte5;
      int i = 0;
      int j = 0;
      int k = 0;
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
      if (8 % this.spr_u201D_ == 0) {
         int l = 8 / this.spr_u201D_;
         int i1 = (1 << this.spr_u201D_) - 1;

         int j1;
         int k1;
         for (int j13 = j1 = 0; j13 < abyte2.length; j13 = ++j1) {
            for (int k8 = k1 = 0; k8 < l; k8 = ++k1) {
               k = abyte2[j1] & i1;
               j += k;
               this.spr_u257F__u222D_/* $VF was: spr╿∭ */(i, k, abyte1, i * this.spr_u00B6_);
               byte b0 = (byte)(abyte2[j1] >>> this.spr_u201D_);
               i++;
               abyte2[j1] = b0;
            }
         }

         j = (this.spr_u2018_ << this.spr_u201D_) - j;

         for (int l8 = j1 = 0; l8 < this.spr_u2020_; l8 = j1 += this.spr_u201D_) {
            k = j & i1;
            this.spr_u257F__u222D_/* $VF was: spr╿∭ */(i, k, abyte1, i * this.spr_u00B6_);
            i++;
            j >>>= this.spr_u201D_;
         }
      } else if (this.spr_u201D_ < 8) {
         int i4 = this.spr_u00B6_ / this.spr_u201D_;
         int k4 = (1 << this.spr_u201D_) - 1;
         int l1 = 0;

         int i2;
         for (int i9 = i2 = 0; i9 < i4; i9 = ++i2) {
            long i5 = 0L;

            int j2;
            for (int j9 = j2 = 0; j9 < this.spr_u201D_; j9 = ++j2) {
               int j12 = (abyte2[l1] & 255) << (j2 << 3);
               l1++;
               i5 ^= j12;
            }

            for (int k9 = j2 = 0; k9 < 8; k9 = ++j2) {
               k = (int)i5 & k4;
               j += k;
               this.spr_u257F__u222D_/* $VF was: spr╿∭ */(i, k, abyte1, i * this.spr_u00B6_);
               i++;
               i5 >>>= this.spr_u201D_;
            }
         }

         i4 = this.spr_u00B6_ % this.spr_u201D_;
         long j5 = 0L;

         for (int l9 = i2 = 0; l9 < i4; l9 = ++i2) {
            int k12 = (abyte2[l1] & 255) << (i2 << 3);
            l1++;
            j5 ^= k12;
         }

         i4 <<= 3;

         for (int i10 = i2 = 0; i10 < i4; i10 = i2 += this.spr_u201D_) {
            k = (int)j5 & k4;
            j += k;
            this.spr_u257F__u222D_/* $VF was: spr╿∭ */(i, k, abyte1, i * this.spr_u00B6_);
            i++;
            j5 >>>= this.spr_u201D_;
         }

         j = (this.spr_u2018_ << this.spr_u201D_) - j;

         for (int j10 = i2 = 0; j10 < this.spr_u2020_; j10 = i2 += this.spr_u201D_) {
            k = j & k4;
            this.spr_u257F__u222D_/* $VF was: spr╿∭ */(i, k, abyte1, i * this.spr_u00B6_);
            i++;
            j >>>= this.spr_u201D_;
         }
      } else if (this.spr_u201D_ < 57) {
         int j4 = (this.spr_u00B6_ << 3) - this.spr_u201D_;
         int l4 = (1 << this.spr_u201D_) - 1;
         byte[] abyte4 = new byte[this.spr_u00B6_];
         boolean flag = true;
         byte[] abyte3 = abyte4;

         int k2;
         for (int k10 = k2 = 0; k10 <= j4; k10 = k2) {
            int l2 = k2 >>> 3;
            int j3 = k2 % 8;
            int i3 = (k2 += this.spr_u201D_) + 7 >>> 3;
            long k5 = 0L;
            int k3 = 0;

            int l3;
            for (int l10 = l3 = l2; l10 < i3; l10 = ++l3) {
               int l12 = (abyte2[l3] & 255) << (k3 << 3);
               k3++;
               k5 ^= l12;
            }

            long l5;
            long k6 = (l5 = k5 >>> j3) & l4;
            j = (int)(j + k6);
            long i11 = k6;
            System.arraycopy(this.spr_u2026_[i], 0, abyte3, 0, this.spr_u00B6_);

            while (i11 > 0L) {
               this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
               this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte3, 0);
               i11 = --k6;
            }

            k13 = i * this.spr_u00B6_;
            i++;
            System.arraycopy(abyte3, 0, abyte1, k13, this.spr_u00B6_);
         }

         int j7;
         if ((j7 = k2 >>> 3) < this.spr_u00B6_) {
            int k7 = k2 % 8;
            long i6 = 0L;
            int l7 = 0;

            int i8;
            for (int j11 = i8 = j7; j11 < this.spr_u00B6_; j11 = ++i8) {
               int i13 = (abyte2[i8] & 255) << (l7 << 3);
               l7++;
               i6 ^= i13;
            }

            long j6;
            long l6 = (j6 = i6 >>> k7) & l4;
            j = (int)(j + l6);
            long k11 = l6;
            System.arraycopy(this.spr_u2026_[i], 0, abyte3, 0, this.spr_u00B6_);

            while (k11 > 0L) {
               this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
               this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte3, 0);
               k11 = --l6;
            }

            k13 = i * this.spr_u00B6_;
            i++;
            System.arraycopy(abyte3, 0, abyte1, k13, this.spr_u00B6_);
         }

         j = (this.spr_u2018_ << this.spr_u201D_) - j;

         int j8;
         for (int l11 = j8 = 0; l11 < this.spr_u2020_; l11 = j8 += this.spr_u201D_) {
            long i7;
            long i12 = i7 = j & l4;
            System.arraycopy(this.spr_u2026_[i], 0, abyte3, 0, this.spr_u00B6_);

            while (i12 > 0L) {
               this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
               this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte3, 0);
               i12 = --i7;
            }

            System.arraycopy(abyte3, 0, abyte1, i * this.spr_u00B6_, this.spr_u00B6_);
            i++;
            j >>>= this.spr_u201D_;
         }
      }

      return abyte1;
   }

   public sprixe(byte[] abyte, sprgf sprgf, int i) {
      this.spr_u201D_ = i;
      this.spr_u2031_ = sprgf;
      this.spr_u203C_ = new spraze(this.spr_u2031_);
      this.spr_u00B6_ = this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      this.spr_u2018_ = ((this.spr_u00B6_ << 3) + i - 1) / i;
      this.spr_u2020_ = this.spr_u2539__u203B_/* $VF was: spr┹※ */((this.spr_u2018_ << i) + 1);
      this.spr_u201C_ = this.spr_u2018_ + (this.spr_u2020_ + i - 1) / i;
      byte[][] abyte5 = new byte[this.spr_u201C_][];
      boolean flag1 = true;
      this.spr_u2026_ = abyte5;
      byte[] abyte4 = new byte[this.spr_u00B6_];
      boolean flag = true;
      byte[] abyte1 = abyte4;
      System.arraycopy(abyte, 0, abyte1, 0, abyte1.length);

      int j;
      for (int k = j = 0; k < this.spr_u201C_; k = j) {
         byte[][] abyte2 = this.spr_u2026_;
         int l = j;
         byte[] abyte3 = this.spr_u203C_.spr_u250A__u203B_/* $VF was: spr┊※ */(abyte1);
         j++;
         abyte2[l] = abyte3;
      }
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

   public byte[][] spr_u25D1__u2042_/* $VF was: spr◑⁂ */() {
      return this.spr_u2026_;
   }

   private void spr_u257F__u222D_(int arg0, int arg1, byte[] arg2, int arg3) {
      if (arg1 < 1) {
         System.arraycopy(this.spr_u2026_[arg0], 0, arg2, arg3, this.spr_u00B6_);
      } else {
         this.spr_u2031_.spr_u2449_(this.spr_u2026_[arg0], 0, this.spr_u00B6_);
         this.spr_u2031_.spr_u257E_(arg2, arg3);

         while(true) {
            --arg1;
            if (arg1 <= 0) {
               return;
            }

            this.spr_u2031_.spr_u2449_(arg2, arg3, this.spr_u00B6_);
            this.spr_u2031_.spr_u257E_(arg2, arg3);
         }
      }
   }
}
