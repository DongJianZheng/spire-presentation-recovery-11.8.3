package com.spire.presentation.packages;

@sprtea
public class sprxxp {
   @sprtea
   public int spr_u2020_;
   @sprtea
   public boolean spr_u2026_;
   @sprtea
   public int spr_u203C_;
   @sprtea
   public int spr_u201D_ = 0;
   @sprtea
   public boolean spr_u2031_;

   public sprxxp() {
      this.spr_u203C_ = 0;
      this.spr_u2020_ = 0;
      this.spr_u2031_ = false;
      this.spr_u2026_ = false;
   }

   @sprtea
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_ = 0;
      this.spr_u203C_ = -1;
      this.spr_u2020_ = 0;
      this.spr_u2031_ = false;
      this.spr_u2026_ = false;
   }

   @sprtea
   public int spr_u222F__u252A_/* $VF was: spr∯┪ */(spronp spronp) {
      if (this.spr_u2020_ >= spronp.spr_u2535__u252A_/* $VF was: spr┵┪ */()) {
         this.spr_u2026_ = true;
         return -1;
      } else {
         return spronp.spr_u2046__u2523_/* $VF was: spr⁆┣ */()[this.spr_u2020_++] & 0xFF & 0xFF;
      }
   }
}
