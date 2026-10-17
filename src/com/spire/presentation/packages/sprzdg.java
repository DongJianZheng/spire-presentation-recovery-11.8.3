package com.spire.presentation.packages;

public class sprzdg implements sprpm {
   private final boolean spr_u201C_;
   private final int spr_u2018_;
   private final int spr_u2020_;
   private final int spr_u2026_;
   private final int spr_u203C_;
   private final int spr_u201D_;
   private final int spr_u2031_;

   @Override
   public int spr_u2444__u00AC_/* $VF was: spr⑄¬ */() {
      return this.spr_u2031_;
   }

   public sprzdg(boolean i, int j, int k, int l, int i1, int j1, int k1) {
      this.spr_u201C_ = (boolean)i;
      this.spr_u2031_ = j;
      this.spr_u2018_ = k;
      this.spr_u203C_ = l;
      this.spr_u2026_ = i1;
      this.spr_u201D_ = j1;
      this.spr_u2020_ = k1;
   }

   @Override
   public sprncg spr_u2500_/* $VF was: spr─ */() {
      return new sprfvf(this.spr_u201C_, this.spr_u2031_, this.spr_u2018_, this.spr_u203C_, this.spr_u2026_, this.spr_u201D_, this.spr_u2020_);
   }
}
