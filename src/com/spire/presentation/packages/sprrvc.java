package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprrvc implements sprwh {
   private final SecureRandom spr_u201D_;
   private final boolean spr_u2031_;

   @Override
   public sprbe spr_u2534_/* $VF was: spr┴ */(int i) {
      return new sprozc(this, i);
   }

   public sprrvc(SecureRandom securerandom, boolean i) {
      this.spr_u201D_ = securerandom;
      this.spr_u2031_ = (boolean)i;
   }

   public static boolean spr_u2518__uFE3B_(com.spire.presentation.packages.sprrvc arg0) {
      boolean recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }

   public static java.security.SecureRandom spr_u2553__uFE34_(com.spire.presentation.packages.sprrvc arg0) {
      java.security.SecureRandom recoveredValue0 = arg0.spr_u201D_;
      return recoveredValue0;
   }
}
