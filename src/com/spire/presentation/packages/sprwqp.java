package com.spire.presentation.packages;

public class sprwqp {
   private int spr_u203C_;
   private spronp spr_u201D_;
   private int spr_u2031_;

   @sprtea
   public sprwqp(spronp spronp) {
      this.spr_u201D_ = spronp;
   }

   public int spr_u2156__u2522_/* $VF was: spr⅖┢ */() {
      if (this.spr_u203C_ >= this.spr_u201D_.spr_u2514__u252A_/* $VF was: spr└┪ */()) {
         return -1;
      }

      this.spr_u2031_++;
      return this.spr_u201D_.spr_u257C__u252A_/* $VF was: spr╼┪ */()[this.spr_u203C_++] & 0xFF & 0xFF;
   }

   public int spr_u203B__u2523_/* $VF was: spr※┣ */() {
      return this.spr_u2031_;
   }

   public spronp spr_u2578__u252A_/* $VF was: spr╸┪ */() {
      return this.spr_u201D_;
   }
}
