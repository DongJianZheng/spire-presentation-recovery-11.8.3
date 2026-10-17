package com.spire.presentation.packages;

import java.io.IOException;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.HashMap;
import java.util.Map;

public final class sprpfq<T extends Enum> extends sprhfq {
   private final Map<T, String> spr_u201D_;
   private final Map<String, T> spr_u2031_ = new HashMap<>();

   public T spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq sprndq) throws IOException {
      if (sprndq.spr_u2579__u2506_/* $VF was: spr╹┆ */() == sprijq.spr_u00AE_) {
         sprndq.spr_u258B__u2532_/* $VF was: spr▋┲ */();
         return null;
      } else {
         return this.spr_u2031_.get(sprndq.spr_u222E__u2532_/* $VF was: spr∮┲ */());
      }
   }

   public sprpfq(Class<T> oclass) {
      this.spr_u201D_ = new HashMap<>();

      try {
         Field[] afield;
         int i = (afield = oclass.getDeclaredFields()).length;

         for (int j = 0; j < i; j++) {
            Field field;
            if ((field = afield[j]).isEnumConstant()) {
               AccessController.doPrivileged(new sprozp(this, field));
               Enum oenum;
               String s = (oenum = (Enum)field.get(null)).name();
               sprdla sprdla;
               if ((sprdla = field.getAnnotation(sprdla.class)) != null) {
                  s = sprdla.spr_u2522__u00AE_/* $VF was: spr┢® */();
                  String[] astring;
                  int k = (astring = sprdla.spr_u2159__u00A9_/* $VF was: spr⅙© */()).length;

                  int l;
                  for (int i1 = l = 0; i1 < k; i1 = l) {
                     String s1 = astring[l];
                     l++;
                     this.spr_u2031_.put(s1, (T)oenum);
                  }
               }

               this.spr_u2031_.put(s, (T)oenum);
               this.spr_u201D_.put((T)oenum, s);
            }
         }
      } catch (IllegalAccessException illegalaccessexception) {
         throw new AssertionError(illegalaccessexception);
      }
   }

   public void spr_u322E__u20DE__u2532_/* $VF was: spr㈮⃞┲ */(sprwzp sprwzp, T oenum) throws IOException {
      sprwzp.spr_u2019__u2531_/* $VF was: spr’┱ */(oenum == null ? null : this.spr_u201D_.get(oenum));
   }

   public void spr_u21C6__u2532_(com.spire.presentation.packages.sprwzp arg0, java.lang.Object arg1) throws java.io.IOException {
      java.lang.Enum recoveredValue0 = (java.lang.Enum)((java.lang.Object)(arg1));
      ((com.spire.presentation.packages.sprpfq)(this)).spr_u322E__u20DE__u2532_((com.spire.presentation.packages.sprwzp)(arg0), (java.lang.Enum)(recoveredValue0));
      return;
   }

}
