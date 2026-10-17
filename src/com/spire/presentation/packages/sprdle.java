package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprdle extends sprope {
   public final sprope spr_u2031_;

   private boolean spr_u201D_;

   @Override
   public void spr_u2502__u222B_/* $VF was: spr│∫ */(int i) throws IOException {
      if (this.spr_u201D_) {
         this.spr_u201D_ = false;
      } else {
         super.spr_u2502__u222B_/* $VF was: spr│∫ */(i);
      }
   }

   public sprdle(sprope sprope, OutputStream outputstream) {
      super(outputstream);
      this.spr_u2031_ = sprope;
      this.spr_u201D_ = true;
   }
}
