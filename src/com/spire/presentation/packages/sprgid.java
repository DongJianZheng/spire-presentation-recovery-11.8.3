package com.spire.presentation.packages;


import com.spire.presentation.packages.sprehd;
import com.spire.presentation.packages.sprnhl;
import com.spire.presentation.packages.sprrj;
public class sprgid extends sprehd {
   private static final int spr_u00AC_ = 7;
   private static final int spr_uFE3B_ = 19;
   private static final int spr_u203B_ = 3;
   private static final int spr_u00A7_ = 3;
   private static final int spr_u2046_ = 11;
   private static final int spr_u2122_ = 5;
   private static final int spr_u2021_ = 13;
   private static final int spr_u2022_ = 3;
   private static final int spr_u00AE_ = 9;
   private int spr_u00A9_;
   private static final int spr_u2019_ = 11;
   private int[] spr_u00B6_;
   private int spr_u201C_;
   private static final int spr_u2018_ = 15;
   private int spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private static final int spr_u201D_ = 9;
   private static final int spr_u2031_ = 16;

   @Override
   public sprrj spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new sprgid(this);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      int j = 0;
      super.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u201C_ = 1732584193;
      this.spr_u00A9_ = -271733879;
      this.spr_u2026_ = -1732584194;
      this.spr_u2020_ = 271733878;
      this.spr_u203C_ = 0;

      for (int i = 0; j != this.spr_u00B6_.length; j = i) {
         this.spr_u00B6_[i++] = 0;
      }
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return 16;
   }

   public sprgid(sprgid sprgid) {
      super(sprgid);
      int[] aint = new int[16];
      boolean flag = true;
      this.spr_u00B6_ = aint;
      this.spr_u251A__u06E9_/* $VF was: spr┚۩ */(sprgid);
   }

   @Override
   public void spr_u233C__u06E9_/* $VF was: spr⌼۩ */(long i) {
      if (this.spr_u203C_ > 14) {
         this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
      }

      this.spr_u00B6_[14] = (int)(i & -1L);
      this.spr_u00B6_[15] = (int)(i >>> 32);
   }

   @Override
   public void spr_u2579_/* $VF was: spr╹ */(sprrj sprrj) {
      sprgid sprgid = (sprgid)sprrj;
      this.spr_u251A__u06E9_/* $VF was: spr┚۩ */(sprgid);
   }

   @Override
   public void spr_u2588__u06E9_/* $VF was: spr█۩ */(byte[] abyte, int i) {
      this.spr_u00B6_[this.spr_u203C_++] = abyte[i] & 255 | (abyte[i + 1] & 255) << 8 | (abyte[i + 2] & 255) << 16 | (abyte[i + 3] & 255) << 24;
      if (this.spr_u203C_ == 16) {
         this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
      }
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      this.spr_u2547__uFE34_/* $VF was: spr╇︴ */();
      this.spr_u2444__u21A1_/* $VF was: spr⑄↡ */(this.spr_u201C_, abyte, i);
      this.spr_u2444__u21A1_/* $VF was: spr⑄↡ */(this.spr_u00A9_, abyte, i + 4);
      this.spr_u2444__u21A1_/* $VF was: spr⑄↡ */(this.spr_u2026_, abyte, i + 8);
      this.spr_u2444__u21A1_/* $VF was: spr⑄↡ */(this.spr_u2020_, abyte, i + 12);
      this.spr_u2504_/* $VF was: spr┄ */();
      return 16;
   }

   public sprgid() {
      int[] aint = new int[16];
      boolean flag = true;
      this.spr_u00B6_ = aint;
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u2588__uFE3C_/* $VF was: spr█︼ */() {
      int i = this.spr_u201C_;
      int j = this.spr_u00A9_;
      int k = this.spr_u2026_;
      int l = this.spr_u2020_;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(j, k, l) + this.spr_u00B6_[0], 3);
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(i, j, k) + this.spr_u00B6_[1], 7);
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(l, i, j) + this.spr_u00B6_[2], 11);
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(k, l, i) + this.spr_u00B6_[3], 19);
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(j, k, l) + this.spr_u00B6_[4], 3);
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(i, j, k) + this.spr_u00B6_[5], 7);
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(l, i, j) + this.spr_u00B6_[6], 11);
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(k, l, i) + this.spr_u00B6_[7], 19);
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(j, k, l) + this.spr_u00B6_[8], 3);
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(i, j, k) + this.spr_u00B6_[9], 7);
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(l, i, j) + this.spr_u00B6_[10], 11);
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(k, l, i) + this.spr_u00B6_[11], 19);
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(j, k, l) + this.spr_u00B6_[12], 3);
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(i, j, k) + this.spr_u00B6_[13], 7);
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(l, i, j) + this.spr_u00B6_[14], 11);
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(k, l, i) + this.spr_u00B6_[15], 19);
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(j, k, l) + this.spr_u00B6_[0] + 1518500249, 3);
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(i, j, k) + this.spr_u00B6_[4] + 1518500249, 5);
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(l, i, j) + this.spr_u00B6_[8] + 1518500249, 9);
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(k, l, i) + this.spr_u00B6_[12] + 1518500249, 13);
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(j, k, l) + this.spr_u00B6_[1] + 1518500249, 3);
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(i, j, k) + this.spr_u00B6_[5] + 1518500249, 5);
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(l, i, j) + this.spr_u00B6_[9] + 1518500249, 9);
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(k, l, i) + this.spr_u00B6_[13] + 1518500249, 13);
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(j, k, l) + this.spr_u00B6_[2] + 1518500249, 3);
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(i, j, k) + this.spr_u00B6_[6] + 1518500249, 5);
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(l, i, j) + this.spr_u00B6_[10] + 1518500249, 9);
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(k, l, i) + this.spr_u00B6_[14] + 1518500249, 13);
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(j, k, l) + this.spr_u00B6_[3] + 1518500249, 3);
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(i, j, k) + this.spr_u00B6_[7] + 1518500249, 5);
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(l, i, j) + this.spr_u00B6_[11] + 1518500249, 9);
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(k, l, i) + this.spr_u00B6_[15] + 1518500249, 13);
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(j, k, l) + this.spr_u00B6_[0] + 1859775393, 3);
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(i, j, k) + this.spr_u00B6_[8] + 1859775393, 9);
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(l, i, j) + this.spr_u00B6_[4] + 1859775393, 11);
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(k, l, i) + this.spr_u00B6_[12] + 1859775393, 15);
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(j, k, l) + this.spr_u00B6_[2] + 1859775393, 3);
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(i, j, k) + this.spr_u00B6_[10] + 1859775393, 9);
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(l, i, j) + this.spr_u00B6_[6] + 1859775393, 11);
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(k, l, i) + this.spr_u00B6_[14] + 1859775393, 15);
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(j, k, l) + this.spr_u00B6_[1] + 1859775393, 3);
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(i, j, k) + this.spr_u00B6_[9] + 1859775393, 9);
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(l, i, j) + this.spr_u00B6_[5] + 1859775393, 11);
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(k, l, i) + this.spr_u00B6_[13] + 1859775393, 15);
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(j, k, l) + this.spr_u00B6_[3] + 1859775393, 3);
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(i, j, k) + this.spr_u00B6_[11] + 1859775393, 9);
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(l, i, j) + this.spr_u00B6_[7] + 1859775393, 11);
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(k, l, i) + this.spr_u00B6_[15] + 1859775393, 15);
      this.spr_u201C_ += i;
      this.spr_u00A9_ += j;
      this.spr_u2026_ += k;
      this.spr_u2020_ += l;
      this.spr_u203C_ = 0;

      int i1;
      for (int j1 = i1 = 0; j1 != this.spr_u00B6_.length; j1 = i1) {
         this.spr_u00B6_[i1++] = 0;
      }
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprnhl.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u001d,");
   }

   
       private /* synthetic */ int spr_u244A__u06E9_(int arg0, int arg1, int arg2) {
           return arg0 & arg1 | ~arg0 & arg2;
       }

   
       private /* synthetic */ int spr_u2440__u21A1_(int arg0, int arg1, int arg2) {
           return arg0 & arg1 | arg0 & arg2 | arg1 & arg2;
       }

   
       private /* synthetic */ int spr_u233E__u06E9_(int arg0, int arg1, int arg2) {
           return arg0 ^ arg1 ^ arg2;
       }

   
       private /* synthetic */ int spr_u00AE__u2021_(int arg0, int arg1) {
           return arg0 << arg1 | arg0 >>> 32 - arg1;
       }

   private void spr_u2444__u21A1_(int arg0, byte[] arg1, int arg2) {
      arg1[arg2] = (byte)arg0;
      arg1[arg2 + 1] = (byte)(arg0 >>> 8);
      arg1[arg2 + 2] = (byte)(arg0 >>> 16);
      arg1[arg2 + 3] = (byte)(arg0 >>> 24);
   }

   private /* synthetic */ void spr_u251A__u06E9_(sprgid arg0) {
        sprgid sprgid2 = arg0;
        sprgid sprgid3 = this;
        sprgid sprgid4 = arg0;
        super.spr_u2519__u21A1_((sprehd)arg0);
        this.spr_u201C_ = sprgid4.spr_u201C_;
        sprgid3.spr_u00A9_ = sprgid4.spr_u00A9_;
        sprgid3.spr_u2026_ = arg0.spr_u2026_;
        this.spr_u2020_ = sprgid2.spr_u2020_;
        System.arraycopy(sprgid2.spr_u00B6_, 0, this.spr_u00B6_, 0, arg0.spr_u00B6_.length);
        this.spr_u203C_ = arg0.spr_u203C_;
    }
}
