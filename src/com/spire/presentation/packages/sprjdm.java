package com.spire.presentation.packages;

import java.io.IOException;

public class sprjdm extends sprxam {
   public int spr_u2031_;

   public sprjdm(sprmam sprmam) throws IOException {
      super(sprmam);
      this.spr_u2031_ = sprmam.read();
   }

   public int spr_u250F_/* $VF was: spr┏ */() {
      return this.spr_u2031_;
   }
}
