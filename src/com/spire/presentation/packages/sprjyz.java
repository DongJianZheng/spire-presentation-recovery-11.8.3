package com.spire.presentation.packages;

public enum sprjyz {
   spr_u2018_(0),
   spr_u201C_(1),
   spr_u201D_(2),
   spr_u203C_(3),
   spr_u2026_(4);

   private int spr_u2020_;

   static {
      sprjyz[] asprjyz = new sprjyz[5];
      boolean flag = true;
      asprjyz[0] = spr_u2018_;
      asprjyz[1] = spr_u201C_;
      asprjyz[2] = spr_u201D_;
      asprjyz[3] = spr_u203C_;
      asprjyz[4] = spr_u2026_;
   }

   public int spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2020_;
   }

   private sprjyz(int value) {
      this.spr_u2020_ = value;
   }
}
