package com.spire.presentation.packages;

import java.io.IOException;

public class sprmtp extends sprcqp {
   public final sprwvp spr_u2031_;

   @Override
   public long spr_u251F__u00A9_/* $VF was: spr┟© */(sprhrp sprhrp, long i) throws IOException {
      if (sprwvp.spr_u222D__u2536_/* $VF was: spr∭┶ */(this.spr_u2031_) == 0) {
         return -1L;
      }

      long j;
      if ((j = super.spr_u251F__u00A9_/* $VF was: spr┟© */(sprhrp, Math.min(i, sprwvp.spr_u222D__u2536_/* $VF was: spr∭┶ */(this.spr_u2031_)))) == -1L) {
         return -1L;
      }

      sprwvp.spr_u2533__u2536_/* $VF was: spr┳┶ */(this.spr_u2031_, j);
      return j;
   }

   public sprmtp(sprwvp sprwvp, sprrca sprrca) {
      super(sprrca);
      this.spr_u2031_ = sprwvp;
   }
}
