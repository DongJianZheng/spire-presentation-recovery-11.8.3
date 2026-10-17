package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;

public class sprell implements sprgf {
   private int spr_u00AC_;
   private int spr_uFE3B_;
   private byte[] spr_u203B_;
   private int spr_u00A7_;
   private int spr_u2046_;
   private int spr_u2122_;
   private int spr_u2021_;
   private byte[][] spr_u2022_;
   private byte[] spr_u00AE_;
   private int spr_u00A9_;
   private byte[][] spr_u2019_;
   private int spr_u00B6_;
   private byte[][] spr_u201C_;
   private final int spr_u2018_;
   private ByteArrayOutputStream spr_u2020_ = new ByteArrayOutputStream();
   private int spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public void spr_u2523__u2449_/* $VF was: spr┣⑉ */(byte[] abyte, int i, int j) {
      int k;
      for (int l = k = 0; l < j; l = k) {
         int i1 = k;
         byte b0 = (byte)(this.spr_u203B_[k] ^ abyte[k + i]);
         k++;
         this.spr_u203B_[i1] = b0;
      }
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u2020_.write(i);
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (i + j > abyte.length) {
         throw new sprddl(
            sprgzda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\r\u0011\u0016\u0015C\u0003\u0016\u0007\u0005\u0004\u0011A\u0017\u000e\fA\u0010\t\f\u0013\u0017")
         );
      }

      this.spr_u2020_.write(abyte, i, j);
   }

   public sprell() {
      this.spr_u2018_ = 16;
      this.spr_u2026_ = 4;
      this.spr_u2021_ = 16;
      this.spr_u00AC_ = 32;
      this.spr_u2031_ = 32;
      this.spr_uFE3B_ = 5;
      this.spr_u2046_ = 12;
      this.spr_u00A7_ = 8;
      this.spr_u00B6_ = 3;
      this.spr_u2122_ = 7;
      this.spr_u201D_ = 64;
      this.spr_u203C_ = 4;
      this.spr_u00A9_ = 3;
      byte[][] abyte16 = new byte[8][];
      boolean flag = true;
      abyte16[0] = new byte[]{1, 3, 7, 14, 13, 11, 6, 12, 9, 2, 5, 10};
      byte[] abyte = new byte[12];
      boolean flag1 = true;
      abyte[0] = 0;
      abyte[1] = 2;
      abyte[2] = 6;
      abyte[3] = 15;
      abyte[4] = 12;
      abyte[5] = 10;
      abyte[6] = 7;
      abyte[7] = 13;
      abyte[8] = 8;
      abyte[9] = 3;
      abyte[10] = 4;
      abyte[11] = 11;
      abyte16[1] = abyte;
      byte[] abyte1 = new byte[12];
      flag1 = true;
      abyte1[0] = 2;
      abyte1[1] = 0;
      abyte1[2] = 4;
      abyte1[3] = 13;
      abyte1[4] = 14;
      abyte1[5] = 8;
      abyte1[6] = 5;
      abyte1[7] = 15;
      abyte1[8] = 10;
      abyte1[9] = 1;
      abyte1[10] = 6;
      abyte1[11] = 9;
      abyte16[2] = abyte1;
      byte[] abyte2 = new byte[12];
      flag1 = true;
      abyte2[0] = 6;
      abyte2[1] = 4;
      abyte2[2] = 0;
      abyte2[3] = 9;
      abyte2[4] = 10;
      abyte2[5] = 12;
      abyte2[6] = 1;
      abyte2[7] = 11;
      abyte2[8] = 14;
      abyte2[9] = 5;
      abyte2[10] = 2;
      abyte2[11] = 13;
      abyte16[3] = abyte2;
      byte[] abyte3 = new byte[12];
      flag1 = true;
      abyte3[0] = 14;
      abyte3[1] = 12;
      abyte3[2] = 8;
      abyte3[3] = 1;
      abyte3[4] = 2;
      abyte3[5] = 4;
      abyte3[6] = 9;
      abyte3[7] = 3;
      abyte3[8] = 6;
      abyte3[9] = 13;
      abyte3[10] = 10;
      abyte3[11] = 5;
      abyte16[4] = abyte3;
      byte[] abyte4 = new byte[12];
      flag1 = true;
      abyte4[0] = 15;
      abyte4[1] = 13;
      abyte4[2] = 9;
      abyte4[3] = 0;
      abyte4[4] = 3;
      abyte4[5] = 5;
      abyte4[6] = 8;
      abyte4[7] = 2;
      abyte4[8] = 7;
      abyte4[9] = 12;
      abyte4[10] = 11;
      abyte4[11] = 4;
      abyte16[5] = abyte4;
      byte[] abyte5 = new byte[12];
      flag1 = true;
      abyte5[0] = 13;
      abyte5[1] = 15;
      abyte5[2] = 11;
      abyte5[3] = 2;
      abyte5[4] = 1;
      abyte5[5] = 7;
      abyte5[6] = 10;
      abyte5[7] = 0;
      abyte5[8] = 5;
      abyte5[9] = 14;
      abyte5[10] = 9;
      abyte5[11] = 6;
      abyte16[6] = abyte5;
      byte[] abyte6 = new byte[12];
      flag1 = true;
      abyte6[0] = 9;
      abyte6[1] = 11;
      abyte6[2] = 15;
      abyte6[3] = 6;
      abyte6[4] = 5;
      abyte6[5] = 3;
      abyte6[6] = 14;
      abyte6[7] = 4;
      abyte6[8] = 1;
      abyte6[9] = 10;
      abyte6[10] = 13;
      abyte6[11] = 2;
      abyte16[7] = abyte6;
      this.spr_u2022_ = abyte16;
      abyte16 = new byte[8][];
      flag = true;
      byte[] abyte7 = new byte[8];
      flag1 = true;
      abyte7[0] = 2;
      abyte7[1] = 4;
      abyte7[2] = 2;
      abyte7[3] = 11;
      abyte7[4] = 2;
      abyte7[5] = 8;
      abyte7[6] = 5;
      abyte7[7] = 6;
      abyte16[0] = abyte7;
      byte[] abyte8 = new byte[8];
      flag1 = true;
      abyte8[0] = 12;
      abyte8[1] = 9;
      abyte8[2] = 8;
      abyte8[3] = 13;
      abyte8[4] = 7;
      abyte8[5] = 7;
      abyte8[6] = 5;
      abyte8[7] = 2;
      abyte16[1] = abyte8;
      byte[] abyte9 = new byte[8];
      flag1 = true;
      abyte9[0] = 4;
      abyte9[1] = 4;
      abyte9[2] = 13;
      abyte9[3] = 13;
      abyte9[4] = 9;
      abyte9[5] = 4;
      abyte9[6] = 13;
      abyte9[7] = 9;
      abyte16[2] = abyte9;
      abyte16[3] = new byte[]{1, 6, 5, 1, 12, 13, 15, 14};
      byte[] abyte10 = new byte[8];
      flag1 = true;
      abyte10[0] = 15;
      abyte10[1] = 12;
      abyte10[2] = 9;
      abyte10[3] = 13;
      abyte10[4] = 14;
      abyte10[5] = 5;
      abyte10[6] = 14;
      abyte10[7] = 13;
      abyte16[4] = abyte10;
      byte[] abyte11 = new byte[8];
      flag1 = true;
      abyte11[0] = 9;
      abyte11[1] = 14;
      abyte11[2] = 5;
      abyte11[3] = 15;
      abyte11[4] = 4;
      abyte11[5] = 12;
      abyte11[6] = 9;
      abyte11[7] = 6;
      abyte16[5] = abyte11;
      byte[] abyte12 = new byte[8];
      flag1 = true;
      abyte12[0] = 12;
      abyte12[1] = 2;
      abyte12[2] = 2;
      abyte12[3] = 10;
      abyte12[4] = 3;
      abyte12[5] = 1;
      abyte12[6] = 1;
      abyte12[7] = 14;
      abyte16[6] = abyte12;
      byte[] abyte13 = new byte[8];
      flag1 = true;
      abyte13[0] = 15;
      abyte13[1] = 1;
      abyte13[2] = 13;
      abyte13[3] = 10;
      abyte13[4] = 5;
      abyte13[5] = 10;
      abyte13[6] = 2;
      abyte13[7] = 3;
      abyte16[7] = abyte13;
      this.spr_u201C_ = abyte16;
      byte[] abyte15 = new byte[16];
      boolean flag2 = true;
      abyte15[0] = 12;
      abyte15[1] = 5;
      abyte15[2] = 6;
      abyte15[3] = 11;
      abyte15[4] = 9;
      abyte15[5] = 0;
      abyte15[6] = 10;
      abyte15[7] = 13;
      abyte15[8] = 3;
      abyte15[9] = 14;
      abyte15[10] = 15;
      abyte15[11] = 8;
      abyte15[12] = 4;
      abyte15[13] = 7;
      abyte15[14] = 1;
      abyte15[15] = 2;
      this.spr_u00AE_ = abyte15;
      byte[] abyte14 = new byte[this.spr_u00AC_];
      flag1 = true;
      this.spr_u203B_ = abyte14;
      this.spr_u2019_ = new byte[this.spr_u00A7_][this.spr_u00A7_];
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      if (32 + i > abyte.length) {
         throw new sprwjl(sprhtc.spr_u2156__u201C_/* $VF was: spr⅖“ */("/`4e5a`w5s&p25)f`a/z`f(z2a"));
      }

      byte[] abyte1;
      int j;
      sprell sprellxx;
      if ((j = (abyte1 = this.spr_u2020_.toByteArray()).length) == 0) {
         sprellxx = this;
         this.spr_u203B_[this.spr_u00AC_ - 1] = (byte)(this.spr_u203B_[this.spr_u00AC_ - 1] ^ 1 << this.spr_uFE3B_);
      } else if (j <= 16) {
         System.arraycopy(abyte1, 0, this.spr_u203B_, 0, j);
         if (j < 16) {
            this.spr_u203B_[j] = (byte)(this.spr_u203B_[j] ^ 1);
         }

         int i2 = this.spr_u00AC_ - 1;
         byte b2 = this.spr_u203B_[this.spr_u00AC_ - 1];
         byte b3;
         sprell sprellx;
         if (j < 16) {
            b3 = 1;
            sprellx = this;
         } else {
            b3 = 2;
            sprellx = this;
         }

         this.spr_u203B_[i2] = (byte)(b2 ^ b3 << sprellx.spr_uFE3B_);
         sprellxx = this;
      } else {
         j -= 16;
         System.arraycopy(abyte1, 0, this.spr_u203B_, 0, 16);
         int k = (j + this.spr_u2026_ - 1) / this.spr_u2026_;

         int l;
         for (int j1 = l = 0; j1 < k - 1; j1 = l) {
            this.spr_u2327__u2449_/* $VF was: spr⌧⑉ */();
            int l1 = 16 + l * this.spr_u2026_;
            l++;
            this.spr_u2523__u2449_/* $VF was: spr┣⑉ */(abyte1, l1, this.spr_u2026_);
         }

         this.spr_u2327__u2449_/* $VF was: spr⌧⑉ */();
         int i1 = j - l * this.spr_u2026_;
         this.spr_u2523__u2449_/* $VF was: spr┣⑉ */(abyte1, 16 + l * this.spr_u2026_, i1);
         if (i1 < this.spr_u2026_) {
            this.spr_u203B_[i1] = (byte)(this.spr_u203B_[i1] ^ 1);
         }

         int k1 = this.spr_u00AC_ - 1;
         byte b0 = this.spr_u203B_[this.spr_u00AC_ - 1];
         byte b1;
         sprell sprellx;
         if (j % this.spr_u2026_ == 0) {
            b1 = 1;
            sprellx = this;
         } else {
            b1 = 2;
            sprellx = this;
         }

         this.spr_u203B_[k1] = (byte)(b0 ^ b1 << sprellx.spr_uFE3B_);
         sprellxx = this;
      }

      sprellxx.spr_u2327__u2449_/* $VF was: spr⌧⑉ */();
      System.arraycopy(this.spr_u203B_, 0, abyte, i, this.spr_u2021_);
      this.spr_u2327__u2449_/* $VF was: spr⌧⑉ */();
      System.arraycopy(this.spr_u203B_, 0, abyte, i + this.spr_u2021_, this.spr_u2031_ - this.spr_u2021_);
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2020_.reset();
      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u203B_, (byte)0);
   }

   public void spr_u2327__u2449_/* $VF was: spr⌧⑉ */() {
      int i;
      for (int j5 = i = 0; j5 < this.spr_u201D_; j5 = i) {
         byte[] abyte = this.spr_u2019_[i >>> this.spr_u00B6_];
         int k5 = i & this.spr_u2122_;
         byte b8 = (byte)((this.spr_u203B_[i >> 1] & 255) >>> 4 * (i & 1) & 15);
         i++;
         abyte[k5] = b8;
      }

      int i1;
      for (int i2 = i1 = 0; i2 < this.spr_u2046_; i2 = ++i1) {
         for (int j2 = i = 0; j2 < this.spr_u00A7_; j2 = i) {
            byte[] abyte1 = this.spr_u2019_[i];
            byte b4 = (byte)(this.spr_u2019_[i][0] ^ this.spr_u2022_[i][i1]);
            i++;
            abyte1[0] = b4;
         }

         int j;
         for (int k2 = i = 0; k2 < this.spr_u00A7_; k2 = ++i) {
            for (int l2 = j = 0; l2 < this.spr_u00A7_; l2 = j) {
               byte[] abyte2 = this.spr_u2019_[i];
               byte[] abyte4 = this.spr_u2019_[i];
               int k4 = j;
               byte b5 = this.spr_u00AE_[abyte4[j]];
               j++;
               abyte2[k4] = b5;
            }
         }

         for (int i3 = i = 1; i3 < this.spr_u00A7_; i3 = i) {
            System.arraycopy(this.spr_u2019_[i], 0, this.spr_u203B_, 0, this.spr_u00A7_);
            System.arraycopy(this.spr_u203B_, i, this.spr_u2019_[i], 0, this.spr_u00A7_ - i);
            System.arraycopy(this.spr_u203B_, 0, this.spr_u2019_[i], this.spr_u00A7_ - i, i++);
         }

         for (int j3 = j = 0; j3 < this.spr_u00A7_; j3 = ++j) {
            for (int k3 = i = 0; k3 < this.spr_u00A7_; k3 = i) {
               byte b0 = 0;

               int k;
               for (int l3 = k = 0; l3 < this.spr_u00A7_; l3 = k) {
                  int j1 = this.spr_u201C_[i][k];
                  int k1 = 0;
                  byte b1 = this.spr_u2019_[k][j];

                  int l;
                  for (int i4 = l = 0; i4 < this.spr_u203C_; i4 = ++l) {
                     if ((b1 >>> l & 1) != 0) {
                        k1 ^= j1;
                     }

                     if ((j1 >>> this.spr_u00A9_ & 1) != 0) {
                        int l1;
                        j1 = (l1 = j1 << 1) ^ 3;
                     } else {
                        j1 <<= 1;
                     }
                  }

                  int l4 = k1 & 15;
                  k++;
                  b0 = (byte)(b0 ^ l4);
               }

               this.spr_u203B_[i++] = b0;
            }

            for (int j4 = i = 0; j4 < this.spr_u00A7_; j4 = i) {
               byte[] abyte3 = this.spr_u2019_[i];
               byte b6 = this.spr_u203B_[i];
               i++;
               abyte3[j] = b6;
            }
         }
      }

      int b2;
      for (int b3 = b2 = 0; b3 < this.spr_u201D_; b3 = b2) {
         int i5 = b2 >>> 1;
         byte b7 = (byte)(this.spr_u2019_[b2 >>> this.spr_u00B6_][b2 & this.spr_u2122_] & 15 | (this.spr_u2019_[b2 >>> this.spr_u00B6_][b2 + 1 & this.spr_u2122_] & 15) << 4);
         b2 += 2;
         this.spr_u203B_[i5] = b7;
      }
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprgzda.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u000b\u000e\u0017\u000e\rL!\u0004\u0006\u0015\u000f\u0004C)\u0002\u0012\u000b");
   }
}
