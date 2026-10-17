package com.spire.presentation.packages;

public class sprffd implements spruc {
   private sprmf spr_u2018_;
   private int spr_u2020_;
   private byte[] spr_u2026_;
   private byte[] spr_u203C_;
   private int spr_u201D_;
   private sprff spr_u2031_;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      int i;
      for (int j = i = 0; j < this.spr_u2026_.length; j = i) {
         this.spr_u2026_[i++] = 0;
      }

      this.spr_u2020_ = 0;
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   public sprffd(sprff sprff, int i) {
      this(sprff, i, null);
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      if (this.spr_u2020_ == this.spr_u2026_.length) {
         this.spr_u2031_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2026_, 0, this.spr_u203C_, 0);
         this.spr_u2020_ = 0;
      }

      this.spr_u2026_[this.spr_u2020_++] = (byte)i;
   }

   public sprffd(sprff sprff, int i, sprmf sprmf) {
      if (i % 8 != 0) {
         throw new IllegalArgumentException(
            sprmxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("%R+3\u001bz\u0012vH~\u001d`\u001c3\nvH~\u001d\u007f\u001cz\u0018\u007f\r3\u0007uH+")
         );
      }

      this.spr_u2031_ = new sprgnd(sprff);
      this.spr_u2018_ = sprmf;
      this.spr_u201D_ = i / 8;
      byte[] abyte1 = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag1 = true;
      this.spr_u203C_ = abyte1;
      byte[] abyte = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag = true;
      this.spr_u2026_ = abyte;
      this.spr_u2020_ = 0;
   }

   public sprffd(sprff sprff) {
      this(sprff, sprff.spr_u257C_/* $VF was: spr╼ */() * 8 / 2, null);
   }

   public sprffd(sprff sprff, sprmf sprmf) {
      this(sprff, sprff.spr_u257C_/* $VF was: spr╼ */() * 8 / 2, sprmf);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return this.spr_u2031_.spr_u2589_/* $VF was: spr▉ */();
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      int j = this.spr_u2031_.spr_u257C_/* $VF was: spr╼ */();
      if (this.spr_u2018_ == null) {
         for (sprffd sprffd = this; sprffd.spr_u2020_ < j; this.spr_u2020_++) {
            sprffd = this;
            this.spr_u2026_[this.spr_u2020_] = 0;
         }
      } else {
         if (this.spr_u2020_ == j) {
            this.spr_u2031_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2026_, 0, this.spr_u203C_, 0);
            this.spr_u2020_ = 0;
         }

         this.spr_u2018_.spr_u253B__uFEFF__u2014_/* $VF was: spr┻﻿— */(this.spr_u2026_, this.spr_u2020_);
      }

      this.spr_u2031_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2026_, 0, this.spr_u203C_, 0);
      System.arraycopy(this.spr_u203C_, 0, abyte, i, this.spr_u201D_);
      this.spr_u2504_/* $VF was: spr┄ */();
      return this.spr_u201D_;
   }

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprt sprt) {
      this.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2031_.spr_u2510_/* $VF was: spr┐ */(true, sprt);
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (j < 0) {
         throw new IllegalArgumentException(
            sprsaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("?5\u0012s\bt\u00145\n1\\5\\:\u00193\u001d \u0015\"\u0019t\u0015:\f!\bt\u00101\u00123\b<]")
         );
      }

      int k;
      int l = (k = this.spr_u2031_.spr_u257C_/* $VF was: spr╼ */()) - this.spr_u2020_;
      if (j > l) {
         System.arraycopy(abyte, i, this.spr_u2026_, this.spr_u2020_, l);
         this.spr_u2031_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2026_, 0, this.spr_u203C_, 0);
         this.spr_u2020_ = 0;
         j -= l;
         i += l;

         for (int i1 = j; i1 > k; i1 = j) {
            this.spr_u2031_.spr_u2543_/* $VF was: spr╃ */(abyte, i, this.spr_u203C_, 0);
            j -= k;
            i += k;
         }
      }

      System.arraycopy(abyte, i, this.spr_u2026_, this.spr_u2020_, j);
      this.spr_u2020_ += j;
   }
}
