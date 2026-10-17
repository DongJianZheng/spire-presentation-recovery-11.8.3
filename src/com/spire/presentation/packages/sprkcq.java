package com.spire.presentation.packages;

import java.io.IOException;

public class sprkcq<T> extends sprhfq<T> {
   private sprhfq<T> spr_u2031_;

   public void spr_u2501__u2531_/* $VF was: spr━┱ */(sprhfq<T> sprhfq) {
      if (this.spr_u2031_ != null) {
         throw new AssertionError();
      }

      this.spr_u2031_ = sprhfq;
   }

   @Override
   public T spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq sprndq) throws IOException {
      if (this.spr_u2031_ == null) {
         throw new IllegalStateException();
      } else {
         return this.spr_u2031_.spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq);
      }
   }

   @Override
   public void spr_u21C6__u2532_/* $VF was: spr⇆┲ */(sprwzp sprwzp, T object) throws IOException {
      if (this.spr_u2031_ == null) {
         throw new IllegalStateException();
      }

      this.spr_u2031_.spr_u21C6__u2532_/* $VF was: spr⇆┲ */(sprwzp, (T)object);
   }
}
