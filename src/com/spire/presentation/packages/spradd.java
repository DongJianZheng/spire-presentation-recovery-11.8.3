package com.spire.presentation.packages;

public class spradd {
   private byte[] spr_u2020_;
   private int spr_u2026_;
   private sprff spr_u203C_ = null;
   private byte[] spr_u201D_;
   private byte[] spr_u2031_;

   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u2026_;
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      System.arraycopy(this.spr_u2031_, 0, this.spr_u201D_, 0, this.spr_u2031_.length);
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
   }

   public spradd(sprff sprff, int i) {
      this.spr_u203C_ = sprff;
      this.spr_u2026_ = i / 8;
      byte[] abyte2 = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag2 = true;
      this.spr_u2031_ = abyte2;
      byte[] abyte1 = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag1 = true;
      this.spr_u201D_ = abyte1;
      byte[] abyte = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag = true;
      this.spr_u2020_ = abyte;
   }

   public void spr_u00AE__u06E9_/* $VF was: spr®۩ */(byte[] abyte) {
      this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u201D_, 0, abyte, 0);
   }

   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprjkd, IllegalStateException {
      if (i + this.spr_u2026_ > abyte.length) {
         throw new sprjkd(sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("s=j&nsx&|5\u007f!:'u<: r<h'"));
      }

      if (j + this.spr_u2026_ > abyte1.length) {
         throw new sprjkd(sprnica.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012W\tR\bV]@\bD\u001bG\u000f\u0002\tM\u0012\u0002\u000eJ\u0012P\t"));
      }

      this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u201D_, 0, this.spr_u2020_, 0);
      int k = 0;

      for (int l = k; l < this.spr_u2026_; l = k) {
         int i1 = j + k;
         byte b0 = (byte)(this.spr_u2020_[k] ^ abyte[i + k]);
         k++;
         abyte1[i1] = b0;
      }

      System.arraycopy(this.spr_u201D_, this.spr_u2026_, this.spr_u201D_, 0, this.spr_u201D_.length - this.spr_u2026_);
      System.arraycopy(abyte1, j, this.spr_u201D_, this.spr_u201D_.length - this.spr_u2026_, this.spr_u2026_);
      return this.spr_u2026_;
   }

   public void spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprt sprt) throws IllegalArgumentException {
      if (sprt instanceof sprnjd) {
         sprnjd sprnjd;
         byte[] abyte;
         spradd spradd;
         if ((abyte = (sprnjd = (sprnjd)sprt).spr_u252A_/* $VF was: spr┪ */()).length < this.spr_u2031_.length) {
            System.arraycopy(abyte, 0, this.spr_u2031_, this.spr_u2031_.length - abyte.length, abyte.length);
            spradd = this;
         } else {
            System.arraycopy(abyte, 0, this.spr_u2031_, 0, this.spr_u2031_.length);
            spradd = this;
         }

         spradd.spr_u2504_/* $VF was: spr┄ */();
         this.spr_u203C_.spr_u2510_/* $VF was: spr┐ */(true, sprnjd.spr_u25D1_/* $VF was: spr◑ */());
      } else {
         this.spr_u2504_/* $VF was: spr┄ */();
         this.spr_u203C_.spr_u2510_/* $VF was: spr┐ */(true, sprt);
      }
   }

   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder()
         .insert(0, this.spr_u203C_.spr_u2589_/* $VF was: spr▉ */())
         .append(sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u0010\\\u0011"))
         .append(this.spr_u2026_ * 8)
         .toString();
   }
}
