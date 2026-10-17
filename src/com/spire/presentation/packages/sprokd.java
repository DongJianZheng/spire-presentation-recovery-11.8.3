package com.spire.presentation.packages;

public class sprokd {
   private final sprh spr_u203C_;
   public int spr_u201D_;
   public byte[] spr_u2031_;

   public int spr_u2501__u21A0_/* $VF was: spr━↠ */() {
      return this.spr_u201D_;
   }

   public sprh spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u203C_;
   }

   public int spr_u2502_/* $VF was: spr│ */() {
      return this.spr_u203C_.spr_u2502_/* $VF was: spr│ */();
   }

   public int spr_u2507_/* $VF was: spr┇ */() {
      return this.spr_u203C_.spr_u2507_/* $VF was: spr┇ */();
   }

   public byte[] spr_u253F__u2046_/* $VF was: spr┿⁆ */() throws sprpjd {
      byte[] abyte = this.spr_u203C_.spr_u250A_/* $VF was: spr┊ */(this.spr_u2031_, 0, this.spr_u201D_);
      this.spr_u2504_/* $VF was: spr┄ */();
      return abyte;
   }

   public void spr_u2520__u21A1_/* $VF was: spr┠↡ */(byte[] abyte, int i, int j) {
      if (j != 0) {
         if (j < 0) {
            throw new IllegalArgumentException(
               spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\u0019p_jXv\u0019h\u001d>\u0019>\u0016{\u001f\u007f\fw\u000e{Xw\u0016n\rjXr\u001dp\u001fj\u0010?")
            );
         }

         if (this.spr_u201D_ + j > this.spr_u2031_.length) {
            throw new sprjkd(
               sprxxd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0006\u001e\u0013\u000f\n\u001a\u0013J\u0013\u0005G\u001a\u0015\u0005\u0004\u000f\u0014\u0019G\u0007\u0002\u0019\u0014\u000b\u0000\u000fG\u001e\b\u0005G\u0006\b\u0004\u0000J\u0001\u0005\u0015J\u0004\u0003\u0017\u0002\u0002\u0018"
               )
            );
         }

         System.arraycopy(abyte, i, this.spr_u2031_, this.spr_u201D_, j);
         this.spr_u201D_ += j;
      }
   }

   public sprokd(sprh sprh) {
      this.spr_u203C_ = sprh;
   }

   public void spr_u2019__u21A0_/* $VF was: spr’↠ */(byte i) {
      if (this.spr_u201D_ >= this.spr_u2031_.length) {
         throw new sprjkd(
            spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0019j\f{\u0015n\f>\fqXn\nq\u001b{\u000bmXs\u001dm\u000b\u007f\u001f{Xj\u0017qXr\u0017p\u001f>\u001eq\n>\u001bw\bv\u001dl"
            )
         );
      }

      this.spr_u2031_[this.spr_u201D_++] = (byte)i;
   }

   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      this.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u203C_.spr_u2510_/* $VF was: spr┐ */((boolean)i, sprt);
      byte[] abyte = new byte[this.spr_u203C_.spr_u2507_/* $VF was: spr┇ */() + (i ? 1 : 0)];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u201D_ = 0;
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      int i;
      if (this.spr_u2031_ != null) {
         for (int j = i = 0; j < this.spr_u2031_.length; j = i) {
            this.spr_u2031_[i++] = 0;
         }
      }

      this.spr_u201D_ = 0;
   }
}
