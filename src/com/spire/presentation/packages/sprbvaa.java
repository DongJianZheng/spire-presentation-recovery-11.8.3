package com.spire.presentation.packages;

public final class sprbvaa {
   public int spr_u2018_;
   public int spr_u2020_;
   public int spr_u2026_;
   public String spr_u203C_;
   public int spr_u201D_;
   public sprjqaa spr_u2031_;

   public sprbvaa(String s, int i, int j, int k, int l, sprjqaa sprjqaa) {
      this.spr_u203C_ = s;
      this.spr_u2018_ = i;
      this.spr_u201D_ = j;
      this.spr_u2020_ = k;
      this.spr_u2026_ = l;
      this.spr_u2031_ = sprjqaa;
   }

   public sprbvaa(String s, int i, int j, sprjqaa sprjqaa) {
      this.spr_u203C_ = s;
      this.spr_u2018_ = this.spr_u201D_ = 0;
      this.spr_u2020_ = i;
      this.spr_u2026_ = j;
      this.spr_u2031_ = sprjqaa;
   }
}
