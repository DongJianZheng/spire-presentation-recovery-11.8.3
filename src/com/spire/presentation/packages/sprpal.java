package com.spire.presentation.packages;

public class sprpal extends sprouk {
   public sprpal() {
   }

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return 16;
   }

   @Override
   public long spr_u253F__u2046_/* $VF was: spr┿⁆ */() throws sprddl, IllegalStateException {
      throw new UnsupportedOperationException(sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("]'\u007f!W)U`\u0010hP;\u0019&V<\u0019;L8I'K<\\,"));
   }

   public sprpal(int i, int j) {
      super(i, j);
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws sprddl, IllegalStateException {
      this.spr_u2020_ = this.spr_u2020_ >>> (7 - this.spr_u00A9_ << 3);
      this.spr_u2020_ >>>= 8;
      this.spr_u2020_ = this.spr_u2020_ | ((this.spr_u203C_ << 3) + this.spr_u00A9_ & 255L) << 56;
      this.spr_u252A__uFE3C_/* $VF was: spr┪︼ */();
      this.spr_u2031_ ^= 238L;
      this.spr_u2513__uFE3C_/* $VF was: spr┓︼ */(this.spr_u2019_);
      long j = this.spr_u00AE_ ^ this.spr_u00B6_ ^ this.spr_u2031_ ^ this.spr_u201D_;
      this.spr_u00B6_ ^= 221L;
      this.spr_u2513__uFE3C_/* $VF was: spr┓︼ */(this.spr_u2019_);
      long k = this.spr_u00AE_ ^ this.spr_u00B6_ ^ this.spr_u2031_ ^ this.spr_u201D_;
      this.spr_u2504_/* $VF was: spr┄ */();
      sprpxe.spr_u233E__u2021_/* $VF was: spr⌾‡ */(j, abyte, i);
      sprpxe.spr_u233E__u2021_/* $VF was: spr⌾‡ */(k, abyte, i + 8);
      return 16;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, spreyl.spr_u2156__u201C_/* $VF was: spr⅖“ */("KThuyNp\f*\u00055")).append(this.spr_u2018_).append("-").append(this.spr_u2019_).toString();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      super.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u00B6_ ^= 238L;
   }
}
