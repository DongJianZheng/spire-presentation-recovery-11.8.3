package com.spire.presentation.packages;

public class sprand extends sprehd {
   private int spr_u00B6_;
   private int spr_u201C_;
   private int spr_u2018_;
   private static final int spr_u2020_ = 20;
   private int[] spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   @Override
   public void spr_u233C__u06E9_/* $VF was: spr⌼۩ */(long i) {
      if (this.spr_u2018_ > 14) {
         this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
      }

      this.spr_u2026_[14] = (int)(i & -1L);
      this.spr_u2026_[15] = (int)(i >>> 32);
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      this.spr_u2547__uFE34_/* $VF was: spr╇︴ */();
      this.spr_u2444__u21A1_/* $VF was: spr⑄↡ */(this.spr_u203C_, abyte, i);
      this.spr_u2444__u21A1_/* $VF was: spr⑄↡ */(this.spr_u2031_, abyte, i + 4);
      this.spr_u2444__u21A1_/* $VF was: spr⑄↡ */(this.spr_u201C_, abyte, i + 8);
      this.spr_u2444__u21A1_/* $VF was: spr⑄↡ */(this.spr_u201D_, abyte, i + 12);
      this.spr_u2444__u21A1_/* $VF was: spr⑄↡ */(this.spr_u00B6_, abyte, i + 16);
      this.spr_u2504_/* $VF was: spr┄ */();
      return 20;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return "RIPEMD160";
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      int j = 0;
      super.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u203C_ = 1732584193;
      this.spr_u2031_ = -271733879;
      this.spr_u201C_ = -1732584194;
      this.spr_u201D_ = 271733878;
      this.spr_u00B6_ = -1009589776;
      this.spr_u2018_ = 0;

      for (int i = 0; j != this.spr_u2026_.length; j = i) {
         this.spr_u2026_[i++] = 0;
      }
   }

   @Override
   public void spr_u2588__u06E9_/* $VF was: spr█۩ */(byte[] abyte, int i) {
      this.spr_u2026_[this.spr_u2018_++] = abyte[i] & 255 | (abyte[i + 1] & 255) << 8 | (abyte[i + 2] & 255) << 16 | (abyte[i + 3] & 255) << 24;
      if (this.spr_u2018_ == 16) {
         this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
      }
   }

   @Override
   public void spr_u2588__uFE3C_/* $VF was: spr█︼ */() {
      int j = this.spr_u203C_;
      int i = this.spr_u203C_;
      int l = this.spr_u2031_;
      int k = this.spr_u2031_;
      int j1 = this.spr_u201C_;
      int i1 = this.spr_u201C_;
      int l1 = this.spr_u201D_;
      int k1 = this.spr_u201D_;
      int j2 = this.spr_u00B6_;
      int i2 = this.spr_u00B6_;
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(k, i1, k1) + this.spr_u2026_[0], 11) + i2;
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1, 10);
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2 + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(i, k, i1) + this.spr_u2026_[1], 14) + k1;
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k, 10);
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1 + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(i2, i, k) + this.spr_u2026_[2], 15) + i1;
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i, 10);
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1 + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(k1, i2, i) + this.spr_u2026_[3], 12) + k;
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2, 10);
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(i1, k1, i2) + this.spr_u2026_[4], 5) + i;
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1, 10);
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(k, i1, k1) + this.spr_u2026_[5], 8) + i2;
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1, 10);
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2 + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(i, k, i1) + this.spr_u2026_[6], 7) + k1;
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k, 10);
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1 + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(i2, i, k) + this.spr_u2026_[7], 9) + i1;
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i, 10);
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1 + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(k1, i2, i) + this.spr_u2026_[8], 11) + k;
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2, 10);
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(i1, k1, i2) + this.spr_u2026_[9], 13) + i;
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1, 10);
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(k, i1, k1) + this.spr_u2026_[10], 14) + i2;
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1, 10);
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2 + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(i, k, i1) + this.spr_u2026_[11], 15) + k1;
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k, 10);
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1 + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(i2, i, k) + this.spr_u2026_[12], 6) + i1;
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i, 10);
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1 + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(k1, i2, i) + this.spr_u2026_[13], 7) + k;
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2, 10);
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(i1, k1, i2) + this.spr_u2026_[14], 9) + i;
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1, 10);
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(k, i1, k1) + this.spr_u2026_[15], 8) + i2;
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1, 10);
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(l, j1, l1) + this.spr_u2026_[5] + 1352829926, 8) + j2;
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1, 10);
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2 + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(j, l, j1) + this.spr_u2026_[14] + 1352829926, 9) + l1;
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l, 10);
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1 + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(j2, j, l) + this.spr_u2026_[7] + 1352829926, 9) + j1;
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j, 10);
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1 + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(l1, j2, j) + this.spr_u2026_[0] + 1352829926, 11) + l;
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2, 10);
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(j1, l1, j2) + this.spr_u2026_[9] + 1352829926, 13) + j;
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1, 10);
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(l, j1, l1) + this.spr_u2026_[2] + 1352829926, 15) + j2;
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1, 10);
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2 + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(j, l, j1) + this.spr_u2026_[11] + 1352829926, 15) + l1;
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l, 10);
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1 + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(j2, j, l) + this.spr_u2026_[4] + 1352829926, 5) + j1;
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j, 10);
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1 + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(l1, j2, j) + this.spr_u2026_[13] + 1352829926, 7) + l;
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2, 10);
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(j1, l1, j2) + this.spr_u2026_[6] + 1352829926, 7) + j;
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1, 10);
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(l, j1, l1) + this.spr_u2026_[15] + 1352829926, 8) + j2;
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1, 10);
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2 + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(j, l, j1) + this.spr_u2026_[8] + 1352829926, 11) + l1;
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l, 10);
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1 + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(j2, j, l) + this.spr_u2026_[1] + 1352829926, 14) + j1;
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j, 10);
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1 + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(l1, j2, j) + this.spr_u2026_[10] + 1352829926, 14) + l;
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2, 10);
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(j1, l1, j2) + this.spr_u2026_[3] + 1352829926, 12) + j;
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1, 10);
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(l, j1, l1) + this.spr_u2026_[12] + 1352829926, 6) + j2;
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1, 10);
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2 + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(i, k, i1) + this.spr_u2026_[7] + 1518500249, 7) + k1;
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k, 10);
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1 + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(i2, i, k) + this.spr_u2026_[4] + 1518500249, 6) + i1;
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i, 10);
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1 + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(k1, i2, i) + this.spr_u2026_[13] + 1518500249, 8) + k;
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2, 10);
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(i1, k1, i2) + this.spr_u2026_[1] + 1518500249, 13) + i;
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1, 10);
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(k, i1, k1) + this.spr_u2026_[10] + 1518500249, 11) + i2;
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1, 10);
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2 + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(i, k, i1) + this.spr_u2026_[6] + 1518500249, 9) + k1;
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k, 10);
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1 + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(i2, i, k) + this.spr_u2026_[15] + 1518500249, 7) + i1;
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i, 10);
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1 + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(k1, i2, i) + this.spr_u2026_[3] + 1518500249, 15) + k;
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2, 10);
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(i1, k1, i2) + this.spr_u2026_[12] + 1518500249, 7) + i;
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1, 10);
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(k, i1, k1) + this.spr_u2026_[0] + 1518500249, 12) + i2;
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1, 10);
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2 + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(i, k, i1) + this.spr_u2026_[9] + 1518500249, 15) + k1;
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k, 10);
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1 + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(i2, i, k) + this.spr_u2026_[5] + 1518500249, 9) + i1;
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i, 10);
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1 + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(k1, i2, i) + this.spr_u2026_[2] + 1518500249, 11) + k;
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2, 10);
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(i1, k1, i2) + this.spr_u2026_[14] + 1518500249, 7) + i;
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1, 10);
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(k, i1, k1) + this.spr_u2026_[11] + 1518500249, 13) + i2;
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1, 10);
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2 + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(i, k, i1) + this.spr_u2026_[8] + 1518500249, 12) + k1;
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k, 10);
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2 + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(j, l, j1) + this.spr_u2026_[6] + 1548603684, 9) + l1;
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l, 10);
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1 + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(j2, j, l) + this.spr_u2026_[11] + 1548603684, 13) + j1;
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j, 10);
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1 + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(l1, j2, j) + this.spr_u2026_[3] + 1548603684, 15) + l;
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2, 10);
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(j1, l1, j2) + this.spr_u2026_[7] + 1548603684, 7) + j;
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1, 10);
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(l, j1, l1) + this.spr_u2026_[0] + 1548603684, 12) + j2;
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1, 10);
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2 + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(j, l, j1) + this.spr_u2026_[13] + 1548603684, 8) + l1;
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l, 10);
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1 + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(j2, j, l) + this.spr_u2026_[5] + 1548603684, 9) + j1;
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j, 10);
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1 + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(l1, j2, j) + this.spr_u2026_[10] + 1548603684, 11) + l;
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2, 10);
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(j1, l1, j2) + this.spr_u2026_[14] + 1548603684, 7) + j;
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1, 10);
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(l, j1, l1) + this.spr_u2026_[15] + 1548603684, 7) + j2;
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1, 10);
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2 + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(j, l, j1) + this.spr_u2026_[8] + 1548603684, 12) + l1;
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l, 10);
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1 + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(j2, j, l) + this.spr_u2026_[12] + 1548603684, 7) + j1;
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j, 10);
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1 + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(l1, j2, j) + this.spr_u2026_[4] + 1548603684, 6) + l;
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2, 10);
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(j1, l1, j2) + this.spr_u2026_[9] + 1548603684, 15) + j;
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1, 10);
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(l, j1, l1) + this.spr_u2026_[1] + 1548603684, 13) + j2;
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1, 10);
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2 + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(j, l, j1) + this.spr_u2026_[2] + 1548603684, 11) + l1;
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l, 10);
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1 + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(i2, i, k) + this.spr_u2026_[3] + 1859775393, 11) + i1;
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i, 10);
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1 + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(k1, i2, i) + this.spr_u2026_[10] + 1859775393, 13) + k;
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2, 10);
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(i1, k1, i2) + this.spr_u2026_[14] + 1859775393, 6) + i;
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1, 10);
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(k, i1, k1) + this.spr_u2026_[4] + 1859775393, 7) + i2;
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1, 10);
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2 + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(i, k, i1) + this.spr_u2026_[9] + 1859775393, 14) + k1;
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k, 10);
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1 + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(i2, i, k) + this.spr_u2026_[15] + 1859775393, 9) + i1;
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i, 10);
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1 + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(k1, i2, i) + this.spr_u2026_[8] + 1859775393, 13) + k;
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2, 10);
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(i1, k1, i2) + this.spr_u2026_[1] + 1859775393, 15) + i;
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1, 10);
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(k, i1, k1) + this.spr_u2026_[2] + 1859775393, 14) + i2;
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1, 10);
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2 + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(i, k, i1) + this.spr_u2026_[7] + 1859775393, 8) + k1;
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k, 10);
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1 + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(i2, i, k) + this.spr_u2026_[0] + 1859775393, 13) + i1;
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i, 10);
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1 + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(k1, i2, i) + this.spr_u2026_[6] + 1859775393, 6) + k;
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2, 10);
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(i1, k1, i2) + this.spr_u2026_[13] + 1859775393, 5) + i;
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1, 10);
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(k, i1, k1) + this.spr_u2026_[11] + 1859775393, 12) + i2;
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1, 10);
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2 + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(i, k, i1) + this.spr_u2026_[5] + 1859775393, 7) + k1;
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k, 10);
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1 + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(i2, i, k) + this.spr_u2026_[12] + 1859775393, 5) + i1;
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i, 10);
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1 + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(j2, j, l) + this.spr_u2026_[15] + 1836072691, 9) + j1;
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j, 10);
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1 + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(l1, j2, j) + this.spr_u2026_[5] + 1836072691, 7) + l;
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2, 10);
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(j1, l1, j2) + this.spr_u2026_[1] + 1836072691, 15) + j;
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1, 10);
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(l, j1, l1) + this.spr_u2026_[3] + 1836072691, 11) + j2;
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1, 10);
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2 + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(j, l, j1) + this.spr_u2026_[7] + 1836072691, 8) + l1;
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l, 10);
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1 + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(j2, j, l) + this.spr_u2026_[14] + 1836072691, 6) + j1;
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j, 10);
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1 + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(l1, j2, j) + this.spr_u2026_[6] + 1836072691, 6) + l;
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2, 10);
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(j1, l1, j2) + this.spr_u2026_[9] + 1836072691, 14) + j;
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1, 10);
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(l, j1, l1) + this.spr_u2026_[11] + 1836072691, 12) + j2;
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1, 10);
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2 + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(j, l, j1) + this.spr_u2026_[8] + 1836072691, 13) + l1;
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l, 10);
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1 + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(j2, j, l) + this.spr_u2026_[12] + 1836072691, 5) + j1;
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j, 10);
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1 + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(l1, j2, j) + this.spr_u2026_[2] + 1836072691, 14) + l;
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2, 10);
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(j1, l1, j2) + this.spr_u2026_[10] + 1836072691, 13) + j;
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1, 10);
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(l, j1, l1) + this.spr_u2026_[0] + 1836072691, 13) + j2;
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1, 10);
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2 + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(j, l, j1) + this.spr_u2026_[4] + 1836072691, 7) + l1;
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l, 10);
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1 + this.spr_u2513__u21A1_/* $VF was: spr┓↡ */(j2, j, l) + this.spr_u2026_[13] + 1836072691, 5) + j1;
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j, 10);
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1 + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(k1, i2, i) + this.spr_u2026_[1] + -1894007588, 11) + k;
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2, 10);
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(i1, k1, i2) + this.spr_u2026_[9] + -1894007588, 12) + i;
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1, 10);
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(k, i1, k1) + this.spr_u2026_[11] + -1894007588, 14) + i2;
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1, 10);
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2 + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(i, k, i1) + this.spr_u2026_[10] + -1894007588, 15) + k1;
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k, 10);
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1 + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(i2, i, k) + this.spr_u2026_[0] + -1894007588, 14) + i1;
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i, 10);
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1 + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(k1, i2, i) + this.spr_u2026_[8] + -1894007588, 15) + k;
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2, 10);
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(i1, k1, i2) + this.spr_u2026_[12] + -1894007588, 9) + i;
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1, 10);
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(k, i1, k1) + this.spr_u2026_[4] + -1894007588, 8) + i2;
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1, 10);
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2 + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(i, k, i1) + this.spr_u2026_[13] + -1894007588, 9) + k1;
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k, 10);
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1 + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(i2, i, k) + this.spr_u2026_[3] + -1894007588, 14) + i1;
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i, 10);
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1 + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(k1, i2, i) + this.spr_u2026_[7] + -1894007588, 5) + k;
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2, 10);
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(i1, k1, i2) + this.spr_u2026_[15] + -1894007588, 6) + i;
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1, 10);
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(k, i1, k1) + this.spr_u2026_[14] + -1894007588, 8) + i2;
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1, 10);
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2 + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(i, k, i1) + this.spr_u2026_[5] + -1894007588, 6) + k1;
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k, 10);
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1 + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(i2, i, k) + this.spr_u2026_[6] + -1894007588, 5) + i1;
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i, 10);
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1 + this.spr_u250D__u06E9_/* $VF was: spr┍۩ */(k1, i2, i) + this.spr_u2026_[2] + -1894007588, 12) + k;
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2, 10);
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1 + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(l1, j2, j) + this.spr_u2026_[8] + 2053994217, 15) + l;
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2, 10);
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(j1, l1, j2) + this.spr_u2026_[6] + 2053994217, 5) + j;
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1, 10);
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(l, j1, l1) + this.spr_u2026_[4] + 2053994217, 8) + j2;
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1, 10);
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2 + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(j, l, j1) + this.spr_u2026_[1] + 2053994217, 11) + l1;
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l, 10);
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1 + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(j2, j, l) + this.spr_u2026_[3] + 2053994217, 14) + j1;
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j, 10);
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1 + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(l1, j2, j) + this.spr_u2026_[11] + 2053994217, 14) + l;
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2, 10);
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(j1, l1, j2) + this.spr_u2026_[15] + 2053994217, 6) + j;
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1, 10);
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(l, j1, l1) + this.spr_u2026_[0] + 2053994217, 14) + j2;
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1, 10);
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2 + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(j, l, j1) + this.spr_u2026_[5] + 2053994217, 6) + l1;
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l, 10);
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1 + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(j2, j, l) + this.spr_u2026_[12] + 2053994217, 9) + j1;
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j, 10);
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1 + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(l1, j2, j) + this.spr_u2026_[2] + 2053994217, 12) + l;
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2, 10);
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(j1, l1, j2) + this.spr_u2026_[13] + 2053994217, 9) + j;
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1, 10);
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(l, j1, l1) + this.spr_u2026_[9] + 2053994217, 12) + j2;
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1, 10);
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2 + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(j, l, j1) + this.spr_u2026_[7] + 2053994217, 5) + l1;
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l, 10);
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1 + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(j2, j, l) + this.spr_u2026_[10] + 2053994217, 15) + j1;
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j, 10);
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1 + this.spr_u222B__u21A1_/* $VF was: spr∫↡ */(l1, j2, j) + this.spr_u2026_[14] + 2053994217, 8) + l;
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2, 10);
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(i1, k1, i2) + this.spr_u2026_[4] + -1454113458, 9) + i;
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1, 10);
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(k, i1, k1) + this.spr_u2026_[0] + -1454113458, 15) + i2;
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1, 10);
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2 + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(i, k, i1) + this.spr_u2026_[5] + -1454113458, 5) + k1;
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k, 10);
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1 + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(i2, i, k) + this.spr_u2026_[9] + -1454113458, 11) + i1;
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i, 10);
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1 + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(k1, i2, i) + this.spr_u2026_[7] + -1454113458, 6) + k;
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2, 10);
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(i1, k1, i2) + this.spr_u2026_[12] + -1454113458, 8) + i;
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1, 10);
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(k, i1, k1) + this.spr_u2026_[2] + -1454113458, 13) + i2;
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1, 10);
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2 + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(i, k, i1) + this.spr_u2026_[10] + -1454113458, 12) + k1;
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k, 10);
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1 + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(i2, i, k) + this.spr_u2026_[14] + -1454113458, 5) + i1;
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i, 10);
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1 + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(k1, i2, i) + this.spr_u2026_[1] + -1454113458, 12) + k;
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2, 10);
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(i1, k1, i2) + this.spr_u2026_[3] + -1454113458, 13) + i;
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1, 10);
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(k, i1, k1) + this.spr_u2026_[8] + -1454113458, 14) + i2;
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1, 10);
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2 + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(i, k, i1) + this.spr_u2026_[11] + -1454113458, 11) + k1;
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k, 10);
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1 + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(i2, i, k) + this.spr_u2026_[6] + -1454113458, 8) + i1;
      i = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i, 10);
      i1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i1 + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(k1, i2, i) + this.spr_u2026_[15] + -1454113458, 5) + k;
      i2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(i2, 10);
      k = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k + this.spr_u250A__u21A1_/* $VF was: spr┊↡ */(i1, k1, i2) + this.spr_u2026_[13] + -1454113458, 6) + i;
      k1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(k1, 10);
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(j1, l1, j2) + this.spr_u2026_[12], 8) + j;
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1, 10);
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(l, j1, l1) + this.spr_u2026_[15], 5) + j2;
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1, 10);
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2 + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(j, l, j1) + this.spr_u2026_[10], 12) + l1;
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l, 10);
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1 + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(j2, j, l) + this.spr_u2026_[4], 9) + j1;
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j, 10);
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1 + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(l1, j2, j) + this.spr_u2026_[1], 12) + l;
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2, 10);
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(j1, l1, j2) + this.spr_u2026_[5], 5) + j;
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1, 10);
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(l, j1, l1) + this.spr_u2026_[8], 14) + j2;
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1, 10);
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2 + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(j, l, j1) + this.spr_u2026_[7], 6) + l1;
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l, 10);
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1 + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(j2, j, l) + this.spr_u2026_[6], 8) + j1;
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j, 10);
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1 + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(l1, j2, j) + this.spr_u2026_[2], 13) + l;
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2, 10);
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(j1, l1, j2) + this.spr_u2026_[13], 6) + j;
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1, 10);
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(l, j1, l1) + this.spr_u2026_[14], 5) + j2;
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1, 10);
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2 + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(j, l, j1) + this.spr_u2026_[0], 15) + l1;
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l, 10);
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1 + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(j2, j, l) + this.spr_u2026_[3], 13) + j1;
      j = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j, 10);
      j1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j1 + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(l1, j2, j) + this.spr_u2026_[9], 11) + l;
      j2 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(j2, 10);
      l = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l + this.spr_u2042__u06E9_/* $VF was: spr⁂۩ */(j1, l1, j2) + this.spr_u2026_[11], 11) + j;
      l1 = this.spr_u3027__u06E9_/* $VF was: spr〧۩ */(l1, 10) + i1 + this.spr_u2031_;
      this.spr_u2031_ = this.spr_u201C_ + k1 + j2;
      this.spr_u201C_ = this.spr_u201D_ + i2 + j;
      this.spr_u201D_ = this.spr_u00B6_ + i + l;
      this.spr_u00B6_ = this.spr_u203C_ + k + j1;
      this.spr_u203C_ = l1;
      this.spr_u2018_ = 0;

      int k2;
      for (int l2 = k2 = 0; l2 != this.spr_u2026_.length; l2 = k2) {
         this.spr_u2026_[k2++] = 0;
      }
   }

   @Override
   public sprrj spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new sprand(this);
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return 20;
   }

   public sprand() {
      int[] aint = new int[16];
      boolean flag = true;
      this.spr_u2026_ = aint;
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   public sprand(sprand sprand) {
      super(sprand);
      int[] aint = new int[16];
      boolean flag = true;
      this.spr_u2026_ = aint;
      this.spr_u2023__u21A1_/* $VF was: spr‣↡ */(sprand);
   }

   @Override
   public void spr_u2579_/* $VF was: spr╹ */(sprrj sprrj) {
      sprand sprand = (sprand)sprrj;
      this.spr_u2023__u21A1_/* $VF was: spr‣↡ */(sprand);
   }


   private void spr_u2444__u21A1_(int value, byte[] output, int offset) {
      output[offset] = (byte)value;
      output[offset + 1] = (byte)(value >>> 8);
      output[offset + 2] = (byte)(value >>> 16);
      output[offset + 3] = (byte)(value >>> 24);
   }

   private int spr_u2042__u06E9_(int x, int y, int z) {
      return x ^ y ^ z;
   }

   private int spr_u3027__u06E9_(int x, int count) {
      return x << count | x >>> 32 - count;
   }

   private int spr_u250A__u21A1_(int x, int y, int z) {
      return x ^ (y | ~z);
   }

   private int spr_u222B__u21A1_(int x, int y, int z) {
      return x & y | ~x & z;
   }

   private int spr_u250D__u06E9_(int x, int y, int z) {
      return x & z | y & ~z;
   }

   private int spr_u2513__u21A1_(int x, int y, int z) {
      return (x | ~y) ^ z;
   }

   private void spr_u2023__u21A1_(sprand other) {
      super.spr_u2519__u21A1_(other);
      this.spr_u203C_ = other.spr_u203C_;
      this.spr_u2031_ = other.spr_u2031_;
      this.spr_u201C_ = other.spr_u201C_;
      this.spr_u201D_ = other.spr_u201D_;
      this.spr_u00B6_ = other.spr_u00B6_;
      System.arraycopy(other.spr_u2026_, 0, this.spr_u2026_, 0, other.spr_u2026_.length);
      this.spr_u2018_ = other.spr_u2018_;
   }
}
