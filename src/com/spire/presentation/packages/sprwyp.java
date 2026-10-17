package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

public final class sprwyp<T> extends sprhfq<T> {
   private final Map<String, spraiq> spr_u201D_;
   private final sprbda<T> spr_u2031_;

   @Override
   public T spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq sprndq) throws IOException {
      if (sprndq.spr_u2579__u2506_/* $VF was: spr╹┆ */() == sprijq.spr_u00AE_) {
         sprndq.spr_u258B__u2532_/* $VF was: spr▋┲ */();
         return null;
      }

      Object object = this.spr_u2031_.spr_u2523__u00AE_/* $VF was: spr┣® */();

      try {
         sprndq.spr_u252D__u2532_/* $VF was: spr┭┲ */();

         while (sprndq.spr_u2505__u00AC_/* $VF was: spr┅¬ */()) {
            String s = sprndq.spr_u322F__u20E0__u2533_/* $VF was: spr㈯⃠┳ */();
            spraiq spraiq;
            if ((spraiq = this.spr_u201D_.get(s)) != null && spraiq.spr_u201D_) {
               spraiq.spr_u232D__u2532_/* $VF was: spr⌭┲ */(sprndq, object);
            } else {
               sprndq.spr_u2122__u2532_/* $VF was: spr™┲ */();
            }
         }
      } catch (IllegalStateException illegalstateexception) {
         throw new spricq(illegalstateexception);
      } catch (IllegalAccessException illegalaccessexception) {
         throw new AssertionError(illegalaccessexception);
      }

      sprndq.spr_u2102__u2532_/* $VF was: sprℂ┲ */();
      return (T)object;
   }

   public sprwyp(sprbda<T> sprbda, Map<String, spraiq> map) {
      this.spr_u2031_ = sprbda;
      this.spr_u201D_ = map;
   }

   @Override
   public void spr_u21C6__u2532_/* $VF was: spr⇆┲ */(sprwzp sprwzp, T object) throws IOException {
      if (object == null) {
         sprwzp.spr_u2526__u232E_/* $VF was: spr┦⌮ */();
      } else {
         sprwzp.spr_u252D__u2532_/* $VF was: spr┭┲ */();

         try {
            Iterator iterator = this.spr_u201D_.values().iterator();

            while (iterator.hasNext()) {
               spraiq spraiq;
               if ((spraiq = (spraiq)iterator.next()).spr_u21A1__u2532_/* $VF was: spr↡┲ */(object)) {
                  sprwzp.spr_u2109__u2532_/* $VF was: spr℉┲ */(spraiq.spr_u2031_);
                  spraiq.spr_u21C6__u2532_/* $VF was: spr⇆┲ */(sprwzp, object);
               }
            }
         } catch (IllegalAccessException illegalaccessexception) {
            throw new AssertionError(illegalaccessexception);
         }

         sprwzp.spr_u2102__u2532_/* $VF was: sprℂ┲ */();
      }
   }
}
