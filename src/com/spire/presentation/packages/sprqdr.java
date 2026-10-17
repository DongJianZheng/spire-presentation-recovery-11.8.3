package com.spire.presentation.packages;

public class sprqdr {
   private int spr_u203C_;
   private int spr_u201D_;
   private sprwvn spr_u2031_ = new sprwvn();

   public sprqdr(byte[] abyte) {
      this.spr_u203C_ = -1;
      this.spr_u201D_ = -1;
      this.spr_u25A9__u252C_/* $VF was: spr▩┬ */(abyte);
   }

   public sprqdr(byte[] abyte, int i, int j) {
      this.spr_u203C_ = -1;
      this.spr_u201D_ = -1;
      this.spr_u00AE__u252C_/* $VF was: spr®┬ */(abyte, i, j);
   }

   public sprqdr() {
      this.spr_u203C_ = -1;
      this.spr_u201D_ = -1;
   }

   public void spr_u2121__u203B_/* $VF was: spr℡※ */() {
      if (this.spr_u203C_ > 0) {
         this.spr_u203C_--;
      }
   }

   public void spr_u25A9__u252C_/* $VF was: spr▩┬ */(byte[] abyte) {
      this.spr_u00AE__u252C_/* $VF was: spr®┬ */(abyte, 0, abyte.length);
   }

   public void spr_u00AE__u252C_/* $VF was: spr®┬ */(byte[] abyte, int i, int j) {
      sprqdr sprqdr;
      if (this.spr_u203C_ < this.spr_u201D_) {
         sprqdr = this;
         this.spr_u203C_++;
      } else {
         sprqdr = this;
         this.spr_u203C_++;
         this.spr_u201D_++;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, new sprqfr(null));
      }

      sprqdr.spr_u2543__u252C_/* $VF was: spr╃┬ */().spr_u2031_ = abyte;
      this.spr_u2543__u252C_/* $VF was: spr╃┬ */().spr_u203C_ = i;
      this.spr_u2543__u252C_/* $VF was: spr╃┬ */().spr_u201D_ = j;
   }

   public byte spr_u2534_/* $VF was: spr┴ */(int i) {
      if (i >= this.spr_u2543__u252C_/* $VF was: spr╃┬ */().spr_u201D_) {
         throw new IndexOutOfBoundsException();
      } else {
         return this.spr_u2543__u252C_/* $VF was: spr╃┬ */().spr_u2031_[this.spr_u2543__u252C_/* $VF was: spr╃┬ */().spr_u203C_ + i];
      }
   }

   public long spr_u2031__u2013_/* $VF was: spr‱– */() {
      return ((sprqfr)this.spr_u2031_.get(this.spr_u203C_)).spr_u201D_;
   }

   public void spr_u257A__u2529_/* $VF was: spr╺┩ */(int i, byte j) {
      if (i >= this.spr_u2543__u252C_/* $VF was: spr╃┬ */().spr_u201D_) {
         throw new IndexOutOfBoundsException();
      }

      this.spr_u2543__u252C_/* $VF was: spr╃┬ */().spr_u2031_[this.spr_u2543__u252C_/* $VF was: spr╃┬ */().spr_u203C_ + i] = (byte)j;
   }

   private sprqfr spr_u2543__u252C_() {
      return (sprqfr)this.spr_u2031_.get(this.spr_u203C_);
   }
}
