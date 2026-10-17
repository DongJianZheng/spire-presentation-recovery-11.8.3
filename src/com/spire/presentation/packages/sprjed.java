package com.spire.presentation.packages;


import com.spire.presentation.packages.sprehd;
import com.spire.presentation.packages.sprrj;
import com.spire.presentation.packages.sprseea;
import com.spire.presentation.packages.sprtsa;
public class sprjed extends sprehd {
   private int spr_u00B6_;
   private int[] spr_u201C_;
   private static final int spr_u2018_ = 16;
   private int[] spr_u2020_;
   private static final int[] spr_u2026_;
   private int[] spr_u203C_;
   private static final int spr_u201D_ = 32;
   private int[] spr_u2031_;

   @Override
   public void spr_u2579_/* $VF was: spr╹ */(sprrj sprrj) {
      sprjed sprjedx;
      sprjed sprjedx__local16_14 = sprjedx = (sprjed)sprrj;
      super.spr_u2519__u21A1_/* $VF was: spr┙↡ */(sprjedx__local16_14);
      this.spr_u25A0__u06E9_/* $VF was: spr■۩ */(sprjedx__local16_14);
   }

   @Override
   public void spr_u2588__uFE3C_/* $VF was: spr█︼ */() {
      int i;
      for (int j8 = i = 0; j8 < 16; j8 = i) {
         int k8 = i;
         int l8 = this.spr_u203C_[i];
         i++;
         this.spr_u201C_[k8] = l8;
      }

      for (int j6 = i = 16; j6 < 68; j6 = i) {
         int j;
         int k = (j = this.spr_u201C_[i - 3]) << 15 | j >>> 17;
         int l;
         int i1 = (l = this.spr_u201C_[i - 13]) << 7 | l >>> 25;
         int[] aint = this.spr_u201C_;
         int j7 = i;
         int l7 = this.spr_u2022__u21A1_/* $VF was: spr•↡ */(this.spr_u201C_[i - 16] ^ this.spr_u201C_[i - 9] ^ k) ^ i1 ^ this.spr_u201C_[i - 6];
         i++;
         aint[j7] = l7;
      }

      for (int k6 = i = 0; k6 < 64; k6 = i) {
         int i8 = this.spr_u201C_[i];
         int k7 = i;
         i8 ^= this.spr_u201C_[i + 4];
         i++;
         this.spr_u2031_[k7] = i8;
      }

      i = this.spr_u2020_[0];
      int l3 = this.spr_u2020_[1];
      int i4 = this.spr_u2020_[2];
      int j4 = this.spr_u2020_[3];
      int k4 = this.spr_u2020_[4];
      int j1 = this.spr_u2020_[5];
      int k1 = this.spr_u2020_[6];
      int l1 = this.spr_u2020_[7];

      int i2;
      for (int l6 = i2 = 0; l6 < 16; l6 = i2) {
         int j2;
         int k2;
         int l2;
         int i3 = (l2 = (k2 = (j2 = i << 12 | i >>> 20) + k4 + spr_u2026_[i2]) << 7 | k2 >>> 25) ^ j2;
         int j3 = this.spr_u253C__u06E9_/* $VF was: spr┼۩ */(i, l3, i4) + j4 + i3 + this.spr_u2031_[i2];
         int k3 = this.spr_u2247__u21A1_/* $VF was: spr≇↡ */(k4, j1, k1) + l1 + l2 + this.spr_u201C_[i2];
         j4 = i4;
         i4 = l3 << 9 | l3 >>> 23;
         l3 = i;
         i = j3;
         l1 = k1;
         k1 = j1 << 19 | j1 >>> 13;
         j1 = k4;
         i2++;
         k4 = this.spr_u2504__u06E9_/* $VF was: spr┄۩ */(k3);
      }

      for (int i7 = i2 = 16; i7 < 64; i7 = i2) {
         int l4;
         int i5;
         int j5;
         int k5 = (j5 = (i5 = (l4 = i << 12 | i >>> 20) + k4 + spr_u2026_[i2]) << 7 | i5 >>> 25) ^ l4;
         int l5 = this.spr_u2554__u06E9_/* $VF was: spr╔۩ */(i, l3, i4) + j4 + k5 + this.spr_u2031_[i2];
         int i6 = this.spr_u2503__u21A1_/* $VF was: spr┃↡ */(k4, j1, k1) + l1 + j5 + this.spr_u201C_[i2];
         j4 = i4;
         i4 = l3 << 9 | l3 >>> 23;
         l3 = i;
         i = l5;
         l1 = k1;
         k1 = j1 << 19 | j1 >>> 13;
         j1 = k4;
         i2++;
         k4 = this.spr_u2504__u06E9_/* $VF was: spr┄۩ */(i6);
      }

      this.spr_u2020_[0] = this.spr_u2020_[0] ^ i;
      this.spr_u2020_[1] = this.spr_u2020_[1] ^ l3;
      this.spr_u2020_[2] = this.spr_u2020_[2] ^ i4;
      this.spr_u2020_[3] = this.spr_u2020_[3] ^ j4;
      this.spr_u2020_[4] = this.spr_u2020_[4] ^ k4;
      this.spr_u2020_[5] = this.spr_u2020_[5] ^ j1;
      this.spr_u2020_[6] = this.spr_u2020_[6] ^ k1;
      this.spr_u2020_[7] = this.spr_u2020_[7] ^ l1;
      this.spr_u00B6_ = 0;
   }

   @Override
   public void spr_u233C__u06E9_/* $VF was: spr⌼۩ */(long i) {
      if (this.spr_u00B6_ > 14) {
         this.spr_u203C_[this.spr_u00B6_] = 0;
         this.spr_u00B6_++;
         this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
      }

      for (sprjed sprjed = this; sprjed.spr_u00B6_ < 14; this.spr_u00B6_++) {
         sprjed = this;
         this.spr_u203C_[this.spr_u00B6_] = 0;
      }

      this.spr_u203C_[this.spr_u00B6_++] = (int)(i >>> 32);
      this.spr_u203C_[this.spr_u00B6_++] = (int)i;
   }

   static {
      int[] aint = new int[64];
      int i2 = 1;
      spr_u2026_ = aint;

      int i;
      for (int i1 = i = 0; i1 < 16; i1 = i) {
         int j = 2043430169;
         int l1 = i;
         i2 = j << i | j >>> 32 - i;
         i++;
         spr_u2026_[l1] = i2;
      }

      for (int j1 = i = 16; j1 < 64; j1 = i) {
         int l = i % 32;
         int k = 2055708042;
         int k1 = i;
         i2 = k << l | k >>> 32 - l;
         i++;
         spr_u2026_[k1] = i2;
      }
   }

   public sprjed() {
      int[] aint3 = new int[8];
      boolean flag3 = true;
      this.spr_u2020_ = aint3;
      int[] aint2 = new int[16];
      boolean flag2 = true;
      this.spr_u203C_ = aint2;
      int[] aint1 = new int[68];
      boolean flag1 = true;
      this.spr_u201C_ = aint1;
      int[] aint = new int[64];
      boolean flag = true;
      this.spr_u2031_ = aint;
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return 32;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprseea.spr_u2156__u201C_/* $VF was: spr⅖“ */(" !@");
   }

   @Override
   public void spr_u2588__u06E9_/* $VF was: spr█۩ */(byte[] abyte, int i) {
      int k = abyte[i] & 255;
      i++;
      int j = k << 24 | (abyte[i] & 255) << 16 | (abyte[++i] & 255) << 8 | abyte[++i] & 255;
      this.spr_u203C_[this.spr_u00B6_] = j;
      this.spr_u00B6_++;
      if (this.spr_u00B6_ >= 16) {
         this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
      }
   }

   public sprjed(sprjed sprjed) {
      super(sprjed);
      int[] aint3 = new int[8];
      boolean flag3 = true;
      this.spr_u2020_ = aint3;
      int[] aint2 = new int[16];
      boolean flag2 = true;
      this.spr_u203C_ = aint2;
      int[] aint1 = new int[68];
      boolean flag1 = true;
      this.spr_u201C_ = aint1;
      int[] aint = new int[64];
      boolean flag = true;
      this.spr_u2031_ = aint;
      this.spr_u25A0__u06E9_/* $VF was: spr■۩ */(sprjed);
   }

   @Override
   public sprrj spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new sprjed(this);
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      this.spr_u2547__uFE34_/* $VF was: spr╇︴ */();
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2020_[0], abyte, i + 0);
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2020_[1], abyte, i + 4);
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2020_[2], abyte, i + 8);
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2020_[3], abyte, i + 12);
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2020_[4], abyte, i + 16);
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2020_[5], abyte, i + 20);
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2020_[6], abyte, i + 24);
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2020_[7], abyte, i + 28);
      this.spr_u2504_/* $VF was: spr┄ */();
      return 32;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      super.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2020_[0] = 1937774191;
      this.spr_u2020_[1] = 1226093241;
      this.spr_u2020_[2] = 388252375;
      this.spr_u2020_[3] = -628488704;
      this.spr_u2020_[4] = -1452330820;
      this.spr_u2020_[5] = 372324522;
      this.spr_u2020_[6] = -477237683;
      this.spr_u2020_[7] = -1325724082;
      this.spr_u00B6_ = 0;
   }

   private /* synthetic */ void spr_u25A0__u06E9_(sprjed arg0) {
        System.arraycopy(arg0.spr_u2020_, 0, this.spr_u2020_, 0, this.spr_u2020_.length);
        System.arraycopy(arg0.spr_u203C_, 0, this.spr_u203C_, 0, this.spr_u203C_.length);
        this.spr_u00B6_ = arg0.spr_u00B6_;
    }

   private /* synthetic */ int spr_u2504__u06E9_(int arg0) {
        int n = arg0 << 9 | arg0 >>> 23;
        int n2 = arg0 << 17 | arg0 >>> 15;
        return arg0 ^ n ^ n2;
    }

   private int spr_u2022__u21A1_(int arg0) {
      int recoveredValue0 = (arg0 << 15);
      int recoveredValue1 = (arg0 >>> 17);
      int recoveredValue2 = (recoveredValue0 | recoveredValue1);
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (arg0 << 23);
      int recoveredValue5 = (arg0 >>> 9);
      int recoveredValue6 = (recoveredValue4 | recoveredValue5);
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = (arg0 ^ recoveredValue3);
      int recoveredValue9 = (recoveredValue8 ^ recoveredValue7);
      return (int)(recoveredValue9);
   }

   private int spr_u2503__u21A1_(int arg0, int arg1, int arg2) {
      int recoveredValue0 = (arg0 & arg1);
      int recoveredValue1 = (arg0 ^ -1);
      int recoveredValue2 = (recoveredValue1 & arg2);
      int recoveredValue3 = (recoveredValue0 | recoveredValue2);
      return (int)(recoveredValue3);
   }

   private int spr_u2247__u21A1_(int arg0, int arg1, int arg2) {
      int recoveredValue0 = (arg0 ^ arg1);
      int recoveredValue1 = (recoveredValue0 ^ arg2);
      return (int)(recoveredValue1);
   }

   private int spr_u2554__u06E9_(int arg0, int arg1, int arg2) {
      int recoveredValue0 = (arg0 & arg1);
      int recoveredValue1 = (arg0 & arg2);
      int recoveredValue2 = (recoveredValue0 | recoveredValue1);
      int recoveredValue3 = (arg1 & arg2);
      int recoveredValue4 = (recoveredValue2 | recoveredValue3);
      return (int)(recoveredValue4);
   }

   private int spr_u253C__u06E9_(int arg0, int arg1, int arg2) {
      int recoveredValue0 = (arg0 ^ arg1);
      int recoveredValue1 = (recoveredValue0 ^ arg2);
      return (int)(recoveredValue1);
   }
}
