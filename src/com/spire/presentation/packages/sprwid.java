package com.spire.presentation.packages;

public class sprwid extends sprcnd {
   private byte[] spr_u2018_;
   private final int spr_u2020_;
   private final sprff spr_u2026_;
   private byte[] spr_u203C_;
   private int spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      System.arraycopy(this.spr_u2031_, 0, this.spr_u2018_, 0, this.spr_u2031_.length);
      this.spr_u201D_ = 0;
      this.spr_u2026_.spr_u2504_/* $VF was: spr┄ */();
   }

   public sprwid(sprff sprff, int i) {
      super(sprff);
      this.spr_u2026_ = sprff;
      this.spr_u2020_ = i / 8;
      byte[] abyte2 = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag2 = true;
      this.spr_u2031_ = abyte2;
      byte[] abyte1 = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag1 = true;
      this.spr_u2018_ = abyte1;
      byte[] abyte = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag = true;
      this.spr_u203C_ = abyte;
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprjkd, IllegalStateException {
      this.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, this.spr_u2020_, abyte1, j);
      return this.spr_u2020_;
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) throws IllegalArgumentException {
      if (sprt instanceof sprnjd) {
         sprnjd sprnjd;
         byte[] abyte;
         if ((abyte = (sprnjd = (sprnjd)sprt).spr_u252A_/* $VF was: spr┪ */()).length < this.spr_u2031_.length) {
            System.arraycopy(abyte, 0, this.spr_u2031_, this.spr_u2031_.length - abyte.length, abyte.length);

            int j;
            for (int k = j = 0; k < this.spr_u2031_.length - abyte.length; k = j) {
               this.spr_u2031_[j++] = 0;
            }
         } else {
            System.arraycopy(abyte, 0, this.spr_u2031_, 0, this.spr_u2031_.length);
         }

         this.spr_u2504_/* $VF was: spr┄ */();
         if (sprnjd.spr_u25D1_/* $VF was: spr◑ */() != null) {
            this.spr_u2026_.spr_u2510_/* $VF was: spr┐ */(true, sprnjd.spr_u25D1_/* $VF was: spr◑ */());
            return;
         }
      } else {
         this.spr_u2504_/* $VF was: spr┄ */();
         if (sprt != null) {
            this.spr_u2026_.spr_u2510_/* $VF was: spr┐ */(true, sprt);
         }
      }
   }

   @Override
   public byte spr_u00A7__u06E9_/* $VF was: spr§۩ */(byte i) throws sprjkd, IllegalStateException {
      if (this.spr_u201D_ == 0) {
         this.spr_u2026_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, this.spr_u203C_, 0);
      }

      byte b0 = (byte)(this.spr_u203C_[this.spr_u201D_++] ^ i);
      if (this.spr_u201D_ == this.spr_u2020_) {
         this.spr_u201D_ = 0;
         System.arraycopy(this.spr_u2018_, this.spr_u2020_, this.spr_u2018_, 0, this.spr_u2018_.length - this.spr_u2020_);
         System.arraycopy(this.spr_u203C_, 0, this.spr_u2018_, this.spr_u2018_.length - this.spr_u2020_, this.spr_u2020_);
      }

      return b0;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder()
         .insert(0, this.spr_u2026_.spr_u2589_/* $VF was: spr▉ */())
         .append(sprhym.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u0016.\u001b"))
         .append(this.spr_u2020_ * 8)
         .toString();
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u2020_;
   }
}
