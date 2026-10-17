package com.spire.presentation.packages;

import java.io.IOException;

public final class sprwlea {
   public final sprldea spr_u2020_;
   public final sprldea spr_u2026_;
   public final sprldea spr_u203C_;
   public final sprldea spr_u201D_;
   public final sprldea spr_u2031_;

   public sprwlea(sprskea sprskea, int i) throws IOException {
      this.spr_u201D_ = new sprldea(sprskea, 280 + (i > 0 ? 1 << i : 0));
      this.spr_u2020_ = new sprldea(sprskea, 256);
      this.spr_u2026_ = new sprldea(sprskea, 256);
      this.spr_u2031_ = new sprldea(sprskea, 256);
      this.spr_u203C_ = new sprldea(sprskea, 40);
   }
}
