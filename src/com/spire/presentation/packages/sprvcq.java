package com.spire.presentation.packages;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

public final class sprvcq<E> extends sprhfq {
   private final sprhfq<E> spr_u201D_;
   private final sprbda<? extends Collection<E>> spr_u2031_;

   public void spr_u2339__u2531_/* $VF was: spr⌹┱ */(sprwzp sprwzp, Collection<E> collection) throws IOException {
      if (collection == null) {
         sprwzp.spr_u2526__u232E_/* $VF was: spr┦⌮ */();
      } else {
         sprwzp.spr_u2554__u2532_/* $VF was: spr╔┲ */();
         Iterator iterator = collection.iterator();
         Iterator iterator1 = iterator;

         while (iterator1.hasNext()) {
            iterator1 = iterator;
            Object object = iterator.next();
            this.spr_u201D_.spr_u21C6__u2532_/* $VF was: spr⇆┲ */(sprwzp, (E)object);
         }

         sprwzp.spr_u2444__u2531_/* $VF was: spr⑄┱ */();
      }
   }

   public Collection<E> spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq sprndq) throws IOException {
      if (sprndq.spr_u2579__u2506_/* $VF was: spr╹┆ */() == sprijq.spr_u00AE_) {
         sprndq.spr_u258B__u2532_/* $VF was: spr▋┲ */();
         return null;
      }

      Collection collection = this.spr_u2031_.spr_u2523__u00AE_/* $VF was: spr┣® */();
      sprndq sprndqx = sprndq;
      sprndq.spr_u2554__u2532_/* $VF was: spr╔┲ */();

      while (sprndqx.spr_u2505__u00AC_/* $VF was: spr┅¬ */()) {
         Object object = this.spr_u201D_.spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq);
         sprndqx = sprndq;
         collection.add(object);
      }

      sprndq.spr_u2444__u2531_/* $VF was: spr⑄┱ */();
      return collection;
   }

   public sprvcq(sprxdq sprxdq, Type type, sprhfq<E> sprhfq, sprbda<? extends Collection<E>> sprbda) {
      this.spr_u201D_ = new sprqzp<>(sprxdq, sprhfq, type);
      this.spr_u2031_ = sprbda;
   }

   public void spr_u21C6__u2532_(com.spire.presentation.packages.sprwzp arg0, java.lang.Object arg1) throws java.io.IOException {
      java.util.Collection recoveredValue0 = (java.util.Collection)((java.lang.Object)(arg1));
      ((com.spire.presentation.packages.sprvcq)(this)).spr_u2339__u2531_((com.spire.presentation.packages.sprwzp)(arg0), (java.util.Collection)(recoveredValue0));
      return;
   }

}
