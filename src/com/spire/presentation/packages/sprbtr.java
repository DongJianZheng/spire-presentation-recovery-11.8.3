package com.spire.presentation.packages;

public class sprbtr {
   private int spr_u203C_;
   private int spr_u201D_ = Integer.MAX_VALUE;
   private int spr_u2031_ = 95;

   public int spr_u215D__u2541_/* $VF was: spr⅝╁ */() {
      return this.spr_u203C_;
   }

   public void spr_u00AE__u2543_/* $VF was: spr®╃ */(int i) {
      this.spr_u203C_ = i;
   }

   public void spr_u3004__u2507_/* $VF was: spr〄┇ */(int i) {
      if (i >= 0 && i <= 100) {
         this.spr_u2031_ = i;
      } else {
         throw new sprquha("value");
      }
   }

   public boolean spr_u258B__u2541_/* $VF was: spr▋╁ */() {
      return false;
   }

   public int spr_u2022__u2508_/* $VF was: spr•┈ */() {
      return this.spr_u2031_;
   }

   public int spr_u322D__u20DF__u2542_/* $VF was: spr㈭⃟╂ */() {
      return this.spr_u201D_;
   }

   public void spr_u2109__u2541_/* $VF was: spr℉╁ */(int i) {
      this.spr_u201D_ = i;
   }
}
