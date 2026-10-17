package com.spire.presentation.packages;

import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLongArray;

public final class spryfq extends sprhfq {
   public final sprhfq spr_u2031_;

   public AtomicLongArray spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq sprndq) throws IOException {
      ArrayList arraylist = new ArrayList();
      sprndq sprndqx = sprndq;
      sprndq.spr_u2554__u2532_/* $VF was: spr╔┲ */();

      while (sprndqx.spr_u2505__u00AC_/* $VF was: spr┅¬ */()) {
         long i = ((Number)this.spr_u2031_.spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq)).longValue();
         sprndqx = sprndq;
         arraylist.add(i);
      }

      sprndq.spr_u2444__u2531_/* $VF was: spr⑄┱ */();
      int k = arraylist.size();
      AtomicLongArray atomiclongarray = new AtomicLongArray(k);

      int j;
      for (int l = j = 0; l < k; l = j) {
         int i1 = j;
         Object object = arraylist.get(j);
         j++;
         atomiclongarray.set(i1, (Long)object);
      }

      return atomiclongarray;
   }

   public void spr_u2540__u2530_/* $VF was: spr╀┰ */(sprwzp sprwzp, AtomicLongArray atomiclongarray) throws IOException {
      sprwzp.spr_u2554__u2532_/* $VF was: spr╔┲ */();
      int i = 0;
      int j = atomiclongarray.length();

      for (int k = i; k < j; k = i) {
         this.spr_u2031_.spr_u21C6__u2532_/* $VF was: spr⇆┲ */(sprwzp, atomiclongarray.get(i++));
      }

      sprwzp.spr_u2444__u2531_/* $VF was: spr⑄┱ */();
   }

   public spryfq(sprhfq sprhfq) {
      this.spr_u2031_ = sprhfq;
   }

   public void spr_u21C6__u2532_(com.spire.presentation.packages.sprwzp arg0, java.lang.Object arg1) throws java.io.IOException {
      java.util.concurrent.atomic.AtomicLongArray recoveredValue0 = (java.util.concurrent.atomic.AtomicLongArray)((java.lang.Object)(arg1));
      ((com.spire.presentation.packages.spryfq)(this)).spr_u2540__u2530_((com.spire.presentation.packages.sprwzp)(arg0), (java.util.concurrent.atomic.AtomicLongArray)(recoveredValue0));
      return;
   }

}
