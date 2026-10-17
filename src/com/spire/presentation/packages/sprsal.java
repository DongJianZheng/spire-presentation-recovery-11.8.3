package com.spire.presentation.packages;

public class sprsal implements spraq {
   private int spr_u2018_;
   private spruzk spr_u2020_;
   private int spr_u2026_;
   private byte[] spr_u203C_;
   private byte[] spr_u201D_;
   private sprcs spr_u2031_ = null;

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (j < 0) {
         throw new IllegalArgumentException(sprvrb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\bq$k#wbif?b?mzd~wvuz#vmovk#sfqdkk>"));
      }

      int k = this.spr_u2020_.spr_u257C_/* $VF was: spr╼ */();
      int l = 0;
      int i1 = k - this.spr_u2018_;
      if (j > i1) {
         System.arraycopy(abyte, i, this.spr_u201D_, this.spr_u2018_, i1);
         l += this.spr_u2020_.spr_u2543_/* $VF was: spr╃ */(this.spr_u201D_, 0, this.spr_u203C_, 0);
         this.spr_u2018_ = 0;
         j -= i1;
         i += i1;

         for (int j1 = j; j1 > k; j1 = j) {
            l += this.spr_u2020_.spr_u2543_/* $VF was: spr╃ */(abyte, i, this.spr_u203C_, 0);
            j -= k;
            i += k;
         }
      }

      System.arraycopy(abyte, i, this.spr_u201D_, this.spr_u2018_, j);
      this.spr_u2018_ += j;
   }

   public sprsal(sprmr sprmr, int i, int j) {
      this(sprmr, i, j, null);
   }

   public sprsal(sprmr sprmr, sprcs sprcs) {
      this(sprmr, 8, sprmr.spr_u257C_/* $VF was: spr╼ */() * 8 / 2, sprcs);
   }

   public sprsal(sprmr sprmr, int i, int j, sprcs sprcs) {
      if (j % 8 != 0) {
         throw new IllegalArgumentException(
            sprucaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("(u&\u0014\u0016]\u001fQEY\u0010G\u0011\u0014\u0007QEY\u0010X\u0011]\u0015X\u0000\u0014\nRE\f")
         );
      }

      byte[] abyte1 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag1 = true;
      this.spr_u203C_ = abyte1;
      this.spr_u2020_ = new spruzk(sprmr, i);
      this.spr_u2031_ = sprcs;
      this.spr_u2026_ = j / 8;
      byte[] abyte = new byte[this.spr_u2020_.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      this.spr_u2018_ = 0;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      int j = this.spr_u2020_.spr_u257C_/* $VF was: spr╼ */();
      if (this.spr_u2031_ == null) {
         for (sprsal sprsal = this; sprsal.spr_u2018_ < j; this.spr_u2018_++) {
            sprsal = this;
            this.spr_u201D_[this.spr_u2018_] = 0;
         }
      } else {
         this.spr_u2031_.spr_u253B__uFEFF__u2014_/* $VF was: spr┻﻿— */(this.spr_u201D_, this.spr_u2018_);
      }

      this.spr_u2020_.spr_u2543_/* $VF was: spr╃ */(this.spr_u201D_, 0, this.spr_u203C_, 0);
      this.spr_u2020_.spr_u00AE__u06E9_/* $VF was: spr®۩ */(this.spr_u203C_);
      System.arraycopy(this.spr_u203C_, 0, abyte, i, this.spr_u2026_);
      this.spr_u2504_/* $VF was: spr┄ */();
      return this.spr_u2026_;
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      if (this.spr_u2018_ == this.spr_u201D_.length) {
         this.spr_u2020_.spr_u2543_/* $VF was: spr╃ */(this.spr_u201D_, 0, this.spr_u203C_, 0);
         this.spr_u2018_ = 0;
      }

      this.spr_u201D_[this.spr_u2018_++] = (byte)i;
   }

   public sprsal(sprmr sprmr) {
      this(sprmr, 8, sprmr.spr_u257C_/* $VF was: spr╼ */() * 8 / 2, null);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      int i;
      for (int j = i = 0; j < this.spr_u201D_.length; j = i) {
         this.spr_u201D_[i++] = 0;
      }

      this.spr_u2018_ = 0;
      this.spr_u2020_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return this.spr_u2026_;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return this.spr_u2020_.spr_u2589_/* $VF was: spr▉ */();
   }

   @Override
   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) {
      this.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2020_.spr_u2547__u2013_/* $VF was: spr╇– */(sprbj);
   }
}
