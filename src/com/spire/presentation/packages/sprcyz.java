package com.spire.presentation.packages;

public final class sprcyz extends sprntz {
   private int spr_u201D_;
   private int spr_u2031_ = 1;

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      super.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
      int a = this.spr_u2031_;
      int l = this.spr_u201D_;

      int ax;
      for (int l1 = ax = 0; l1 < j; l1 = ax) {
         int j1 = Math.min(j, ax + 3854);

         for (int k1 = ax; k1 < j1; k1 = ax) {
            int i2 = i + ax;
            ax++;
            a += abyte[i2] & 255;
            l += a;
         }

         a %= 65521;
         l %= 65521;
      }

      this.spr_u2031_ = a;
      this.spr_u201D_ = l;
   }

   public sprcyz() {
      this.spr_u201D_ = 0;
   }

   @Override
   public int spr_u00AC__u25A1_/* $VF was: spr¬□ */() {
      return this.spr_u201D_ << 16 | this.spr_u2031_;
   }
}
