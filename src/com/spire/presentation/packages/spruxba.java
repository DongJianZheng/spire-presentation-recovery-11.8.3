package com.spire.presentation.packages;

public class spruxba {
   public int spr_u201D_;
   public int spr_u2031_;

   public spruxba(int i, int j) {
      this.spr_u2031_ = i;
      this.spr_u201D_ = j;
   }

   public int spr_u2122__u3020_/* $VF was: spr™〠 */() {
      return this.spr_u257C__u3020_/* $VF was: spr╼〠 */() ? this.spr_u2031_ + this.spr_u201D_ / 2 : this.spr_u2031_ + (int)Math.floor(this.spr_u201D_ / 2.0);
   }

   public boolean spr_u257C__u3020_/* $VF was: spr╼〠 */() {
      return this.spr_u201D_ % 2 == 0;
   }
}
