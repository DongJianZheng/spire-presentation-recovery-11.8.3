package com.spire.presentation.packages;

public class sprfjd implements spruc {
   private byte[] spr_u2020_;
   private byte[] spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private sprff spr_u2031_;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      int i;
      for (int j = i = 0; j < this.spr_u2020_.length; j = i) {
         this.spr_u2020_[i++] = 0;
      }

      this.spr_u201D_ = 0;
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      sprfjd sprfjd = this;

      for (int j = this.spr_u2031_.spr_u257C_/* $VF was: spr╼ */(); sprfjd.spr_u201D_ < j; this.spr_u201D_++) {
         sprfjd = this;
         this.spr_u2020_[this.spr_u201D_] = 0;
      }

      this.spr_u2031_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2020_, 0, this.spr_u2026_, 0);
      System.arraycopy(this.spr_u2026_, 0, abyte, i, this.spr_u203C_);
      this.spr_u2504_/* $VF was: spr┄ */();
      return this.spr_u203C_;
   }

   /** @deprecated */
   public sprfjd(sprff sprff, int i) {
      if (i % 8 != 0) {
         throw new IllegalArgumentException(sprzcf.spr_u2156__u201C_/* $VF was: spr⅖“ */("~ pA@\bI\u0004\u0013\fF\u0012GAQ\u0004\u0013\fF\rG\bC\rVA\\\u0007\u0013Y"));
      }

      this.spr_u2031_ = new sprgnd(sprff);
      this.spr_u203C_ = i / 8;
      byte[] abyte1 = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag1 = true;
      this.spr_u2026_ = abyte1;
      byte[] abyte = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag = true;
      this.spr_u2020_ = abyte;
      this.spr_u201D_ = 0;
   }

   @Override
   public void spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprt sprt) {
      this.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2031_.spr_u2510_/* $VF was: spr┐ */(true, sprt);
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (j < 0) {
         throw new IllegalArgumentException(
            sprlfg.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u0013lUvRj\u0013t\u0017\"\u0013\"\u001cg\u0015c\u0006k\u0004gRk\u001cr\u0007vRn\u0017l\u0015v\u001a#")
         );
      }

      int k = this.spr_u2031_.spr_u257C_/* $VF was: spr╼ */();
      int l = 0;
      int i1 = k - this.spr_u201D_;
      if (j > i1) {
         System.arraycopy(abyte, i, this.spr_u2020_, this.spr_u201D_, i1);
         l += this.spr_u2031_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2020_, 0, this.spr_u2026_, 0);
         this.spr_u201D_ = 0;
         j -= i1;
         i += i1;

         for (int j1 = j; j1 > k; j1 = j) {
            l += this.spr_u2031_.spr_u2543_/* $VF was: spr╃ */(abyte, i, this.spr_u2026_, 0);
            j -= k;
            i += k;
         }
      }

      System.arraycopy(abyte, i, this.spr_u2020_, this.spr_u201D_, j);
      this.spr_u201D_ += j;
   }

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return this.spr_u203C_;
   }

   /** @deprecated */
   public sprfjd(sprff sprff) {
      this(sprff, sprff.spr_u257C_/* $VF was: spr╼ */() * 8 / 2);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return this.spr_u2031_.spr_u2589_/* $VF was: spr▉ */();
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      if (this.spr_u201D_ == this.spr_u2020_.length) {
         this.spr_u2031_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2020_, 0, this.spr_u2026_, 0);
         this.spr_u201D_ = 0;
      }

      this.spr_u2020_[this.spr_u201D_++] = (byte)i;
   }
}
