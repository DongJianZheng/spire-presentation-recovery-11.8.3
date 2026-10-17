package com.spire.presentation.packages;

import java.awt.Rectangle;

public final class sprfnca extends sprkica {
   public final boolean spr_u2026_;
   public final boolean spr_u203C_;
   public final Rectangle spr_u201D_;
   public final int spr_u2031_;

   public sprfnca(long i, long j, Rectangle rectangle, int k, int l) {
      super(1179471425, i, j);
      this.spr_u201D_ = rectangle.getBounds();
      this.spr_u2031_ = k;
      this.spr_u203C_ = (l & 2) == 0;
      this.spr_u2026_ = (l & 1) != 0;
   }
}
