package com.spire.presentation.packages;

@sprtea
public class sprwkn extends sprkmn {
   private int spr_u203C_;
   private sprljn spr_u201D_;
   private int spr_u2031_;

   public sprwkn(int i, sprljn sprljn, int j) {
      this.spr_u2031_ = i;
      this.spr_u201D_ = sprljn;
      this.spr_u203C_ = j;
   }

   public int spr_u322C__u20DD__u2508_/* $VF was: spr㈬⃝┈ */() {
      return this.spr_u203C_;
   }

   public int spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2591__u2509_/* $VF was: spr░┉ */(sprsmn sprsmn) {
      sprsmn.spr_u257C__u2508_/* $VF was: spr╼┈ */(this);
      super.spr_u2591__u2509_/* $VF was: spr░┉ */(sprsmn);
      sprsmn.spr_u2583__u2508_/* $VF was: spr▃┈ */(this);
   }

   public sprljn spr_u215B__u2508_/* $VF was: spr⅛┈ */() {
      return this.spr_u201D_;
   }
}
