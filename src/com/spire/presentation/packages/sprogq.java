package com.spire.presentation.packages;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public final class sprogq<K, V> extends sprhfq {
   public final sprvgq spr_u203C_;

   private final sprhfq<V> spr_u2026_;
   private final sprbda<? extends Map<K, V>> spr_u201D_;
   private final sprhfq<K> spr_u2031_;

   public void spr_u253F__u2532_/* $VF was: spr┿┲ */(sprwzp sprwzp, Map<K, V> map) throws IOException {
      if (map == null) {
         sprwzp.spr_u2526__u232E_/* $VF was: spr┦⌮ */();
      } else if (!this.spr_u203C_.spr_u201D_) {
         sprwzp.spr_u252D__u2532_/* $VF was: spr┭┲ */();
         Iterator iterator1 = map.entrySet().iterator();
         Iterator iterator2 = iterator1;

         while (iterator2.hasNext()) {
            Entry entry1 = (Entry)iterator1.next();
            iterator2 = iterator1;
            sprwzp.spr_u2109__u2532_/* $VF was: spr℉┲ */(String.valueOf(entry1.getKey()));
            this.spr_u2026_.spr_u21C6__u2532_/* $VF was: spr⇆┲ */(sprwzp, (V)entry1.getValue());
         }

         sprwzp.spr_u2102__u2532_/* $VF was: sprℂ┲ */();
      } else {
         boolean flag = false;
         ArrayList arraylist = new ArrayList(map.size());
         ArrayList arraylist1 = new ArrayList(map.size());

         Iterator iterator;
         for (Iterator iterator3 = iterator = map.entrySet().iterator(); iterator3.hasNext(); iterator3 = iterator) {
            Entry entry = (Entry)iterator.next();
            sprrbq sprrbqx = this.spr_u2031_.spr_u253C__u2532_/* $VF was: spr┼┲ */((K)entry.getKey());
            arraylist.add(sprrbqx);
            arraylist1.add(entry.getValue());
            flag |= sprrbqx.spr_u2023__u2530_/* $VF was: spr‣┰ */() || sprrbqx.spr_u322D__u20DF__u2531_/* $VF was: spr㈭⃟┱ */();
         }

         if (flag) {
            sprwzp.spr_u2554__u2532_/* $VF was: spr╔┲ */();
            int j = 0;
            int l = arraylist.size();

            for (int j1 = j; j1 < l; j1 = j) {
               sprwzp.spr_u2554__u2532_/* $VF was: spr╔┲ */();
               sprggq.spr_u2242__u2532_/* $VF was: spr≂┲ */((sprrbq)arraylist.get(j), sprwzp);
               this.spr_u2026_.spr_u21C6__u2532_/* $VF was: spr⇆┲ */(sprwzp, (V)arraylist1.get(j++));
               sprwzp.spr_u2444__u2531_/* $VF was: spr⑄┱ */();
            }

            sprwzp.spr_u2444__u2531_/* $VF was: spr⑄┱ */();
         } else {
            sprwzp.spr_u252D__u2532_/* $VF was: spr┭┲ */();
            int i = 0;
            int k = arraylist.size();

            for (int i1 = i; i1 < k; i1 = i) {
               sprrbq sprrbq = (sprrbq)arraylist.get(i);
               sprwzp.spr_u2109__u2532_/* $VF was: spr℉┲ */(this.spr_u25A9__u2532_/* $VF was: spr▩┲ */(sprrbq));
               this.spr_u2026_.spr_u21C6__u2532_/* $VF was: spr⇆┲ */(sprwzp, (V)arraylist1.get(i++));
            }

            sprwzp.spr_u2102__u2532_/* $VF was: sprℂ┲ */();
         }
      }
   }

   public Map<K, V> spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq sprndq) throws IOException {
      sprijq sprijq;
      if ((sprijq = sprndq.spr_u2579__u2506_/* $VF was: spr╹┆ */()) == sprijq.spr_u00AE_) {
         sprndq.spr_u258B__u2532_/* $VF was: spr▋┲ */();
         return null;
      }

      Map map = this.spr_u201D_.spr_u2523__u00AE_/* $VF was: spr┣® */();
      if (sprijq == sprijq.spr_u201D_) {
         sprndq sprndqx = sprndq;
         sprndq.spr_u2554__u2532_/* $VF was: spr╔┲ */();

         while (sprndqx.spr_u2505__u00AC_/* $VF was: spr┅¬ */()) {
            sprndq.spr_u2554__u2532_/* $VF was: spr╔┲ */();
            Object object2 = this.spr_u2031_.spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq);
            Object object3 = this.spr_u2026_.spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq);
            if (map.put(object2, object3) != null) {
               throw new spricq(
                  new StringBuilder()
                     .insert(0, sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018M\fT\u0015[\u001dL\u0019\u0018\u0017]\u0005\u0002\\"))
                     .append(object2)
                     .toString()
               );
            }

            sprndqx = sprndq;
            sprndq.spr_u2444__u2531_/* $VF was: spr⑄┱ */();
         }

         sprndq.spr_u2444__u2531_/* $VF was: spr⑄┱ */();
         return map;
      } else {
         sprndq.spr_u252D__u2532_/* $VF was: spr┭┲ */();

         while (sprndq.spr_u2505__u00AC_/* $VF was: spr┅¬ */()) {
            spreiq.spr_u2031_.spr_u252C__u2532_/* $VF was: spr┬┲ */(sprndq);
            Object object = this.spr_u2031_.spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq);
            Object object1 = this.spr_u2026_.spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq);
            if (map.put(object, object1) != null) {
               throw new spricq(
                  new StringBuilder()
                     .insert(0, sprkza.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c0\b)\u0011&\u00191\u001de\u0013 \u0001\u007fX"))
                     .append(object)
                     .toString()
               );
            }
         }

         sprndq.spr_u2102__u2532_/* $VF was: sprℂ┲ */();
         return map;
      }
   }

   public sprogq(sprvgq sprvgq, sprxdq sprxdq, Type type, sprhfq sprhfq, Type type1, sprhfq sprhfq2, sprbda sprbda) {
      this.spr_u203C_ = sprvgq;
      this.spr_u2031_ = new sprqzp<>(sprxdq, sprhfq, type);
      this.spr_u2026_ = new sprqzp<>(sprxdq, sprhfq, type1);
      this.spr_u201D_ = sprbda;
   }

   private java.lang.String spr_u25A9__u2532_(com.spire.presentation.packages.sprrbq arg0) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprrbq)(arg0)).spr_u2535__u2530_();
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprpcq recoveredValue1 = ((com.spire.presentation.packages.sprrbq)(arg0)).spr_u2590__u2531_();
         com.spire.presentation.packages.sprpcq recoveredValue2 = recoveredValue1;
         boolean recoveredValue3 = ((com.spire.presentation.packages.sprpcq)(recoveredValue1)).spr_u246B__u252A_();
         if (!((recoveredValue3 ? 1 : 0) == 0)) {
            java.lang.Number recoveredValue4 = ((com.spire.presentation.packages.sprpcq)(recoveredValue2)).spr_u2504__u2530_();
            java.lang.String recoveredValue5 = java.lang.String.valueOf((java.lang.Object)(recoveredValue4));
            return (java.lang.String)(recoveredValue5);
         }
         boolean recoveredValue6 = ((com.spire.presentation.packages.sprpcq)(recoveredValue2)).spr_u2551__u2531_();
         if (!((recoveredValue6 ? 1 : 0) == 0)) {
            boolean recoveredValue7 = ((com.spire.presentation.packages.sprpcq)(recoveredValue2)).spr_u25A2__u2531_();
            java.lang.String recoveredValue8 = java.lang.Boolean.toString((boolean)(recoveredValue7));
            return (java.lang.String)(recoveredValue8);
         }
         boolean recoveredValue9 = ((com.spire.presentation.packages.sprpcq)(recoveredValue2)).spr_u2476__u2530_();
         if (!((recoveredValue9 ? 1 : 0) == 0)) {
            java.lang.String recoveredValue10 = ((com.spire.presentation.packages.sprpcq)(recoveredValue2)).spr_u246B__u2531_();
            return (java.lang.String)(recoveredValue10);
         }
         java.lang.AssertionError recoveredValue12 = new java.lang.AssertionError();
         throw recoveredValue12;
      }
      boolean recoveredValue13 = ((com.spire.presentation.packages.sprrbq)(arg0)).spr_u2586__u2531_();
      if (!((recoveredValue13 ? 1 : 0) == 0)) {
         java.lang.String recoveredValue14 = "null";
         return (java.lang.String)(recoveredValue14);
      }
      java.lang.AssertionError recoveredValue16 = new java.lang.AssertionError();
      throw recoveredValue16;
   }

   public void spr_u21C6__u2532_(com.spire.presentation.packages.sprwzp arg0, java.lang.Object arg1) throws java.io.IOException {
      java.util.Map recoveredValue0 = (java.util.Map)((java.lang.Object)(arg1));
      ((com.spire.presentation.packages.sprogq)(this)).spr_u253F__u2532_((com.spire.presentation.packages.sprwzp)(arg0), (java.util.Map)(recoveredValue0));
      return;
   }

}
