package com.spire.presentation.packages;

public class sprood extends sprird {
   private int spr_u2022_;
   private static final int spr_u00AE_ = -899497514;
   private int spr_u00A9_;
   private int[] spr_u2019_;
   private static final int spr_u00B6_ = 20;
   private static final int spr_u201C_ = -1894007588;
   private int spr_u2018_;
   private int spr_u2020_;
   private static final int spr_u2026_ = 1859775393;
   private int spr_u203C_;
   private static final int spr_u201D_ = 1518500249;
   private int spr_u2031_;

   @Override
   public void spr_u2588__u06E9_/* $VF was: spr█۩ */(byte[] abyte, int i) {
      int j = abyte[i] << 24 | (abyte[++i] & 255) << 16 | (abyte[++i] & 255) << 8 | abyte[++i] & 255;
      this.spr_u2019_[this.spr_u00A9_] = j;
      if (++this.spr_u00A9_ == 16) {
         this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
      }
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      int j = 0;
      super.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2022_ = 1732584193;
      this.spr_u2031_ = -271733879;
      this.spr_u2020_ = -1732584194;
      this.spr_u203C_ = 271733878;
      this.spr_u2018_ = -1009589776;
      this.spr_u00A9_ = 0;

      for (int i = 0; j != this.spr_u2019_.length; j = i) {
         this.spr_u2019_[i++] = 0;
      }
   }

   public sprood() {
      int[] aint = new int[80];
      boolean flag = true;
      this.spr_u2019_ = aint;
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return 20;
   }

   public String spr_u2589_/* $VF was: spr▉ */() {
      return "SHA-1";
   }

   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      this.spr_u2547__uFE34_/* $VF was: spr╇︴ */();
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2022_, abyte, i);
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2031_, abyte, i + 4);
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2020_, abyte, i + 8);
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u203C_, abyte, i + 12);
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2018_, abyte, i + 16);
      this.spr_u2504_/* $VF was: spr┄ */();
      return 20;
   }

   @Override
   public void spr_u233C__u06E9_/* $VF was: spr⌼۩ */(long i) {
      if (this.spr_u00A9_ > 14) {
         this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
      }

      this.spr_u2019_[14] = (int)(i >>> 32);
      this.spr_u2019_[15] = (int)(i & -1L);
   }

   @Override
   public void spr_u2588__uFE3C_/* $VF was: spr█︼ */() {
      int i;
      for (int j7 = i = 16; j7 < 80; j7 = i) {
         int j = this.spr_u2019_[i - 3] ^ this.spr_u2019_[i - 8] ^ this.spr_u2019_[i - 14] ^ this.spr_u2019_[i - 16];
         int k7 = i;
         int l7 = j << 1 | j >>> 31;
         i++;
         this.spr_u2019_[k7] = l7;
      }

      i = this.spr_u2022_;
      int l1 = this.spr_u2031_;
      int k = this.spr_u2020_;
      int l = this.spr_u203C_;
      int i1 = this.spr_u2018_;
      int j1 = 0;

      int k1;
      for (int i5 = k1 = 0; i5 < 4; i5 = k1) {
         int j6 = (i << 5 | i >>> 27) + this.spr_u3004__u06E9_/* $VF was: spr〄۩ */(l1, k, l) + this.spr_u2019_[j1];
         j1++;
         int i4 = i1 + j6 + 1518500249;
         int i2 = l1 << 30 | l1 >>> 2;
         j6 = (i4 << 5 | i4 >>> 27) + this.spr_u3004__u06E9_/* $VF was: spr〄۩ */(i, i2, k) + this.spr_u2019_[j1];
         j1++;
         int i3 = l + j6 + 1518500249;
         i = i << 30 | i >>> 2;
         j6 = (i3 << 5 | i3 >>> 27) + this.spr_u3004__u06E9_/* $VF was: spr〄۩ */(i4, i, i2) + this.spr_u2019_[j1];
         j1++;
         k += j6 + 1518500249;
         i1 = i4 << 30 | i4 >>> 2;
         j6 = (k << 5 | k >>> 27) + this.spr_u3004__u06E9_/* $VF was: spr〄۩ */(i3, i1, i) + this.spr_u2019_[j1];
         j1++;
         l1 = i2 + j6 + 1518500249;
         l = i3 << 30 | i3 >>> 2;
         j6 = (l1 << 5 | l1 >>> 27) + this.spr_u3004__u06E9_/* $VF was: spr〄۩ */(k, l, i1) + this.spr_u2019_[j1];
         j1++;
         i += j6 + 1518500249;
         i5 = k << 30;
         k1++;
         k = i5 | k >>> 2;
      }

      for (int j5 = k1 = 0; j5 < 4; j5 = k1) {
         int k6 = (i << 5 | i >>> 27) + this.spr_u2504__u21A1_/* $VF was: spr┄↡ */(l1, k, l) + this.spr_u2019_[j1];
         j1++;
         int j4 = i1 + k6 + 1859775393;
         int j2 = l1 << 30 | l1 >>> 2;
         k6 = (j4 << 5 | j4 >>> 27) + this.spr_u2504__u21A1_/* $VF was: spr┄↡ */(i, j2, k) + this.spr_u2019_[j1];
         j1++;
         int j3 = l + k6 + 1859775393;
         i = i << 30 | i >>> 2;
         k6 = (j3 << 5 | j3 >>> 27) + this.spr_u2504__u21A1_/* $VF was: spr┄↡ */(j4, i, j2) + this.spr_u2019_[j1];
         j1++;
         k += k6 + 1859775393;
         i1 = j4 << 30 | j4 >>> 2;
         k6 = (k << 5 | k >>> 27) + this.spr_u2504__u21A1_/* $VF was: spr┄↡ */(j3, i1, i) + this.spr_u2019_[j1];
         j1++;
         l1 = j2 + k6 + 1859775393;
         l = j3 << 30 | j3 >>> 2;
         k6 = (l1 << 5 | l1 >>> 27) + this.spr_u2504__u21A1_/* $VF was: spr┄↡ */(k, l, i1) + this.spr_u2019_[j1];
         j1++;
         i += k6 + 1859775393;
         j5 = k << 30;
         k1++;
         k = j5 | k >>> 2;
      }

      for (int k5 = k1 = 0; k5 < 4; k5 = k1) {
         int l6 = (i << 5 | i >>> 27) + this.spr_u2532__u06E9_/* $VF was: spr┲۩ */(l1, k, l) + this.spr_u2019_[j1];
         j1++;
         int k4 = i1 + l6 + -1894007588;
         int k2 = l1 << 30 | l1 >>> 2;
         l6 = (k4 << 5 | k4 >>> 27) + this.spr_u2532__u06E9_/* $VF was: spr┲۩ */(i, k2, k) + this.spr_u2019_[j1];
         j1++;
         int k3 = l + l6 + -1894007588;
         i = i << 30 | i >>> 2;
         l6 = (k3 << 5 | k3 >>> 27) + this.spr_u2532__u06E9_/* $VF was: spr┲۩ */(k4, i, k2) + this.spr_u2019_[j1];
         j1++;
         k += l6 + -1894007588;
         i1 = k4 << 30 | k4 >>> 2;
         l6 = (k << 5 | k >>> 27) + this.spr_u2532__u06E9_/* $VF was: spr┲۩ */(k3, i1, i) + this.spr_u2019_[j1];
         j1++;
         l1 = k2 + l6 + -1894007588;
         l = k3 << 30 | k3 >>> 2;
         l6 = (l1 << 5 | l1 >>> 27) + this.spr_u2532__u06E9_/* $VF was: spr┲۩ */(k, l, i1) + this.spr_u2019_[j1];
         j1++;
         i += l6 + -1894007588;
         k5 = k << 30;
         k1++;
         k = k5 | k >>> 2;
      }

      for (int l5 = k1 = 0; l5 <= 3; l5 = k1) {
         int i7 = (i << 5 | i >>> 27) + this.spr_u2504__u21A1_/* $VF was: spr┄↡ */(l1, k, l) + this.spr_u2019_[j1];
         j1++;
         int l4 = i1 + i7 + -899497514;
         int l2 = l1 << 30 | l1 >>> 2;
         i7 = (l4 << 5 | l4 >>> 27) + this.spr_u2504__u21A1_/* $VF was: spr┄↡ */(i, l2, k) + this.spr_u2019_[j1];
         j1++;
         int l3 = l + i7 + -899497514;
         i = i << 30 | i >>> 2;
         i7 = (l3 << 5 | l3 >>> 27) + this.spr_u2504__u21A1_/* $VF was: spr┄↡ */(l4, i, l2) + this.spr_u2019_[j1];
         j1++;
         k += i7 + -899497514;
         i1 = l4 << 30 | l4 >>> 2;
         i7 = (k << 5 | k >>> 27) + this.spr_u2504__u21A1_/* $VF was: spr┄↡ */(l3, i1, i) + this.spr_u2019_[j1];
         j1++;
         l1 = l2 + i7 + -899497514;
         l = l3 << 30 | l3 >>> 2;
         i7 = (l1 << 5 | l1 >>> 27) + this.spr_u2504__u21A1_/* $VF was: spr┄↡ */(k, l, i1) + this.spr_u2019_[j1];
         j1++;
         i += i7 + -899497514;
         l5 = k << 30;
         k1++;
         k = l5 | k >>> 2;
      }

      this.spr_u2022_ += i;
      this.spr_u2031_ += l1;
      this.spr_u2020_ += k;
      this.spr_u203C_ += l;
      this.spr_u2018_ += i1;
      this.spr_u00A9_ = 0;

      for (int i6 = k1 = 0; i6 < 16; i6 = k1) {
         this.spr_u2019_[k1++] = 0;
      }
   }

   private int spr_u3004__u06E9_(int a, int b, int c) {
      return (a & b) | (~a & c);
   }

   private int spr_u2504__u21A1_(int a, int b, int c) {
      return a ^ b ^ c;
   }

   private int spr_u2532__u06E9_(int a, int b, int c) {
      return (a & b) | (a & c) | (b & c);
   }
}
