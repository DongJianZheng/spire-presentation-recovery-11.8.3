package com.spire.presentation.packages;

public class spruxda {
   private int spr_u2020_;
   private sprdrda spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public spruxda(int i, int j, int k, int l, sprdrda sprdrda) {
      this.spr_u2031_ = i;
      this.spr_u201D_ = j;
      this.spr_u203C_ = k;
      this.spr_u2020_ = l;
      this.spr_u2026_ = sprdrda;
   }

   public void spr_u21C6__u2120_/* $VF was: spr⇆℠ */(sprgka sprgka) {
      int i;
      for (int l = i = 0; l < this.spr_u2020_; l = i) {
         int j;
         for (int k = j = 0; k < this.spr_u203C_; k = j) {
            int i1 = j;
            int j1 = j + this.spr_u2031_;
            int k1 = i + this.spr_u201D_;
            j++;
            sprgka.spr_u258A__u2018_/* $VF was: spr▊‘ */(i1, i, j1, k1, this.spr_u2026_);
         }

         i++;
         this.spr_u2026_.spr_u244A__u2121_/* $VF was: spr⑊℡ */();
      }
   }
}
