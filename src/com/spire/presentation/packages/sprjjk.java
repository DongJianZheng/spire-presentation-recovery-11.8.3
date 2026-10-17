package com.spire.presentation.packages;

public class sprjjk implements sprry {
   private final int spr_u2020_;
   private final int spr_u2026_;
   private final byte[] spr_u203C_;
   private final sprmr spr_u201D_;
   private final byte[] spr_u2031_;

   public sprjjk(sprmr sprmr, int i, byte[] abyte, byte[] abyte1, int j) {
      this.spr_u201D_ = sprmr;
      this.spr_u2026_ = i;
      this.spr_u203C_ = abyte;
      this.spr_u2031_ = abyte1;
      this.spr_u2020_ = j;
   }

   @Override
   public String spr_u250F_/* $VF was: spr┏ */() {
      return this.spr_u201D_ instanceof sprxhl
         ? sprcez.spr_u2156__u201C_/* $VF was: spr⅖“ */("I!XXN'H2'FA0SX^1O&")
         : new StringBuilder()
            .insert(0, sprzuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("70&I066#Y"))
            .append(this.spr_u201D_.spr_u2589_/* $VF was: spr▉ */())
            .append(this.spr_u2026_)
            .toString();
   }

   @Override
   public sprdv spr_u2019__u00AC_/* $VF was: spr’¬ */(sprwj sprwj) {
      return new sprwjk(this.spr_u201D_, this.spr_u2026_, this.spr_u2020_, sprwj, this.spr_u2031_, this.spr_u203C_);
   }
}
