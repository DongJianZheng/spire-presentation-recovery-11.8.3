package com.spire.presentation.packages;

public class sprxgaa {
   public int spr_u2018_;
   public int spr_u2020_;
   public sprvrx<sprmtz> spr_u2026_;
   public int spr_u203C_;
   public boolean spr_u201D_;
   public spryfa spr_u2031_;

   public sprxgaa(int i, int j, int k, spryfa spryfa) {
      this.spr_u2020_ = i;
      this.spr_u2018_ = j;
      this.spr_u203C_ = k;
      this.spr_u2031_ = spryfa;
      this.spr_u2026_ = new sprvrx<>();
      this.spr_u201D_ = false;
   }

   public int spr_u2540__u25CD_/* $VF was: spr╀◍ */() {
      return this.spr_u2026_.size() == 0 ? this.spr_u203C_ : this.spr_u2026_.spr_u232C__u00A9_/* $VF was: spr⌬© */(this.spr_u2026_.size() - 1).spr_u25D0__u25D0_/* $VF was: spr◐◐ */().spr_u201D_;
   }
}
