package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;

public class sprpfh {
   public byte[] spr_u203C_;
   private static final byte[] spr_u201D_;
   public int spr_u2031_;

   public void spr_u2109__u2046_/* $VF was: spr℉⁆ */() {
      this.spr_u2031_ = this.spr_u2031_ + this.spr_u2031_ % 8;
   }

   public int spr_u2595__u233A_/* $VF was: spr▕⌺ */(OutputStream outputstream) throws IOException {
      int i = (this.spr_u2031_ + this.spr_u2031_ % 8) / 8;
      outputstream.write(this.spr_u203C_, 0, i);
      outputstream.flush();
      this.spr_u25D0__u2339_/* $VF was: spr◐⌹ */();
      return i;
   }

   public void spr_u25D0__u2339_/* $VF was: spr◐⌹ */() {
      sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u203C_);
      this.spr_u2031_ = 0;
   }

   public void spr_u222B__u233B_/* $VF was: spr∫⌻ */(int i) {
      boolean flag = false;

      int j;
      for (int k = j = 4; k >= 0; k = j) {
         if (!flag && (i & -33554432) != 0) {
            flag = true;
         }

         if (flag) {
            this.spr_u2030__u233B_/* $VF was: spr‰⌻ */(j).spr_u00A9__u233A_/* $VF was: spr©⌺ */(i, 32, 7);
         }

         j--;
         i <<= 7;
      }
   }

   public sprpfh spr_u2447__u233A_/* $VF was: spr⑇⌺ */(long i, int j) {
      int k;
      for (int i1 = k = j - 1; i1 >= 0; i1 = k) {
         int l = (i & 1L << k) > 0L ? 1 : 0;
         k--;
         this.spr_u2030__u233B_/* $VF was: spr‰⌻ */(l);
      }

      return this;
   }

   public sprpfh spr_u2030__u233B_/* $VF was: spr‰⌻ */(int i) {
      if (this.spr_u2031_ / 8 >= this.spr_u203C_.length) {
         byte[] abyte1 = new byte[this.spr_u203C_.length + 4];
         boolean flag = true;
         byte[] abyte = abyte1;
         System.arraycopy(this.spr_u203C_, 0, abyte, 0, this.spr_u2031_ / 8);
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u203C_);
         this.spr_u203C_ = abyte1;
      }

      sprpfh sprpfh;
      if (i == 0) {
         sprpfh = this;
         this.spr_u203C_[this.spr_u2031_ / 8] = (byte)(this.spr_u203C_[this.spr_u2031_ / 8] & ~spr_u201D_[this.spr_u2031_ % 8]);
      } else {
         sprpfh = this;
         this.spr_u203C_[this.spr_u2031_ / 8] = (byte)(this.spr_u203C_[this.spr_u2031_ / 8] | spr_u201D_[this.spr_u2031_ % 8]);
      }

      sprpfh.spr_u2031_++;
      return this;
   }

   public sprpfh() {
      byte[] abyte = new byte[1];
      boolean flag = true;
      this.spr_u203C_ = abyte;
      this.spr_u2031_ = 0;
   }

   public sprpfh spr_u00A9__u233A_/* $VF was: spr©⌺ */(long i, int j, int k) {
      int l;
      for (int j1 = l = j - 1; j1 >= j - k; j1 = l) {
         int i1 = (i & 1L << l) != 0L ? 1 : 0;
         l--;
         this.spr_u2030__u233B_/* $VF was: spr‰⌻ */(i1);
      }

      return this;
   }

   static {
      byte[] abyte = new byte[8];
      boolean flag = true;
      abyte[0] = -128;
      abyte[1] = 64;
      abyte[2] = 32;
      abyte[3] = 16;
      abyte[4] = 8;
      abyte[5] = 4;
      abyte[6] = 2;
      abyte[7] = 1;
      spr_u201D_ = abyte;
   }

   public int spr_u21AE__uFEFF__u2014_/* $VF was: spr↮﻿— */(OutputStream outputstream) throws IOException {
      int i = (this.spr_u2031_ + this.spr_u2031_ % 8) / 8;
      outputstream.write(this.spr_u203C_, 0, i);
      outputstream.flush();
      return i;
   }

   public void spr_u25A7__u233A_/* $VF was: spr▧⌺ */(BigInteger biginteger) {
      int i = (biginteger.bitLength() + biginteger.bitLength() % 8) / 8;
      BigInteger biginteger1 = BigInteger.valueOf(254L).shiftLeft(i * 8);
      boolean flag = false;

      int j;
      for (int k = j = i; k >= 0; k = j) {
         if (!flag && biginteger.and(biginteger1).compareTo(BigInteger.ZERO) != 0) {
            flag = true;
         }

         if (flag) {
            BigInteger biginteger2 = biginteger.and(biginteger1).shiftRight(8 * i - 8);
            this.spr_u2030__u233B_/* $VF was: spr‰⌻ */(j).spr_u00A9__u233A_/* $VF was: spr©⌺ */(biginteger2.intValue(), 8, 7);
         }

         j--;
         biginteger = biginteger.shiftLeft(7);
      }
   }
}
