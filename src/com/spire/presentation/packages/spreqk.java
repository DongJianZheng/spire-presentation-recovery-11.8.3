package com.spire.presentation.packages;

public class spreqk implements spraq {
   private byte[] spr_u2018_;
   private int spr_u2020_;
   private sprcs spr_u2026_;
   private int spr_u203C_;
   private byte[] spr_u201D_;
   private sprmr spr_u2031_;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      int i;
      for (int j = i = 0; j < this.spr_u201D_.length; j = i) {
         this.spr_u201D_[i++] = 0;
      }

      this.spr_u2020_ = 0;
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   public spreqk(sprmr sprmr, int i, sprcs sprcs) {
      if (i % 8 != 0) {
         throw new IllegalArgumentException(spripe.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\n{kK\"B.\u0018&M8LkZ.\u0018&M'L\"H']kW-\u0018s"));
      }

      this.spr_u2031_ = sprhqk.spr_u253E__u2447_/* $VF was: spr┾⑇ */(sprmr);
      this.spr_u2026_ = sprcs;
      this.spr_u203C_ = i / 8;
      byte[] abyte1 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag1 = true;
      this.spr_u2018_ = abyte1;
      byte[] abyte = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      this.spr_u2020_ = 0;
   }

   public spreqk(sprmr sprmr, sprcs sprcs) {
      this(sprmr, sprmr.spr_u257C_/* $VF was: spr╼ */() * 8 / 2, sprcs);
   }

   public spreqk(sprmr sprmr, int i) {
      this(sprmr, i, null);
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      int j = this.spr_u2031_.spr_u257C_/* $VF was: spr╼ */();
      if (this.spr_u2026_ == null) {
         for (spreqk spreqk = this; spreqk.spr_u2020_ < j; this.spr_u2020_++) {
            spreqk = this;
            this.spr_u201D_[this.spr_u2020_] = 0;
         }
      } else {
         if (this.spr_u2020_ == j) {
            this.spr_u2031_.spr_u2543_/* $VF was: spr╃ */(this.spr_u201D_, 0, this.spr_u2018_, 0);
            this.spr_u2020_ = 0;
         }

         this.spr_u2026_.spr_u253B__uFEFF__u2014_/* $VF was: spr┻﻿— */(this.spr_u201D_, this.spr_u2020_);
      }

      this.spr_u2031_.spr_u2543_/* $VF was: spr╃ */(this.spr_u201D_, 0, this.spr_u2018_, 0);
      System.arraycopy(this.spr_u2018_, 0, abyte, i, this.spr_u203C_);
      this.spr_u2504_/* $VF was: spr┄ */();
      return this.spr_u203C_;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return this.spr_u2031_.spr_u2589_/* $VF was: spr▉ */();
   }

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return this.spr_u203C_;
   }

   public spreqk(sprmr sprmr) {
      this(sprmr, sprmr.spr_u257C_/* $VF was: spr╼ */() * 8 / 2, null);
   }

   @Override
   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) {
      this.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbj);
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (j < 0) {
         throw new IllegalArgumentException(sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("]4prjuv4h0>4>;{2\u007f!w#{uw;n jur0p2j=?"));
      }

      int k;
      int l = (k = this.spr_u2031_.spr_u257C_/* $VF was: spr╼ */()) - this.spr_u2020_;
      if (j > l) {
         System.arraycopy(abyte, i, this.spr_u201D_, this.spr_u2020_, l);
         this.spr_u2031_.spr_u2543_/* $VF was: spr╃ */(this.spr_u201D_, 0, this.spr_u2018_, 0);
         this.spr_u2020_ = 0;
         j -= l;
         i += l;

         for (int i1 = j; i1 > k; i1 = j) {
            this.spr_u2031_.spr_u2543_/* $VF was: spr╃ */(abyte, i, this.spr_u2018_, 0);
            j -= k;
            i += k;
         }
      }

      System.arraycopy(abyte, i, this.spr_u201D_, this.spr_u2020_, j);
      this.spr_u2020_ += j;
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      if (this.spr_u2020_ == this.spr_u201D_.length) {
         this.spr_u2031_.spr_u2543_/* $VF was: spr╃ */(this.spr_u201D_, 0, this.spr_u2018_, 0);
         this.spr_u2020_ = 0;
      }

      this.spr_u201D_[this.spr_u2020_++] = (byte)i;
   }
}
