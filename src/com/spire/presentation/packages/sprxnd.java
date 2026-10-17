package com.spire.presentation.packages;

public class sprxnd implements spruc {
   private byte[] spr_u201C_;
   private int spr_u2018_;
   private static final byte spr_u2020_ = 92;
   private static final byte spr_u2026_ = 54;
   private sprlc spr_u203C_;
   private byte[] spr_u201D_;
   private static final int spr_u2031_ = 64;

   public sprlc spr_u253E__uFE3B_/* $VF was: spr┾︻ */() {
      return this.spr_u203C_;
   }

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return this.spr_u2018_;
   }

   /** @deprecated */
   public sprxnd(sprlc sprlc) {
      byte[] abyte1 = new byte[64];
      boolean flag1 = true;
      this.spr_u201D_ = abyte1;
      byte[] abyte = new byte[64];
      boolean flag = true;
      this.spr_u201C_ = abyte;
      this.spr_u203C_ = sprlc;
      this.spr_u2018_ = sprlc.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public void spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprt sprt) {
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
      byte[] abyte;
      if ((abyte = ((sprnld)sprt).spr_u2447_/* $VF was: spr⑇ */()).length > 64) {
         this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
         this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(this.spr_u201D_, 0);
         int i = this.spr_u2018_;

         for (int i2 = i; i2 < this.spr_u201D_.length; i2 = i) {
            this.spr_u201D_[i++] = 0;
         }
      } else {
         System.arraycopy(abyte, 0, this.spr_u201D_, 0, abyte.length);

         int j;
         for (int l = j = abyte.length; l < this.spr_u201D_.length; l = j) {
            this.spr_u201D_[j++] = 0;
         }
      }

      byte[] abyte1 = new byte[this.spr_u201D_.length];
      boolean flag = true;
      this.spr_u201C_ = abyte1;
      System.arraycopy(this.spr_u201D_, 0, this.spr_u201C_, 0, this.spr_u201D_.length);

      int k;
      for (int i1 = k = 0; i1 < this.spr_u201D_.length; i1 = k) {
         int k1 = k;
         byte b1 = (byte)(this.spr_u201D_[k] ^ 54);
         k++;
         this.spr_u201D_[k1] = b1;
      }

      for (int j1 = k = 0; j1 < this.spr_u201C_.length; j1 = k) {
         int l1 = k;
         byte b0 = (byte)(this.spr_u201C_[k] ^ 92);
         k++;
         this.spr_u201C_[l1] = b0;
      }

      this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u201D_, 0, this.spr_u201D_.length);
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u203C_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u203C_.spr_u2589_/* $VF was: spr▉ */()).append(sprbnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("b|\u0000u\u000e")).toString();
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      byte[] abyte2 = new byte[this.spr_u2018_];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
      this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u201C_, 0, this.spr_u201C_.length);
      this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      int j = this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte, i);
      this.spr_u2504_/* $VF was: spr┄ */();
      return j;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u201D_, 0, this.spr_u201D_.length);
   }
}
