package com.spire.presentation.packages;

import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerArray;

public final class sprnhq extends sprhfq {
   public void spr_u2155__u2532_/* $VF was: spr⅕┲ */(sprwzp sprwzp, AtomicIntegerArray atomicintegerarray) throws IOException {
      sprwzp.spr_u2554__u2532_/* $VF was: spr╔┲ */();
      int i = 0;
      int j = atomicintegerarray.length();

      for (int k = i; k < j; k = i) {
         sprwzp.spr_u2521__u2532_/* $VF was: spr┡┲ */(atomicintegerarray.get(i++));
      }

      sprwzp.spr_u2444__u2531_/* $VF was: spr⑄┱ */();
   }

   public AtomicIntegerArray spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq sprndq) throws IOException {
      ArrayList arraylist = new ArrayList();
      sprndq sprndqx = sprndq;
      sprndq.spr_u2554__u2532_/* $VF was: spr╔┲ */();

      for (; sprndqx.spr_u2505__u00AC_/* $VF was: spr┅¬ */(); sprndqx = sprndq) {
         try {
            int i = sprndq.spr_uFE3B__u2532_/* $VF was: spr︻┲ */();
            arraylist.add(i);
         } catch (NumberFormatException numberformatexception) {
            throw new spricq(numberformatexception);
         }
      }

      sprndq.spr_u2444__u2531_/* $VF was: spr⑄┱ */();
      int k = arraylist.size();
      AtomicIntegerArray atomicintegerarray = new AtomicIntegerArray(k);

      int j;
      for (int l = j = 0; l < k; l = j) {
         int i1 = j;
         Object object = arraylist.get(j);
         j++;
         atomicintegerarray.set(i1, (Integer)object);
      }

      return atomicintegerarray;
   }

   public void spr_u21C6__u2532_(com.spire.presentation.packages.sprwzp arg0, java.lang.Object arg1) throws java.io.IOException {
      java.util.concurrent.atomic.AtomicIntegerArray recoveredValue0 = (java.util.concurrent.atomic.AtomicIntegerArray)((java.lang.Object)(arg1));
      ((com.spire.presentation.packages.sprnhq)(this)).spr_u2155__u2532_((com.spire.presentation.packages.sprwzp)(arg0), (java.util.concurrent.atomic.AtomicIntegerArray)(recoveredValue0));
      return;
   }

}
