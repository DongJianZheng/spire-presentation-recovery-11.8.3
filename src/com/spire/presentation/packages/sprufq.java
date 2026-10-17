package com.spire.presentation.packages;

import java.io.IOException;

public class sprufq<T> extends sprhfq<T> {
   public final sprwiq spr_u2018_;
   public final sprzyp spr_u2020_;
   public final sprxdq spr_u203C_;
   public final boolean spr_u201D_;
   public final boolean spr_u2031_;

   private sprhfq<T> spr_u2026_;

   @Override
   public void spr_u21C6__u2532_(com.spire.presentation.packages.sprwzp arg0, T arg1) throws java.io.IOException {
      boolean recoveredValue0 = this.spr_u201D_;
      if ((recoveredValue0 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprhfq recoveredValue1 = this.spr_u2580__u252B_();
         ((com.spire.presentation.packages.sprhfq)(recoveredValue1)).spr_u21C6__u2532_((com.spire.presentation.packages.sprwzp)(arg0), (java.lang.Object)(arg1));
         return;
      } else {
         com.spire.presentation.packages.sprwzp recoveredValue2 = ((com.spire.presentation.packages.sprwzp)(arg0)).spr_u2526__u232E_();
         return;
      }
   }

   public sprufq(sprzyp sprzyp, boolean i, boolean j, sprxdq sprxdq, sprwiq sprwiq) {
      this.spr_u2020_ = sprzyp;
      this.spr_u2031_ = (boolean)i;
      this.spr_u201D_ = (boolean)j;
      this.spr_u203C_ = sprxdq;
      this.spr_u2018_ = sprwiq;
   }

   public T spr_u2242__u2531_(com.spire.presentation.packages.sprndq arg0) throws java.io.IOException {
      boolean recoveredValue0 = this.spr_u2031_;
      if ((recoveredValue0 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprhfq recoveredValue1 = this.spr_u2580__u252B_();
         java.lang.Object recoveredValue2 = ((com.spire.presentation.packages.sprhfq)(recoveredValue1)).spr_u2242__u2531_((com.spire.presentation.packages.sprndq)(arg0));
         return (T)((java.lang.Object)(recoveredValue2));
      } else {
         ((com.spire.presentation.packages.sprndq)(arg0)).spr_u2122__u2532_();
         return (T)((java.lang.Object)(null));
      }
   }

   private com.spire.presentation.packages.sprhfq<T> spr_u2580__u252B_() {
      com.spire.presentation.packages.sprhfq recoveredValue0 = this.spr_u2026_;
      com.spire.presentation.packages.sprhfq recoveredValue1 = recoveredValue0;
      if (recoveredValue0 == null) {
         com.spire.presentation.packages.sprxdq recoveredValue2 = this.spr_u203C_;
         com.spire.presentation.packages.sprzyp recoveredValue3 = this.spr_u2020_;
         com.spire.presentation.packages.sprwiq recoveredValue4 = this.spr_u2018_;
         com.spire.presentation.packages.sprhfq recoveredValue5 = ((com.spire.presentation.packages.sprxdq)(recoveredValue2)).spr_u253A__u2530_((com.spire.presentation.packages.sprvaa)(recoveredValue3), (com.spire.presentation.packages.sprwiq)(recoveredValue4));
         this.spr_u2026_ = recoveredValue5;
         return (com.spire.presentation.packages.sprhfq<T>)((com.spire.presentation.packages.sprhfq)(recoveredValue5));
      } else {
         return (com.spire.presentation.packages.sprhfq<T>)((com.spire.presentation.packages.sprhfq)(recoveredValue1));
      }
   }
}
