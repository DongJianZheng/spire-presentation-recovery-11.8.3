package com.spire.presentation.packages;

import java.io.File;
import java.io.IOException;

public final class sprrcq extends sprbeq {
   public final java.io.File spr_u201D_;
   public final sprmiq spr_u2031_;

   @Override
   public long spr_u2592__u2536_/* $VF was: spr▒┶ */() {
      return this.spr_u201D_.length();
   }

   public sprrcq(sprmiq sprmiq, File file1) {
      this.spr_u2031_ = sprmiq;
      this.spr_u201D_ = file1;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u2557__u2533_/* $VF was: spr╗┳ */(sprhla sprhla) throws IOException {
      sprrca sprrca = null;

      try {
         sprrca = sprvwp.spr_u2586__u00AE_/* $VF was: spr▆® */(this.spr_u201D_);
         sprhla.spr_u2579__u00AE_/* $VF was: spr╹® */(sprrca);
      } catch (Throwable throwable) {
         sprtpp.spr_u25A1__u2535_/* $VF was: spr□┵ */(sprrca);
         throw throwable;
      }

      sprtpp.spr_u25A1__u2535_/* $VF was: spr□┵ */(sprrca);
   }

   @Override
   public sprmiq spr_u2527__u2536_/* $VF was: spr┧┶ */() {
      return this.spr_u2031_;
   }
}
