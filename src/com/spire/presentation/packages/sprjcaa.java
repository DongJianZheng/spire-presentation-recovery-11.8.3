package com.spire.presentation.packages;

public final class sprjcaa {
   public final char[] spr_u203C_;
   public final char[] spr_u201D_;
   public int spr_u2031_;

   public final void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_ = 0;
   }

   public final void spr_u2514__u25A0_/* $VF was: spr└■ */(char i, char j) {
      this.spr_u201D_[this.spr_u2031_] = (char)i;
      this.spr_u203C_[this.spr_u2031_++] = (char)j;
   }

   public final void spr_u3181__u25A0_/* $VF was: sprㆁ■ */(sprjcaa sprjcaa) {
      this.spr_u2031_ = sprjcaa.spr_u2031_;
      System.arraycopy(sprjcaa.spr_u201D_, 0, this.spr_u201D_, 0, this.spr_u2031_);
      System.arraycopy(sprjcaa.spr_u203C_, 0, this.spr_u203C_, 0, this.spr_u2031_);
   }

   public sprjcaa(int i) {
      char[] achar1 = new char[i];
      boolean flag1 = true;
      this.spr_u201D_ = achar1;
      char[] achar = new char[i];
      boolean flag = true;
      this.spr_u203C_ = achar;
   }
}
