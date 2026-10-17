package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprjdl implements sprpx {
   public final ThreadLocal<SecureRandom> spr_u2031_ ;

   @Override
   public SecureRandom spr_u2500_/* $VF was: spr─ */() {
      if (this.spr_u2031_.get() == null) {
         this.spr_u2031_.set(new SecureRandom());
      }

      return this.spr_u2031_.get();
   }


   private sprjdl() {
      super();
      java.lang.ThreadLocal recoveredValue1 = new java.lang.ThreadLocal();
      this.spr_u2031_ = (java.lang.ThreadLocal<java.security.SecureRandom>)(recoveredValue1);
      return;
   }

   public sprjdl(com.spire.presentation.packages.sprqll arg0) {
      this();
      return;
   }
}
