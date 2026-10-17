package com.spire.presentation.packages;

import java.io.InputStream;

public class sprwhb implements sprfa {
   public final sprknd spr_u203C_;
   public final sprwdb spr_u201D_;
   public final sprije spr_u2031_;

   @Override
   public sprije spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u2031_;
   }

   public sprwhb(sprwdb sprwdb, sprije sprije, sprknd sprknd) {
      this.spr_u201D_ = sprwdb;
      this.spr_u2031_ = sprije;
      this.spr_u203C_ = sprknd;
   }

   public spreya spr_u2447_/* $VF was: spr⑇ */() {
      return new spreya(sprbyca.spr_u2042__u2030_/* $VF was: spr⁂‰ */(this.spr_u201D_.spr_u201D_));
   }

   @Override
   public InputStream spr_u2508_/* $VF was: spr┈ */(InputStream inputstream) {
      return new sprmhd(inputstream, this.spr_u203C_);
   }
}
