package com.spire.presentation.packages;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;

public final class spruiq<E> extends sprhfq<Object> {
   private final sprhfq<E> spr_u203C_;
   public static final sprvaa spr_u201D_ = new spryeq();
   private final Class<E> spr_u2031_;

   public spruiq(sprxdq sprxdq, sprhfq<E> sprhfq, Class<E> oclass) {
      this.spr_u203C_ = new sprqzp<>(sprxdq, sprhfq, oclass);
      this.spr_u2031_ = oclass;
   }

   @Override
   public void spr_u21C6__u2532_/* $VF was: spr⇆┲ */(sprwzp sprwzp, Object object) throws IOException {
      if (object == null) {
         sprwzp.spr_u2526__u232E_/* $VF was: spr┦⌮ */();
      } else {
         sprwzp.spr_u2554__u2532_/* $VF was: spr╔┲ */();
         int i = 0;
         int j = Array.getLength(object);

         for (int k = i; k < j; k = i) {
            Object object1 = Array.get(object, i);
            i++;
            this.spr_u203C_.spr_u21C6__u2532_/* $VF was: spr⇆┲ */(sprwzp, (E)object1);
         }

         sprwzp.spr_u2444__u2531_/* $VF was: spr⑄┱ */();
      }
   }

   @Override
   public Object spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq sprndq) throws IOException {
      if (sprndq.spr_u2579__u2506_/* $VF was: spr╹┆ */() == sprijq.spr_u00AE_) {
         sprndq.spr_u258B__u2532_/* $VF was: spr▋┲ */();
         return null;
      }

      ArrayList arraylist = new ArrayList();
      sprndq sprndqx = sprndq;
      sprndq.spr_u2554__u2532_/* $VF was: spr╔┲ */();

      while (sprndqx.spr_u2505__u00AC_/* $VF was: spr┅¬ */()) {
         Object object = this.spr_u203C_.spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq);
         sprndqx = sprndq;
         arraylist.add(object);
      }

      sprndq.spr_u2444__u2531_/* $VF was: spr⑄┱ */();
      int j = arraylist.size();
      Object object1 = Array.newInstance(this.spr_u2031_, j);

      int i;
      for (int k = i = 0; k < j; k = i) {
         int l = i++;
         Array.set(object1, l, arraylist.get(l));
      }

      return object1;
   }
}
