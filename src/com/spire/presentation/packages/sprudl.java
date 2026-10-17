package com.spire.presentation.packages;


import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprhel;
import com.spire.presentation.packages.sprhx;
import com.spire.presentation.packages.spriil;
import com.spire.presentation.packages.sprikl;
import com.spire.presentation.packages.sprpxe;
import com.spire.presentation.packages.sprvu;
import com.spire.presentation.packages.sprxq;
import com.spire.presentation.packages.sprybl;
public class sprudl extends sprikl implements sprvu {
   private static final int spr_uFE3C_ = 9;
   private int spr_u2023_;
   private int spr_u2013_;
   private int spr_uFEFF__u2014_;
   private int[] spr_u00AC_;
   private static final int spr_uFE3B_ = 6;
   private static final int spr_u203B_ = 12;
   private static final int spr_u00A7_ = 15;
   private int spr_u2046_;
   private static final int spr_u2122_ = 23;
   private static final int spr_u2021_ = 14;
   private static final int spr_u2022_ = 5;
   private static final int spr_u00AE_ = 17;
   private static final int spr_u00A9_ = 20;
   private static final int spr_u2019_ = 22;
   private static final int spr_u00B6_ = 11;
   private static final int spr_u201C_ = 7;
   private static final int spr_u2018_ = 10;
   private static final int spr_u2020_ = 4;
   private int spr_u2026_;
   private static final int spr_u203C_ = 16;
   private static final int spr_u201D_ = 16;
   private static final int spr_u2031_ = 21;

   public sprudl(byte[] abyte) {
      super(abyte);
      int j = 0;
      int[] aint1 = new int[16];
      boolean flag = true;
      this.spr_u00AC_ = aint1;
      this.spr_u2026_ = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 16);
      this.spr_uFEFF__u2014_ = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 20);
      this.spr_u2013_ = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 24);
      this.spr_u2046_ = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 28);
      this.spr_u2023_ = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 32);

      for (int i = 0; j != this.spr_u2023_; j = i) {
         int[] aint = this.spr_u00AC_;
         int k = i;
         int l = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 36 + i * 4);
         i++;
         aint[k] = l;
      }
   }

   public sprudl(sprudl sprudl) {
      super(sprudl);
      int[] aint = new int[16];
      boolean flag = true;
      this.spr_u00AC_ = aint;
      this.spr_u215B__u2449_/* $VF was: spr⅛⑉ */(sprudl);
   }

   @Override
   public void spr_u224C__u00AC_/* $VF was: spr≌¬ */(sprhx sprhx) {
      sprudl sprudl = (sprudl)sprhx;
      this.spr_u215B__u2449_/* $VF was: spr⅛⑉ */(sprudl);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return "MD5";
   }

   @Override
   public com.spire.presentation.packages.sprxq spr_u2013__u244A_() {
      com.spire.presentation.packages.spriil recoveredValue0 = ((com.spire.presentation.packages.sprikl)(this)).spr_u2020_;
      com.spire.presentation.packages.sprxq recoveredValue1 = com.spire.presentation.packages.sprhel.spr_u06E9__u244A_((com.spire.presentation.packages.sprgf)(this), (com.spire.presentation.packages.spriil)(recoveredValue0));
      return (com.spire.presentation.packages.sprxq)(recoveredValue1);
   }

   @Override
   public byte[] spr_u322D__u20DF__uFEFF__u2014_/* $VF was: spr㈭⃟﻿— */() {
      byte[] abyte1 = new byte[36 + this.spr_u2023_ * 4 + 1];
      boolean flag = true;
      byte[] abyte = abyte1;
      int j = 0;
      super.spr_u2153__u06E9_/* $VF was: spr⅓۩ */(abyte);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2026_, abyte, 16);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_uFEFF__u2014_, abyte, 20);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2013_, abyte, 24);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2046_, abyte, 28);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2023_, abyte, 32);

      for (int i = 0; j != this.spr_u2023_; j = i) {
         sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u00AC_[i], abyte, 36 + i++ * 4);
      }

      abyte[abyte.length - 1] = (byte)((sprikl)this).spr_u2020_.ordinal();
      return abyte;
   }

   public sprudl() {
      this(spriil.spr_u2020_);
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      this.spr_u2547__uFE34_/* $VF was: spr╇︴ */();
      sprpxe.spr_u2581__u201D_/* $VF was: spr▁” */(this.spr_u2026_, abyte, i);
      sprpxe.spr_u2581__u201D_/* $VF was: spr▁” */(this.spr_uFEFF__u2014_, abyte, i + 4);
      sprpxe.spr_u2581__u201D_/* $VF was: spr▁” */(this.spr_u2013_, abyte, i + 8);
      sprpxe.spr_u2581__u201D_/* $VF was: spr▁” */(this.spr_u2046_, abyte, i + 12);
      this.spr_u2504_/* $VF was: spr┄ */();
      return 16;
   }

   public sprudl(spriil spriil) {
      super(spriil);
      int[] aint = new int[16];
      boolean flag = true;
      this.spr_u00AC_ = aint;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprhel.spr_u2546__u2449_/* $VF was: spr╆⑉ */(this, 64, spriil));
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return 16;
   }

   @Override
   public void spr_u2588__u06E9_/* $VF was: spr█۩ */(byte[] abyte, int i) {
      this.spr_u00AC_[this.spr_u2023_++] = sprpxe.spr_u2503__u201D_/* $VF was: spr┃” */(abyte, i);
      if (this.spr_u2023_ == 16) {
         this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
      }
   }

   @Override
   public sprhx spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new sprudl(this);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      int j = 0;
      super.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2026_ = 1732584193;
      this.spr_uFEFF__u2014_ = -271733879;
      this.spr_u2013_ = -1732584194;
      this.spr_u2046_ = 271733878;
      this.spr_u2023_ = 0;

      for (int i = 0; j != this.spr_u00AC_.length; j = i) {
         this.spr_u00AC_[i++] = 0;
      }
   }

   @Override
   public void spr_u233C__u06E9_/* $VF was: spr⌼۩ */(long i) {
      if (this.spr_u2023_ > 14) {
         this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
      }

      this.spr_u00AC_[14] = (int)(i & -1L);
      this.spr_u00AC_[15] = (int)(i >>> 32);
   }

   @Override
   public void spr_u2588__uFE3C_/* $VF was: spr█︼ */() {
      int i = this.spr_u2026_;
      int j = this.spr_uFEFF__u2014_;
      int k = this.spr_u2013_;
      int l = this.spr_u2046_;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(j, k, l) + this.spr_u00AC_[0] + -680876936, 7) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(i, j, k) + this.spr_u00AC_[1] + -389564586, 12) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(l, i, j) + this.spr_u00AC_[2] + 606105819, 17) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(k, l, i) + this.spr_u00AC_[3] + -1044525330, 22) + k;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(j, k, l) + this.spr_u00AC_[4] + -176418897, 7) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(i, j, k) + this.spr_u00AC_[5] + 1200080426, 12) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(l, i, j) + this.spr_u00AC_[6] + -1473231341, 17) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(k, l, i) + this.spr_u00AC_[7] + -45705983, 22) + k;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(j, k, l) + this.spr_u00AC_[8] + 1770035416, 7) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(i, j, k) + this.spr_u00AC_[9] + -1958414417, 12) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(l, i, j) + this.spr_u00AC_[10] + -42063, 17) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(k, l, i) + this.spr_u00AC_[11] + -1990404162, 22) + k;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(j, k, l) + this.spr_u00AC_[12] + 1804603682, 7) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(i, j, k) + this.spr_u00AC_[13] + -40341101, 12) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(l, i, j) + this.spr_u00AC_[14] + -1502002290, 17) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(k, l, i) + this.spr_u00AC_[15] + 1236535329, 22) + k;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(j, k, l) + this.spr_u00AC_[1] + -165796510, 5) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(i, j, k) + this.spr_u00AC_[6] + -1069501632, 9) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(l, i, j) + this.spr_u00AC_[11] + 643717713, 14) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(k, l, i) + this.spr_u00AC_[0] + -373897302, 20) + k;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(j, k, l) + this.spr_u00AC_[5] + -701558691, 5) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(i, j, k) + this.spr_u00AC_[10] + 38016083, 9) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(l, i, j) + this.spr_u00AC_[15] + -660478335, 14) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(k, l, i) + this.spr_u00AC_[4] + -405537848, 20) + k;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(j, k, l) + this.spr_u00AC_[9] + 568446438, 5) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(i, j, k) + this.spr_u00AC_[14] + -1019803690, 9) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(l, i, j) + this.spr_u00AC_[3] + -187363961, 14) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(k, l, i) + this.spr_u00AC_[8] + 1163531501, 20) + k;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(j, k, l) + this.spr_u00AC_[13] + -1444681467, 5) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(i, j, k) + this.spr_u00AC_[2] + -51403784, 9) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(l, i, j) + this.spr_u00AC_[7] + 1735328473, 14) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(k, l, i) + this.spr_u00AC_[12] + -1926607734, 20) + k;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(j, k, l) + this.spr_u00AC_[5] + -378558, 4) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(i, j, k) + this.spr_u00AC_[8] + -2022574463, 11) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(l, i, j) + this.spr_u00AC_[11] + 1839030562, 16) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(k, l, i) + this.spr_u00AC_[14] + -35309556, 23) + k;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(j, k, l) + this.spr_u00AC_[1] + -1530992060, 4) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(i, j, k) + this.spr_u00AC_[4] + 1272893353, 11) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(l, i, j) + this.spr_u00AC_[7] + -155497632, 16) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(k, l, i) + this.spr_u00AC_[10] + -1094730640, 23) + k;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(j, k, l) + this.spr_u00AC_[13] + 681279174, 4) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(i, j, k) + this.spr_u00AC_[0] + -358537222, 11) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(l, i, j) + this.spr_u00AC_[3] + -722521979, 16) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(k, l, i) + this.spr_u00AC_[6] + 76029189, 23) + k;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(j, k, l) + this.spr_u00AC_[9] + -640364487, 4) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(i, j, k) + this.spr_u00AC_[12] + -421815835, 11) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(l, i, j) + this.spr_u00AC_[15] + 530742520, 16) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(k, l, i) + this.spr_u00AC_[2] + -995338651, 23) + k;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(j, k, l) + this.spr_u00AC_[0] + -198630844, 6) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(i, j, k) + this.spr_u00AC_[7] + 1126891415, 10) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(l, i, j) + this.spr_u00AC_[14] + -1416354905, 15) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(k, l, i) + this.spr_u00AC_[5] + -57434055, 21) + k;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(j, k, l) + this.spr_u00AC_[12] + 1700485571, 6) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(i, j, k) + this.spr_u00AC_[3] + -1894986606, 10) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(l, i, j) + this.spr_u00AC_[10] + -1051523, 15) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(k, l, i) + this.spr_u00AC_[1] + -2054922799, 21) + k;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(j, k, l) + this.spr_u00AC_[8] + 1873313359, 6) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(i, j, k) + this.spr_u00AC_[15] + -30611744, 10) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(l, i, j) + this.spr_u00AC_[6] + -1560198380, 15) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(k, l, i) + this.spr_u00AC_[13] + 1309151649, 21) + k;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(j, k, l) + this.spr_u00AC_[4] + -145523070, 6) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(i, j, k) + this.spr_u00AC_[11] + -1120210379, 10) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(l, i, j) + this.spr_u00AC_[2] + 718787259, 15) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(k, l, i) + this.spr_u00AC_[9] + -343485551, 21) + k;
      this.spr_u2026_ += i;
      this.spr_uFEFF__u2014_ += j;
      this.spr_u2013_ += k;
      this.spr_u2046_ += l;
      this.spr_u2023_ = 0;

      int i1;
      for (int j1 = i1 = 0; j1 != this.spr_u00AC_.length; j1 = i1) {
         this.spr_u00AC_[i1++] = 0;
      }
   }

   
       private /* synthetic */ int spr_u244A__u06E9_(int arg0, int arg1, int arg2) {
           return arg0 & arg1 | ~arg0 & arg2;
       }

   
       private /* synthetic */ int spr_u2440__u21A1_(int arg0, int arg1, int arg2) {
           return arg0 & arg2 | arg1 & ~arg2;
       }

   
       private /* synthetic */ int spr_u233E__u06E9_(int arg0, int arg1, int arg2) {
           return arg0 ^ arg1 ^ arg2;
       }

   
       private /* synthetic */ int spr_u00AE__u2021_(int arg0, int arg1) {
           return arg0 << arg1 | arg0 >>> 32 - arg1;
       }

   private int spr_u2557__u06E9_(int arg0, int arg1, int arg2) {
      return arg1 ^ (arg0 | ~arg2);
   }

   private /* synthetic */ void spr_u215B__u2449_(sprudl arg0) {
        sprudl sprudl2 = arg0;
        sprudl sprudl3 = this;
        sprudl sprudl4 = arg0;
        super.spr_u250A__u2449_((sprikl)arg0);
        this.spr_u2026_ = sprudl4.spr_u2026_;
        sprudl3.spr_uFEFF__u2014_ = sprudl4.spr_uFEFF__u2014_;
        sprudl3.spr_u2013_ = arg0.spr_u2013_;
        this.spr_u2046_ = sprudl2.spr_u2046_;
        System.arraycopy(sprudl2.spr_u00AC_, 0, this.spr_u00AC_, 0, arg0.spr_u00AC_.length);
        this.spr_u2023_ = arg0.spr_u2023_;
    }
}
