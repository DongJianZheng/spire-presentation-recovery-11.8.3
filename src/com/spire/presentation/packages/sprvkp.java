package com.spire.presentation.packages;

@sprtea
public class sprvkp {
   private byte[] spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public void spr_u2103__uFE3B_/* $VF was: spr℃︻ */(byte[] abyte, int i) {
      this.spr_u253A__uFEFF__u2014_/* $VF was: spr┺﻿— */(abyte, 0, i);
   }

   public sprvkp() {
      byte[] abyte = new byte[256];
      boolean flag = true;
      this.spr_u203C_ = abyte;
   }

   public void spr_u2326__u244A_/* $VF was: spr⌦⑊ */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      int l = j + i;

      int i1;
      for (int j1 = i1 = i; j1 < l; j1 = i1) {
         this.spr_u2031_ = this.spr_u2031_ + 1 & 0xFF;
         this.spr_u201D_ = (this.spr_u203C_[this.spr_u2031_] & 255) + this.spr_u201D_ & 0xFF;
         byte b0 = this.spr_u203C_[this.spr_u2031_];
         this.spr_u203C_[this.spr_u2031_] = this.spr_u203C_[this.spr_u201D_];
         this.spr_u203C_[this.spr_u201D_] = b0;
         int k1 = i1 - i + k;
         byte b1 = (byte)(abyte[i1] & 0xFF ^ this.spr_u203C_[(this.spr_u203C_[this.spr_u2031_] & 255) + (this.spr_u203C_[this.spr_u201D_] & 255) & 0xFF] & 0xFF);
         i1++;
         abyte1[k1] = b1;
      }
   }

   public void spr_u253E__u2528_/* $VF was: spr┾┨ */(byte[] abyte, byte[] abyte1) {
      this.spr_u2326__u244A_/* $VF was: spr⌦⑊ */(abyte, 0, abyte.length, abyte1, 0);
   }

   public void spr_u253A__uFEFF__u2014_/* $VF was: spr┺﻿— */(byte[] abyte, int i, int j) {
      this.spr_u2326__u244A_/* $VF was: spr⌦⑊ */(abyte, i, j, abyte, i);
   }

   public void spr_u2153__u2520_/* $VF was: spr⅓┠ */(byte[] abyte, int i, int j) {
      int k = 0;
      int l = 0;

      int i1;
      for (int k1 = i1 = 0; k1 < 256; k1 = i1) {
         int l1 = i1;
         byte b1 = (byte)i1;
         i1++;
         this.spr_u203C_[l1] = b1;
      }

      this.spr_u201D_ = this.spr_u2031_ = 0;

      for (int j1 = i1 = 0; j1 < 256; j1 = i1) {
         l = (abyte[k + i] & 255) + (this.spr_u203C_[i1] & 255) + l & 0xFF;
         byte b0 = this.spr_u203C_[i1];
         this.spr_u203C_[i1] = this.spr_u203C_[l];
         this.spr_u203C_[l] = b0;
         j1 = k + 1;
         i1++;
         k = j1 % j;
      }
   }

   public void spr_u2520_/* $VF was: spr┠ */(byte[] abyte) {
      this.spr_u2326__u244A_/* $VF was: spr⌦⑊ */(abyte, 0, abyte.length, abyte, 0);
   }

   public void spr_u2579__u2528_/* $VF was: spr╹┨ */(byte[] abyte) {
      this.spr_u2153__u2520_/* $VF was: spr⅓┠ */(abyte, 0, abyte.length);
   }
}
