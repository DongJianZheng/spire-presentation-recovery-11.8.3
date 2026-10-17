package com.spire.presentation.packages;

import java.io.IOException;

public class sprleq<T> extends sprhfq<T> {
   public final sprhfq spr_u2031_;

   @Override
   public void spr_u21C6__u2532_/* $VF was: spr⇆┲ */(sprwzp sprwzp, Object object) throws IOException {
      if (object == null) {
         sprwzp.spr_u2526__u232E_/* $VF was: spr┦⌮ */();
      } else {
         this.spr_u2031_.spr_u21C6__u2532_/* $VF was: spr⇆┲ */(sprwzp, object);
      }
   }

   public T spr_u2242__u2531_(com.spire.presentation.packages.sprndq arg0) throws java.io.IOException {
      com.spire.presentation.packages.sprijq recoveredValue0 = ((com.spire.presentation.packages.sprndq)(arg0)).spr_u2579__u2506_();
      com.spire.presentation.packages.sprijq recoveredValue1 = com.spire.presentation.packages.sprijq.spr_u00AE_;
      if (((java.lang.Object)(recoveredValue0)) != ((java.lang.Object)(recoveredValue1))) {
         com.spire.presentation.packages.sprhfq recoveredValue2 = ((com.spire.presentation.packages.sprleq)(this)).spr_u2031_;
         java.lang.Object recoveredValue3 = ((com.spire.presentation.packages.sprhfq)(recoveredValue2)).spr_u2242__u2531_((com.spire.presentation.packages.sprndq)(arg0));
         return (T)((java.lang.Object)(recoveredValue3));
      } else {
         ((com.spire.presentation.packages.sprndq)(arg0)).spr_u258B__u2532_();
         return (T)((java.lang.Object)(null));
      }
   }

   public sprleq(sprhfq sprhfq) {
      this.spr_u2031_ = sprhfq;
   }
}
