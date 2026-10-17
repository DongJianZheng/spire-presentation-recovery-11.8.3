package com.spire.presentation.packages;

public class sprjir {
   private int[] spr_u2020_;
   private sprkor spr_u2026_;
   private short spr_u203C_;
   private int spr_u201D_;
   private byte[] spr_u2031_;

   public sprjir(sprkor sprkor) {
      this.spr_u2026_ = sprkor;
      this.spr_u201D_ = this.spr_u2026_.spr_u215B__u251E_/* $VF was: spr⅛┞ */() & 65535;
      this.spr_u203C_ = this.spr_u2026_.spr_u2525__u2526_/* $VF was: spr┥┦ */();
      this.spr_u2020_ = this.spr_u2026_.spr_u252D__u2526_/* $VF was: spr┭┦ */(this.spr_u203C_, this.spr_u201D_ + 1);
      this.spr_u2031_ = this.spr_u2026_.spr_u2578__u2540_/* $VF was: spr╸╀ */().spr_u2046__u2514_/* $VF was: spr⁆└ */(this.spr_u2020_[this.spr_u201D_] - 1);
   }

   public byte[] spr_u2502__u2541_/* $VF was: spr│╁ */() {
      return this.spr_u2031_;
   }
}
