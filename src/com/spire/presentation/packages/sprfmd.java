package com.spire.presentation.packages;


import com.spire.presentation.packages.sprehd;
import com.spire.presentation.packages.sprrj;
public class sprfmd extends sprehd {
   private int[] spr_uFE3C_;
   private int spr_u2023_;
   private static final int spr_u2013_ = 12;
   private static final int spr_uFEFF__u2014_ = 6;
   private static final int spr_u00AC_ = 4;
   private static final int spr_uFE3B_ = 17;
   private int spr_u203B_;
   private static final int spr_u00A7_ = 9;
   private static final int spr_u2046_ = 5;
   private static final int spr_u2122_ = 21;
   private int spr_u2021_;
   private static final int spr_u2022_ = 10;
   private static final int spr_u00AE_ = 15;
   private static final int spr_u00A9_ = 16;
   private int spr_u2019_;
   private static final int spr_u00B6_ = 23;
   private static final int spr_u201C_ = 14;
   private static final int spr_u2018_ = 11;
   private static final int spr_u2020_ = 22;
   private int spr_u2026_;
   private static final int spr_u203C_ = 7;
   private static final int spr_u201D_ = 16;
   private static final int spr_u2031_ = 20;

   @Override
   public void spr_u2579_/* $VF was: spr╹ */(sprrj sprrj) {
      sprfmd sprfmd = (sprfmd)sprrj;
      this.spr_u257D__u06E9_/* $VF was: spr╽۩ */(sprfmd);
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      this.spr_u2547__uFE34_/* $VF was: spr╇︴ */();
      this.spr_u2444__u21A1_/* $VF was: spr⑄↡ */(this.spr_u2023_, abyte, i);
      this.spr_u2444__u21A1_/* $VF was: spr⑄↡ */(this.spr_u2019_, abyte, i + 4);
      this.spr_u2444__u21A1_/* $VF was: spr⑄↡ */(this.spr_u2021_, abyte, i + 8);
      this.spr_u2444__u21A1_/* $VF was: spr⑄↡ */(this.spr_u2026_, abyte, i + 12);
      this.spr_u2504_/* $VF was: spr┄ */();
      return 16;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      int j = 0;
      super.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2023_ = 1732584193;
      this.spr_u2019_ = -271733879;
      this.spr_u2021_ = -1732584194;
      this.spr_u2026_ = 271733878;
      this.spr_u203B_ = 0;

      for (int i = 0; j != this.spr_uFE3C_.length; j = i) {
         this.spr_uFE3C_[i++] = 0;
      }
   }

   public sprfmd(sprfmd sprfmd) {
      super(sprfmd);
      int[] aint = new int[16];
      boolean flag = true;
      this.spr_uFE3C_ = aint;
      this.spr_u257D__u06E9_/* $VF was: spr╽۩ */(sprfmd);
   }

   @Override
   public void spr_u233C__u06E9_/* $VF was: spr⌼۩ */(long i) {
      if (this.spr_u203B_ > 14) {
         this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
      }

      this.spr_uFE3C_[14] = (int)(i & -1L);
      this.spr_uFE3C_[15] = (int)(i >>> 32);
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return 16;
   }

   public sprfmd() {
      int[] aint = new int[16];
      boolean flag = true;
      this.spr_uFE3C_ = aint;
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u2588__u06E9_/* $VF was: spr█۩ */(byte[] abyte, int i) {
      this.spr_uFE3C_[this.spr_u203B_++] = abyte[i] & 255 | (abyte[i + 1] & 255) << 8 | (abyte[i + 2] & 255) << 16 | (abyte[i + 3] & 255) << 24;
      if (this.spr_u203B_ == 16) {
         this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
      }
   }

   @Override
   public sprrj spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new sprfmd(this);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return "MD5";
   }

   @Override
   public void spr_u2588__uFE3C_/* $VF was: spr█︼ */() {
      int i = this.spr_u2023_;
      int j = this.spr_u2019_;
      int k = this.spr_u2021_;
      int l = this.spr_u2026_;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(j, k, l) + this.spr_uFE3C_[0] + -680876936, 7) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(i, j, k) + this.spr_uFE3C_[1] + -389564586, 12) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(l, i, j) + this.spr_uFE3C_[2] + 606105819, 17) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(k, l, i) + this.spr_uFE3C_[3] + -1044525330, 22) + k;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(j, k, l) + this.spr_uFE3C_[4] + -176418897, 7) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(i, j, k) + this.spr_uFE3C_[5] + 1200080426, 12) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(l, i, j) + this.spr_uFE3C_[6] + -1473231341, 17) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(k, l, i) + this.spr_uFE3C_[7] + -45705983, 22) + k;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(j, k, l) + this.spr_uFE3C_[8] + 1770035416, 7) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(i, j, k) + this.spr_uFE3C_[9] + -1958414417, 12) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(l, i, j) + this.spr_uFE3C_[10] + -42063, 17) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(k, l, i) + this.spr_uFE3C_[11] + -1990404162, 22) + k;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(j, k, l) + this.spr_uFE3C_[12] + 1804603682, 7) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(i, j, k) + this.spr_uFE3C_[13] + -40341101, 12) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(l, i, j) + this.spr_uFE3C_[14] + -1502002290, 17) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(k, l, i) + this.spr_uFE3C_[15] + 1236535329, 22) + k;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(j, k, l) + this.spr_uFE3C_[1] + -165796510, 5) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(i, j, k) + this.spr_uFE3C_[6] + -1069501632, 9) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(l, i, j) + this.spr_uFE3C_[11] + 643717713, 14) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(k, l, i) + this.spr_uFE3C_[0] + -373897302, 20) + k;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(j, k, l) + this.spr_uFE3C_[5] + -701558691, 5) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(i, j, k) + this.spr_uFE3C_[10] + 38016083, 9) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(l, i, j) + this.spr_uFE3C_[15] + -660478335, 14) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(k, l, i) + this.spr_uFE3C_[4] + -405537848, 20) + k;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(j, k, l) + this.spr_uFE3C_[9] + 568446438, 5) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(i, j, k) + this.spr_uFE3C_[14] + -1019803690, 9) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(l, i, j) + this.spr_uFE3C_[3] + -187363961, 14) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(k, l, i) + this.spr_uFE3C_[8] + 1163531501, 20) + k;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(j, k, l) + this.spr_uFE3C_[13] + -1444681467, 5) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(i, j, k) + this.spr_uFE3C_[2] + -51403784, 9) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(l, i, j) + this.spr_uFE3C_[7] + 1735328473, 14) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(k, l, i) + this.spr_uFE3C_[12] + -1926607734, 20) + k;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(j, k, l) + this.spr_uFE3C_[5] + -378558, 4) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(i, j, k) + this.spr_uFE3C_[8] + -2022574463, 11) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(l, i, j) + this.spr_uFE3C_[11] + 1839030562, 16) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(k, l, i) + this.spr_uFE3C_[14] + -35309556, 23) + k;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(j, k, l) + this.spr_uFE3C_[1] + -1530992060, 4) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(i, j, k) + this.spr_uFE3C_[4] + 1272893353, 11) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(l, i, j) + this.spr_uFE3C_[7] + -155497632, 16) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(k, l, i) + this.spr_uFE3C_[10] + -1094730640, 23) + k;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(j, k, l) + this.spr_uFE3C_[13] + 681279174, 4) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(i, j, k) + this.spr_uFE3C_[0] + -358537222, 11) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(l, i, j) + this.spr_uFE3C_[3] + -722521979, 16) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(k, l, i) + this.spr_uFE3C_[6] + 76029189, 23) + k;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(j, k, l) + this.spr_uFE3C_[9] + -640364487, 4) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(i, j, k) + this.spr_uFE3C_[12] + -421815835, 11) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(l, i, j) + this.spr_uFE3C_[15] + 530742520, 16) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(k, l, i) + this.spr_uFE3C_[2] + -995338651, 23) + k;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(j, k, l) + this.spr_uFE3C_[0] + -198630844, 6) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(i, j, k) + this.spr_uFE3C_[7] + 1126891415, 10) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(l, i, j) + this.spr_uFE3C_[14] + -1416354905, 15) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(k, l, i) + this.spr_uFE3C_[5] + -57434055, 21) + k;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(j, k, l) + this.spr_uFE3C_[12] + 1700485571, 6) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(i, j, k) + this.spr_uFE3C_[3] + -1894986606, 10) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(l, i, j) + this.spr_uFE3C_[10] + -1051523, 15) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(k, l, i) + this.spr_uFE3C_[1] + -2054922799, 21) + k;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(j, k, l) + this.spr_uFE3C_[8] + 1873313359, 6) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(i, j, k) + this.spr_uFE3C_[15] + -30611744, 10) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(l, i, j) + this.spr_uFE3C_[6] + -1560198380, 15) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(k, l, i) + this.spr_uFE3C_[13] + 1309151649, 21) + k;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(j, k, l) + this.spr_uFE3C_[4] + -145523070, 6) + j;
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(i, j, k) + this.spr_uFE3C_[11] + -1120210379, 10) + i;
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(l, i, j) + this.spr_uFE3C_[2] + 718787259, 15) + l;
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u2557__u06E9_/* $VF was: spr╗۩ */(k, l, i) + this.spr_uFE3C_[9] + -343485551, 21) + k;
      this.spr_u2023_ += i;
      this.spr_u2019_ += j;
      this.spr_u2021_ += k;
      this.spr_u2026_ += l;
      this.spr_u203B_ = 0;

      int i1;
      for (int j1 = i1 = 0; j1 != this.spr_uFE3C_.length; j1 = i1) {
         this.spr_uFE3C_[i1++] = 0;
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

   private void spr_u2444__u21A1_(int arg0, byte[] arg1, int arg2) {
      arg1[arg2] = (byte)arg0;
      arg1[arg2 + 1] = (byte)(arg0 >>> 8);
      arg1[arg2 + 2] = (byte)(arg0 >>> 16);
      arg1[arg2 + 3] = (byte)(arg0 >>> 24);
   }

   private /* synthetic */ void spr_u257D__u06E9_(sprfmd arg0) {
        sprfmd sprfmd2 = arg0;
        sprfmd sprfmd3 = this;
        sprfmd sprfmd4 = arg0;
        super.spr_u2519__u21A1_((sprehd)arg0);
        this.spr_u2023_ = sprfmd4.spr_u2023_;
        sprfmd3.spr_u2019_ = sprfmd4.spr_u2019_;
        sprfmd3.spr_u2021_ = arg0.spr_u2021_;
        this.spr_u2026_ = sprfmd2.spr_u2026_;
        System.arraycopy(sprfmd2.spr_uFE3C_, 0, this.spr_uFE3C_, 0, arg0.spr_uFE3C_.length);
        this.spr_u203B_ = arg0.spr_u203B_;
    }
}
