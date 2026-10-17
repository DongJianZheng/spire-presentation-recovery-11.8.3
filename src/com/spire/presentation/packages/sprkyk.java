package com.spire.presentation.packages;

public class sprkyk implements spraq {
   private sprmr spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private byte[] spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      int i;
      for (int j = i = 0; j < this.spr_u201D_.length; j = i) {
         this.spr_u201D_[i++] = 0;
      }

      this.spr_u2026_ = 0;
      this.spr_u2020_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      if (this.spr_u2026_ == this.spr_u201D_.length) {
         this.spr_u2020_.spr_u2543_/* $VF was: spr╃ */(this.spr_u201D_, 0, this.spr_u2031_, 0);
         this.spr_u2026_ = 0;
      }

      this.spr_u201D_[this.spr_u2026_++] = (byte)i;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      sprkyk sprkyk = this;

      for (int j = this.spr_u2020_.spr_u257C_/* $VF was: spr╼ */(); sprkyk.spr_u2026_ < j; this.spr_u2026_++) {
         sprkyk = this;
         this.spr_u201D_[this.spr_u2026_] = 0;
      }

      this.spr_u2020_.spr_u2543_/* $VF was: spr╃ */(this.spr_u201D_, 0, this.spr_u2031_, 0);
      System.arraycopy(this.spr_u2031_, 0, abyte, i, this.spr_u203C_);
      this.spr_u2504_/* $VF was: spr┄ */();
      return this.spr_u203C_;
   }

   @Override
   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) {
      this.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2020_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbj);
   }

   /** @deprecated */
   public sprkyk(sprmr sprmr) {
      this(sprmr, sprmr.spr_u257C_/* $VF was: spr╼ */() * 8 / 2);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return this.spr_u2020_.spr_u2589_/* $VF was: spr▉ */();
   }

   /** @deprecated */
   public sprkyk(sprmr sprmr, int i) {
      if (i % 8 != 0) {
         throw new IllegalArgumentException(sprrcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("KNE/uf|j&bs|r/dj&bscrfvcc/ii&7"));
      }

      this.spr_u2020_ = new sprhqk(sprmr);
      this.spr_u203C_ = i / 8;
      byte[] abyte1 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag1 = true;
      this.spr_u2031_ = abyte1;
      byte[] abyte = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      this.spr_u2026_ = 0;
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (j < 0) {
         throw new IllegalArgumentException(sprwsga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f?!y;~'?9;o?o0*9.*&(*~&0?+;~#;!9;6n"));
      }

      int k = this.spr_u2020_.spr_u257C_/* $VF was: spr╼ */();
      int l = 0;
      int i1 = k - this.spr_u2026_;
      if (j > i1) {
         System.arraycopy(abyte, i, this.spr_u201D_, this.spr_u2026_, i1);
         l += this.spr_u2020_.spr_u2543_/* $VF was: spr╃ */(this.spr_u201D_, 0, this.spr_u2031_, 0);
         this.spr_u2026_ = 0;
         j -= i1;
         i += i1;

         for (int j1 = j; j1 > k; j1 = j) {
            l += this.spr_u2020_.spr_u2543_/* $VF was: spr╃ */(abyte, i, this.spr_u2031_, 0);
            j -= k;
            i += k;
         }
      }

      System.arraycopy(abyte, i, this.spr_u201D_, this.spr_u2026_, j);
      this.spr_u2026_ += j;
   }

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return this.spr_u203C_;
   }
}
