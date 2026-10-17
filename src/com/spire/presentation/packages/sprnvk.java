package com.spire.presentation.packages;

public class sprnvk implements spraq {
   private sprgf spr_u201C_;
   private static final byte spr_u2018_ = 92;
   private static final int spr_u2020_ = 64;
   private static final byte spr_u2026_ = 54;
   private byte[] spr_u203C_;
   private byte[] spr_u201D_;
   private int spr_u2031_;

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u201C_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201C_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u201C_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u203C_, 0, this.spr_u203C_.length);
   }

   @Override
   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) {
      this.spr_u201C_.spr_u2504_/* $VF was: spr┄ */();
      byte[] abyte;
      if ((abyte = ((sprtpk)sprbj).spr_u2447_/* $VF was: spr⑇ */()).length > 64) {
         this.spr_u201C_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
         this.spr_u201C_.spr_u257E_/* $VF was: spr╾ */(this.spr_u203C_, 0);
         int i = this.spr_u2031_;

         for (int i2 = i; i2 < this.spr_u203C_.length; i2 = i) {
            this.spr_u203C_[i++] = 0;
         }
      } else {
         System.arraycopy(abyte, 0, this.spr_u203C_, 0, abyte.length);

         int j;
         for (int l = j = abyte.length; l < this.spr_u203C_.length; l = j) {
            this.spr_u203C_[j++] = 0;
         }
      }

      byte[] abyte1 = new byte[this.spr_u203C_.length];
      boolean flag = true;
      this.spr_u201D_ = abyte1;
      System.arraycopy(this.spr_u203C_, 0, this.spr_u201D_, 0, this.spr_u203C_.length);

      int k;
      for (int i1 = k = 0; i1 < this.spr_u203C_.length; i1 = k) {
         int k1 = k;
         byte b1 = (byte)(this.spr_u203C_[k] ^ 54);
         k++;
         this.spr_u203C_[k1] = b1;
      }

      for (int j1 = k = 0; j1 < this.spr_u201D_.length; j1 = k) {
         int l1 = k;
         byte b0 = (byte)(this.spr_u201D_[k] ^ 92);
         k++;
         this.spr_u201D_[l1] = b0;
      }

      this.spr_u201C_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u203C_, 0, this.spr_u203C_.length);
   }

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return this.spr_u2031_;
   }

   /** @deprecated */
   public sprnvk(sprgf sprgf) {
      byte[] abyte1 = new byte[64];
      boolean flag1 = true;
      this.spr_u203C_ = abyte1;
      byte[] abyte = new byte[64];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      this.spr_u201C_ = sprgf;
      this.spr_u2031_ = sprgf.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u201C_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   public sprgf spr_u253E__uFE3B_/* $VF was: spr┾︻ */() {
      return this.spr_u201C_;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u201C_.spr_u2589_/* $VF was: spr▉ */()).append(sprajp.spr_u2156__u201C_/* $VF was: spr⅖“ */("-\u000eO\u0007A")).toString();
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      byte[] abyte2 = new byte[this.spr_u2031_];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u201C_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
      this.spr_u201C_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u201D_, 0, this.spr_u201D_.length);
      this.spr_u201C_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      int j = this.spr_u201C_.spr_u257E_/* $VF was: spr╾ */(abyte, i);
      this.spr_u2504_/* $VF was: spr┄ */();
      return j;
   }
}
