package com.spire.presentation.packages;


import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprhel;
import com.spire.presentation.packages.sprhx;
import com.spire.presentation.packages.spriil;
import com.spire.presentation.packages.sprikl;
import com.spire.presentation.packages.sprpxe;
import com.spire.presentation.packages.sprrfi;
import com.spire.presentation.packages.sprxq;
import com.spire.presentation.packages.sprybl;
public class sprkll extends sprikl {
   private int spr_u201C_;
   private int[] spr_u2018_;
   private static final int spr_u2020_ = 32;
   private static final int spr_u2026_ = 16;
   private int[] spr_u203C_;
   private static final int[] spr_u201D_;
   private int[] spr_u2031_;

   public sprkll() {
      this(spriil.spr_u2020_);
   }

   @Override
   public void spr_u2588__u06E9_/* $VF was: spr█۩ */(byte[] abyte, int i) {
      this.spr_u2018_[this.spr_u201C_++] = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, i);
      if (this.spr_u201C_ >= 16) {
         this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
      }
   }

   static {
      int[] aint = new int[64];
      int i2 = 1;
      spr_u201D_ = aint;

      int i;
      for (int i1 = i = 0; i1 < 16; i1 = i) {
         int j = 2043430169;
         int l1 = i;
         i2 = j << i | j >>> 32 - i;
         i++;
         spr_u201D_[l1] = i2;
      }

      for (int j1 = i = 16; j1 < 64; j1 = i) {
         int l = i % 32;
         int k = 2055708042;
         int k1 = i;
         i2 = k << l | k >>> 32 - l;
         i++;
         spr_u201D_[k1] = i2;
      }
   }

   @Override
   public void spr_u224C__u00AC_/* $VF was: spr≌¬ */(sprhx sprhx) {
      sprkll sprkllx;
      sprkll sprkllx__local51_14 = sprkllx = (sprkll)sprhx;
      super.spr_u250A__u2449_/* $VF was: spr┊⑉ */(sprkllx__local51_14);
      this.spr_u2247__u244A_/* $VF was: spr≇⑊ */(sprkllx__local51_14);
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return 32;
   }

   @Override
   public void spr_u2588__uFE3C_/* $VF was: spr█︼ */() {
      int i;
      for (int k8 = i = 0; k8 < 16; k8 = i) {
         int l8 = i;
         int i9 = this.spr_u2018_[i];
         i++;
         this.spr_u203C_[l8] = i9;
      }

      for (int j7 = i = 16; j7 < 68; j7 = i) {
         int j;
         int k = (j = this.spr_u203C_[i - 3]) << 15 | j >>> 17;
         int l;
         int i1 = (l = this.spr_u203C_[i - 13]) << 7 | l >>> 25;
         int[] aint = this.spr_u203C_;
         int i8 = i;
         int j8 = this.spr_u2022__u21A1_/* $VF was: spr•↡ */(this.spr_u203C_[i - 16] ^ this.spr_u203C_[i - 9] ^ k) ^ i1 ^ this.spr_u203C_[i - 6];
         i++;
         aint[i8] = j8;
      }

      i = this.spr_u2031_[0];
      int j4 = this.spr_u2031_[1];
      int k4 = this.spr_u2031_[2];
      int l4 = this.spr_u2031_[3];
      int i5 = this.spr_u2031_[4];
      int j1 = this.spr_u2031_[5];
      int k1 = this.spr_u2031_[6];
      int l1 = this.spr_u2031_[7];

      int i2;
      for (int k7 = i2 = 0; k7 < 16; k7 = i2) {
         int j2;
         int k2;
         int l2;
         int i3 = (l2 = (k2 = (j2 = i << 12 | i >>> 20) + i5 + spr_u201D_[i2]) << 7 | k2 >>> 25) ^ j2;
         int j3;
         int k3 = (j3 = this.spr_u203C_[i2]) ^ this.spr_u203C_[i2 + 4];
         int l3 = this.spr_u253C__u06E9_/* $VF was: spr┼۩ */(i, j4, k4) + l4 + i3 + k3;
         int i4 = this.spr_u2247__u21A1_/* $VF was: spr≇↡ */(i5, j1, k1) + l1 + l2 + j3;
         l4 = k4;
         k4 = j4 << 9 | j4 >>> 23;
         j4 = i;
         i = l3;
         l1 = k1;
         k1 = j1 << 19 | j1 >>> 13;
         j1 = i5;
         i2++;
         i5 = this.spr_u2504__u06E9_/* $VF was: spr┄۩ */(i4);
      }

      for (int l7 = i2 = 16; l7 < 64; l7 = i2) {
         int j5;
         int k5;
         int l5;
         int i6 = (l5 = (k5 = (j5 = i << 12 | i >>> 20) + i5 + spr_u201D_[i2]) << 7 | k5 >>> 25) ^ j5;
         int j6;
         int k6 = (j6 = this.spr_u203C_[i2]) ^ this.spr_u203C_[i2 + 4];
         int l6 = this.spr_u2554__u06E9_/* $VF was: spr╔۩ */(i, j4, k4) + l4 + i6 + k6;
         int i7 = this.spr_u2503__u21A1_/* $VF was: spr┃↡ */(i5, j1, k1) + l1 + l5 + j6;
         l4 = k4;
         k4 = j4 << 9 | j4 >>> 23;
         j4 = i;
         i = l6;
         l1 = k1;
         k1 = j1 << 19 | j1 >>> 13;
         j1 = i5;
         i2++;
         i5 = this.spr_u2504__u06E9_/* $VF was: spr┄۩ */(i7);
      }

      this.spr_u2031_[0] = this.spr_u2031_[0] ^ i;
      this.spr_u2031_[1] = this.spr_u2031_[1] ^ j4;
      this.spr_u2031_[2] = this.spr_u2031_[2] ^ k4;
      this.spr_u2031_[3] = this.spr_u2031_[3] ^ l4;
      this.spr_u2031_[4] = this.spr_u2031_[4] ^ i5;
      this.spr_u2031_[5] = this.spr_u2031_[5] ^ j1;
      this.spr_u2031_[6] = this.spr_u2031_[6] ^ k1;
      this.spr_u2031_[7] = this.spr_u2031_[7] ^ l1;
      this.spr_u201C_ = 0;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprrfi.spr_u2156__u201C_/* $VF was: spr⅖“ */("AX!");
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      this.spr_u2547__uFE34_/* $VF was: spr╇︴ */();
      sprpxe.spr_u3020__u201D_/* $VF was: spr〠” */(this.spr_u2031_, abyte, i);
      this.spr_u2504_/* $VF was: spr┄ */();
      return 32;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      super.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2031_[0] = 1937774191;
      this.spr_u2031_[1] = 1226093241;
      this.spr_u2031_[2] = 388252375;
      this.spr_u2031_[3] = -628488704;
      this.spr_u2031_[4] = -1452330820;
      this.spr_u2031_[5] = 372324522;
      this.spr_u2031_[6] = -477237683;
      this.spr_u2031_[7] = -1325724082;
      this.spr_u201C_ = 0;
   }

   public sprkll(sprkll sprkll) {
      super(sprkll);
      int[] aint2 = new int[8];
      boolean flag2 = true;
      this.spr_u2031_ = aint2;
      int[] aint1 = new int[16];
      boolean flag1 = true;
      this.spr_u2018_ = aint1;
      int[] aint = new int[68];
      boolean flag = true;
      this.spr_u203C_ = aint;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(this.spr_u2013__u244A_/* $VF was: spr–⑊ */());
      this.spr_u2247__u244A_/* $VF was: spr≇⑊ */(sprkll);
   }

   @Override
   public void spr_u233C__u06E9_/* $VF was: spr⌼۩ */(long i) {
      if (this.spr_u201C_ > 14) {
         this.spr_u2018_[this.spr_u201C_] = 0;
         this.spr_u201C_++;
         this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
      }

      for (sprkll sprkll = this; sprkll.spr_u201C_ < 14; this.spr_u201C_++) {
         sprkll = this;
         this.spr_u2018_[this.spr_u201C_] = 0;
      }

      this.spr_u2018_[this.spr_u201C_++] = (int)(i >>> 32);
      this.spr_u2018_[this.spr_u201C_++] = (int)i;
   }

   @Override
   public sprhx spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new sprkll(this);
   }

   @Override
   public com.spire.presentation.packages.sprxq spr_u2013__u244A_() {
      com.spire.presentation.packages.spriil recoveredValue0 = ((com.spire.presentation.packages.sprikl)(this)).spr_u2020_;
      com.spire.presentation.packages.sprxq recoveredValue1 = com.spire.presentation.packages.sprhel.spr_u2546__u2449_((com.spire.presentation.packages.sprgf)(this), (int)(256), (com.spire.presentation.packages.spriil)(recoveredValue0));
      return (com.spire.presentation.packages.sprxq)(recoveredValue1);
   }

   public sprkll(spriil spriil) {
      super(spriil);
      int[] aint2 = new int[8];
      boolean flag2 = true;
      this.spr_u2031_ = aint2;
      int[] aint1 = new int[16];
      boolean flag1 = true;
      this.spr_u2018_ = aint1;
      int[] aint = new int[68];
      boolean flag = true;
      this.spr_u203C_ = aint;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(this.spr_u2013__u244A_/* $VF was: spr–⑊ */());
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   private /* synthetic */ void spr_u2247__u244A_(sprkll arg0) {
        System.arraycopy(arg0.spr_u2031_, 0, this.spr_u2031_, 0, this.spr_u2031_.length);
        System.arraycopy(arg0.spr_u2018_, 0, this.spr_u2018_, 0, this.spr_u2018_.length);
        this.spr_u201C_ = arg0.spr_u201C_;
    }

   private /* synthetic */ int spr_u2504__u06E9_(int arg0) {
        int n = arg0 << 9 | arg0 >>> 23;
        int n2 = arg0 << 17 | arg0 >>> 15;
        return arg0 ^ n ^ n2;
    }

   private int spr_u253C__u06E9_(int arg0, int arg1, int arg2) {
      int recoveredValue0 = (arg0 ^ arg1);
      int recoveredValue1 = (recoveredValue0 ^ arg2);
      return (int)(recoveredValue1);
   }

   private int spr_u2247__u21A1_(int arg0, int arg1, int arg2) {
      int recoveredValue0 = (arg0 ^ arg1);
      int recoveredValue1 = (recoveredValue0 ^ arg2);
      return (int)(recoveredValue1);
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

   private int spr_u2554__u06E9_(int arg0, int arg1, int arg2) {
      int recoveredValue0 = (arg0 & arg1);
      int recoveredValue1 = (arg0 & arg2);
      int recoveredValue2 = (recoveredValue0 | recoveredValue1);
      int recoveredValue3 = (arg1 & arg2);
      int recoveredValue4 = (recoveredValue2 | recoveredValue3);
      return (int)(recoveredValue4);
   }

   private int spr_u2503__u21A1_(int arg0, int arg1, int arg2) {
      int recoveredValue0 = (arg0 & arg1);
      int recoveredValue1 = (arg0 ^ -1);
      int recoveredValue2 = (recoveredValue1 & arg2);
      int recoveredValue3 = (recoveredValue0 | recoveredValue2);
      return (int)(recoveredValue3);
   }
}
