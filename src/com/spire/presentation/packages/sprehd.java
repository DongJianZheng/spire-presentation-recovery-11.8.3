package com.spire.presentation.packages;

public abstract class sprehd implements sprko, sprrj {
   private static final int spr_u2026_ = 64;
   private int spr_u203C_;
   private long spr_u201D_;
   private final byte[] spr_u2031_;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      int j = 0;
      this.spr_u201D_ = 0L;
      this.spr_u203C_ = 0;

      for (int i = 0; j < this.spr_u2031_.length; j = i) {
         this.spr_u2031_[i++] = 0;
      }
   }

   public abstract void spr_u2588__uFE3C_/* $VF was: spr█︼ */();

   public sprehd() {
      byte[] abyte = new byte[4];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u203C_ = 0;
   }

   public void spr_u2153__u06E9_/* $VF was: spr⅓۩ */(byte[] abyte) {
      System.arraycopy(this.spr_u2031_, 0, abyte, 0, this.spr_u203C_);
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u203C_, abyte, 4);
      sprtsa.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u201D_, abyte, 8);
   }

   public sprehd(sprehd sprehd) {
      byte[] abyte = new byte[4];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u2519__u21A1_/* $VF was: spr┙↡ */(sprehd);
   }

   public void spr_u2547__uFE34_/* $VF was: spr╇︴ */() {
      sprehd sprehd = this;
      long i = this.spr_u201D_ << 3;
      this.spr_u244A_/* $VF was: spr⑊ */((byte)-128);

      while (sprehd.spr_u203C_ != 0) {
         sprehd = this;
         this.spr_u244A_/* $VF was: spr⑊ */((byte)0);
      }

      this.spr_u233C__u06E9_/* $VF was: spr⌼۩ */(i);
      this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
   }

   public abstract void spr_u2588__u06E9_/* $VF was: spr█۩ */(byte[] abyte, int i);

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      sprehd sprehd = this;

      while (sprehd.spr_u203C_ != 0 && j > 0) {
         sprehd = this;
         this.spr_u244A_/* $VF was: spr⑊ */(abyte[i++]);
         j--;
      }

      for (int k = j; k > this.spr_u2031_.length; k = j) {
         this.spr_u2588__u06E9_/* $VF was: spr█۩ */(abyte, i);
         i += this.spr_u2031_.length;
         j -= this.spr_u2031_.length;
         this.spr_u201D_ = this.spr_u201D_ + this.spr_u2031_.length;
      }

      for (int l = j; l > 0; l = --j) {
         this.spr_u244A_/* $VF was: spr⑊ */(abyte[i++]);
      }
   }

   public sprehd(byte[] abyte) {
      byte[] abyte1 = new byte[4];
      boolean flag = true;
      this.spr_u2031_ = abyte1;
      System.arraycopy(abyte, 0, this.spr_u2031_, 0, this.spr_u2031_.length);
      this.spr_u203C_ = sprtsa.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, 4);
      this.spr_u201D_ = sprtsa.spr_u251B__u2021_/* $VF was: spr┛‡ */(abyte, 8);
   }

   public void spr_u2519__u21A1_/* $VF was: spr┙↡ */(sprehd sprehd) {
      System.arraycopy(sprehd.spr_u2031_, 0, this.spr_u2031_, 0, sprehd.spr_u2031_.length);
      this.spr_u203C_ = sprehd.spr_u203C_;
      this.spr_u201D_ = sprehd.spr_u201D_;
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u2031_[this.spr_u203C_++] = (byte)i;
      if (this.spr_u203C_ == this.spr_u2031_.length) {
         this.spr_u2588__u06E9_/* $VF was: spr█۩ */(this.spr_u2031_, 0);
         this.spr_u203C_ = 0;
      }

      this.spr_u201D_++;
   }

   public abstract void spr_u233C__u06E9_/* $VF was: spr⌼۩ */(long i);

   @Override
   public int spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */() {
      return 64;
   }
}
