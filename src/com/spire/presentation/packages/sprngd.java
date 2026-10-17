package com.spire.presentation.packages;

public class sprngd implements sprqk {
   public byte spr_u2020_ = 0;
   public byte spr_u2026_;
   public byte[] spr_u203C_;
   public byte[] spr_u201D_ = null;
   public byte[] spr_u2031_;

   public sprngd() {
      this.spr_u2026_ = 0;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprhzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("IqO\u007f");
   }

   public void spr_u00A7__uFE3C_/* $VF was: spr§︼ */(byte[] abyte, byte[] abyte1) {
      int k1 = this.spr_u2026_ = 0;
      byte[] abyte2 = new byte[256];
      boolean flag = true;
      this.spr_u201D_ = abyte2;

      for (int i = 0; k1 < 256; k1 = i) {
         int l1 = i;
         byte b2 = (byte)i;
         i++;
         this.spr_u201D_[l1] = b2;
      }

      int j;
      for (int k = j = 0; k < 768; k = j) {
         this.spr_u2026_ = this.spr_u201D_[this.spr_u2026_ + this.spr_u201D_[j & 0xFF] + abyte[j % abyte.length] & 0xFF];
         byte b0 = this.spr_u201D_[j & 0xFF];
         this.spr_u201D_[j & 0xFF] = this.spr_u201D_[this.spr_u2026_ & 0xFF];
         int i1 = this.spr_u2026_ & 255;
         j++;
         this.spr_u201D_[i1] = b0;
      }

      for (int l = j = 0; l < 768; l = j) {
         this.spr_u2026_ = this.spr_u201D_[this.spr_u2026_ + this.spr_u201D_[j & 0xFF] + abyte1[j % abyte1.length] & 0xFF];
         byte b1 = this.spr_u201D_[j & 0xFF];
         this.spr_u201D_[j & 0xFF] = this.spr_u201D_[this.spr_u2026_ & 0xFF];
         int j1 = this.spr_u2026_ & 255;
         j++;
         this.spr_u201D_[j1] = b1;
      }

      this.spr_u2020_ = 0;
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      if (!(sprt instanceof sprnjd)) {
         throw new IllegalArgumentException(sprbvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003\u001e\u0005\u0010u:;:!s%2'286!6' u>  !s<=6? 70s4=u\u001a\u0003"));
      }

      sprnjd sprnjd;
      if (!((sprnjd = (sprnjd)sprt).spr_u25D1_/* $VF was: spr◑ */() instanceof sprnld)) {
         throw new IllegalArgumentException(sprhzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("jRl\\\u001cvRvH?L~N~QzHzNl\u001crIlH?Uq_sI{Y?]?WzE"));
      }

      sprnld sprnld = (sprnld)sprnjd.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u2031_ = sprnjd.spr_u252A_/* $VF was: spr┪ */();
      if (this.spr_u2031_ != null && this.spr_u2031_.length >= 1 && this.spr_u2031_.length <= 768) {
         this.spr_u203C_ = sprnld.spr_u2447_/* $VF was: spr⑇ */();
         this.spr_u00A7__uFE3C_/* $VF was: spr§︼ */(this.spr_u203C_, this.spr_u2031_);
      } else {
         throw new IllegalArgumentException(sprbvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\u0018\u0003\u0016s'6$&<!0 ubu':sbems7*!6&s:5u\u001a\u0003"));
      }
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u00A7__uFE3C_/* $VF was: spr§︼ */(this.spr_u203C_, this.spr_u2031_);
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      if (i + j > abyte.length) {
         throw new sprjkd(sprhzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("vRoIk\u001c}IyZzN?HpS?OwSmH"));
      }

      if (k + j > abyte1.length) {
         throw new spreid(sprbvh.spr_u2156__u201C_/* $VF was: spr⅖“ */(":&!# 'u1 536's!<:s&;:!!"));
      }

      int l;
      for (int i1 = l = 0; i1 < j; i1 = l) {
         this.spr_u2026_ = this.spr_u201D_[this.spr_u2026_ + this.spr_u201D_[this.spr_u2020_ & 0xFF] & 0xFF];
         byte b0 = this.spr_u201D_[this.spr_u201D_[this.spr_u201D_[this.spr_u2026_ & 0xFF] & 0xFF] + 1 & 0xFF];
         byte b1 = this.spr_u201D_[this.spr_u2020_ & 0xFF];
         this.spr_u201D_[this.spr_u2020_ & 0xFF] = this.spr_u201D_[this.spr_u2026_ & 0xFF];
         this.spr_u201D_[this.spr_u2026_ & 0xFF] = b1;
         this.spr_u2020_ = (byte)(this.spr_u2020_ + 1 & 0xFF);
         int j1 = l + k;
         byte b2 = (byte)(abyte[l + i] ^ b0);
         l++;
         abyte1[j1] = b2;
      }

      return j;
   }

   @Override
   public byte spr_u2536_/* $VF was: spr┶ */(byte i) {
      this.spr_u2026_ = this.spr_u201D_[this.spr_u2026_ + this.spr_u201D_[this.spr_u2020_ & 0xFF] & 0xFF];
      byte b0 = this.spr_u201D_[this.spr_u201D_[this.spr_u201D_[this.spr_u2026_ & 0xFF] & 0xFF] + 1 & 0xFF];
      byte b1 = this.spr_u201D_[this.spr_u2020_ & 0xFF];
      this.spr_u201D_[this.spr_u2020_ & 0xFF] = this.spr_u201D_[this.spr_u2026_ & 0xFF];
      this.spr_u201D_[this.spr_u2026_ & 0xFF] = b1;
      this.spr_u2020_ = (byte)(this.spr_u2020_ + 1 & 0xFF);
      return (byte)(i ^ b0);
   }
}
