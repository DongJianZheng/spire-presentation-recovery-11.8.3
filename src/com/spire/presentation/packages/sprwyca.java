package com.spire.presentation.packages;

public class sprwyca {
   public int spr_u00B6_;
   public byte[] spr_u201C_;
   public int spr_u2018_;
   public int spr_u2020_;
   public int spr_u2026_;
   public byte[] spr_u203C_;
   public int spr_u201D_;
   public sprzqca spr_u2031_;

   public sprwyca(int i, int j, int k, int l) {
      byte[] abyte1 = new byte[i];
      boolean flag1 = true;
      this.spr_u203C_ = abyte1;
      byte[] abyte = new byte[i + (i / 32768 + 1) * 5 * 2];
      boolean flag = true;
      this.spr_u201C_ = abyte;
      this.spr_u2031_ = new sprzqca();
      this.spr_u2031_.spr_u251A__u2503_/* $VF was: spr┚┃ */(j, false);
      this.spr_u2031_.spr_u2046_ = this.spr_u201C_;
      this.spr_u2031_.spr_u203C_ = this.spr_u203C_;
      this.spr_u201D_ = l;
   }
}
