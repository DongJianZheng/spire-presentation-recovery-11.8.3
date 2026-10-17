package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprjfk implements sprgo {
   private final SecureRandom spr_u201D_;
   private final boolean spr_u2031_;

   public sprjfk(SecureRandom securerandom, boolean i) {
      this.spr_u201D_ = securerandom;
      this.spr_u2031_ = (boolean)i;
   }

   @Override
   public sprwj spr_u2534_/* $VF was: spr┴ */(int i) {
      return new sprqkk(this, i);
   }

   public static SecureRandom spr_u2545__u2446_(sprjfk arg0) {
      return arg0.spr_u201D_;
   }

   public static boolean spr_u251D__u2446_(com.spire.presentation.packages.sprjfk arg0) {
      boolean recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }
}
