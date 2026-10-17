package com.spire.presentation.packages;

import java.lang.reflect.Type;
import java.util.Map;

public final class sprjjq {
   private final Map<Type, sprvga<?>> spr_u201D_;
   private final sprkfq spr_u2031_ = sprkfq.spr_u232C__u2527_/* $VF was: spr⌬┧ */();

   public sprjjq(Map<Type, sprvga<?>> map) {
      this.spr_u201D_ = map;
   }

   public <T> com.spire.presentation.packages.sprbda<T> spr_u252E__u2532_(com.spire.presentation.packages.sprwiq<T> arg0) {
      java.lang.reflect.Type recoveredValue0 = ((com.spire.presentation.packages.sprwiq)(arg0)).spr_u2583_();
      java.lang.reflect.Type recoveredValue1 = recoveredValue0;
      java.lang.Class recoveredValue2 = ((com.spire.presentation.packages.sprwiq)(arg0)).spr_u253B__u2530_();
      java.lang.Class recoveredValue3 = recoveredValue2;
      java.util.Map recoveredValue4 = this.spr_u201D_;
      java.lang.Object recoveredValue5 = ((java.util.Map)(recoveredValue4)).get((java.lang.Object)(recoveredValue1));
      com.spire.presentation.packages.sprvga recoveredValue6 = (com.spire.presentation.packages.sprvga)(recoveredValue5);
      com.spire.presentation.packages.sprvga recoveredValue7 = recoveredValue6;
      if (recoveredValue6 == null) {
         java.util.Map recoveredValue8 = this.spr_u201D_;
         java.lang.Object recoveredValue9 = ((java.util.Map)(recoveredValue8)).get((java.lang.Object)(recoveredValue3));
         com.spire.presentation.packages.sprvga recoveredValue10 = (com.spire.presentation.packages.sprvga)(recoveredValue9);
         com.spire.presentation.packages.sprvga recoveredValue11 = recoveredValue10;
         if (recoveredValue10 == null) {
            com.spire.presentation.packages.sprbda recoveredValue12 = this.spr_u21A0__u2532_((java.lang.Class)(recoveredValue3));
            com.spire.presentation.packages.sprbda recoveredValue13 = recoveredValue12;
            if (recoveredValue12 == null) {
               com.spire.presentation.packages.sprbda recoveredValue14 = this.spr_u257F__u2532_((java.lang.reflect.Type)(recoveredValue1), (java.lang.Class)(recoveredValue3));
               com.spire.presentation.packages.sprbda recoveredValue15 = recoveredValue14;
               if (recoveredValue14 == null) {
                  com.spire.presentation.packages.sprbda recoveredValue16 = this.spr_u2154__u2533_((java.lang.reflect.Type)(recoveredValue1), (java.lang.Class)(recoveredValue3));
                  return (com.spire.presentation.packages.sprbda<T>)((com.spire.presentation.packages.sprbda)(recoveredValue16));
               } else {
                  return (com.spire.presentation.packages.sprbda<T>)((com.spire.presentation.packages.sprbda)(recoveredValue15));
               }
            } else {
               return (com.spire.presentation.packages.sprbda<T>)((com.spire.presentation.packages.sprbda)(recoveredValue13));
            }
         } else {
            com.spire.presentation.packages.sprdiq recoveredValue18 = new com.spire.presentation.packages.sprdiq((com.spire.presentation.packages.sprjjq)(this), (com.spire.presentation.packages.sprvga)(recoveredValue11), (java.lang.reflect.Type)(recoveredValue1));
            return (com.spire.presentation.packages.sprbda<T>)((com.spire.presentation.packages.sprbda)(recoveredValue18));
         }
      } else {
         com.spire.presentation.packages.sprhbq recoveredValue20 = new com.spire.presentation.packages.sprhbq((com.spire.presentation.packages.sprjjq)(this), (com.spire.presentation.packages.sprvga)(recoveredValue7), (java.lang.reflect.Type)(recoveredValue1));
         return (com.spire.presentation.packages.sprbda<T>)((com.spire.presentation.packages.sprbda)(recoveredValue20));
      }
   }

   @Override
   public String toString() {
      return this.spr_u201D_.toString();
   }

   private <T> com.spire.presentation.packages.sprbda<T> spr_u2154__u2533_(java.lang.reflect.Type arg0, java.lang.Class<? super T> arg1) {
      com.spire.presentation.packages.sprqhq recoveredValue1 = new com.spire.presentation.packages.sprqhq((com.spire.presentation.packages.sprjjq)(this), (java.lang.Class)(arg1), (java.lang.reflect.Type)(arg0));
      return (com.spire.presentation.packages.sprbda<T>)((com.spire.presentation.packages.sprbda)(recoveredValue1));
   }

   private <T> com.spire.presentation.packages.sprbda<T> spr_u257F__u2532_(java.lang.reflect.Type arg0, java.lang.Class<? super T> arg1) {
      java.lang.Class recoveredValue0 = java.util.Collection.class;
      boolean recoveredValue1 = ((java.lang.Class)(recoveredValue0)).isAssignableFrom((java.lang.Class)(arg1));
      if (!((recoveredValue1 ? 1 : 0) == 0)) {
         java.lang.Class recoveredValue2 = java.util.SortedSet.class;
         boolean recoveredValue3 = ((java.lang.Class)(recoveredValue2)).isAssignableFrom((java.lang.Class)(arg1));
         if (!((recoveredValue3 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprfzp recoveredValue5 = new com.spire.presentation.packages.sprfzp((com.spire.presentation.packages.sprjjq)(this));
            return (com.spire.presentation.packages.sprbda<T>)((com.spire.presentation.packages.sprbda)(recoveredValue5));
         }
         java.lang.Class recoveredValue6 = java.util.EnumSet.class;
         boolean recoveredValue7 = ((java.lang.Class)(recoveredValue6)).isAssignableFrom((java.lang.Class)(arg1));
         if (!((recoveredValue7 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprkzp recoveredValue9 = new com.spire.presentation.packages.sprkzp((com.spire.presentation.packages.sprjjq)(this), (java.lang.reflect.Type)(arg0));
            return (com.spire.presentation.packages.sprbda<T>)((com.spire.presentation.packages.sprbda)(recoveredValue9));
         }
         java.lang.Class recoveredValue10 = java.util.Set.class;
         boolean recoveredValue11 = ((java.lang.Class)(recoveredValue10)).isAssignableFrom((java.lang.Class)(arg1));
         if (!((recoveredValue11 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprcgq recoveredValue13 = new com.spire.presentation.packages.sprcgq((com.spire.presentation.packages.sprjjq)(this));
            return (com.spire.presentation.packages.sprbda<T>)((com.spire.presentation.packages.sprbda)(recoveredValue13));
         }
         java.lang.Class recoveredValue14 = java.util.Queue.class;
         boolean recoveredValue15 = ((java.lang.Class)(recoveredValue14)).isAssignableFrom((java.lang.Class)(arg1));
         if (!((recoveredValue15 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprzfq recoveredValue17 = new com.spire.presentation.packages.sprzfq((com.spire.presentation.packages.sprjjq)(this));
            return (com.spire.presentation.packages.sprbda<T>)((com.spire.presentation.packages.sprbda)(recoveredValue17));
         }
         com.spire.presentation.packages.sprgdq recoveredValue19 = new com.spire.presentation.packages.sprgdq((com.spire.presentation.packages.sprjjq)(this));
         return (com.spire.presentation.packages.sprbda<T>)((com.spire.presentation.packages.sprbda)(recoveredValue19));
      }
      java.lang.Class recoveredValue20 = java.util.Map.class;
      boolean recoveredValue21 = ((java.lang.Class)(recoveredValue20)).isAssignableFrom((java.lang.Class)(arg1));
      if (!((recoveredValue21 ? 1 : 0) == 0)) {
         java.lang.Class recoveredValue22 = java.util.concurrent.ConcurrentNavigableMap.class;
         boolean recoveredValue23 = ((java.lang.Class)(recoveredValue22)).isAssignableFrom((java.lang.Class)(arg1));
         if (!((recoveredValue23 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprnzp recoveredValue25 = new com.spire.presentation.packages.sprnzp((com.spire.presentation.packages.sprjjq)(this));
            return (com.spire.presentation.packages.sprbda<T>)((com.spire.presentation.packages.sprbda)(recoveredValue25));
         }
         java.lang.Class recoveredValue26 = java.util.concurrent.ConcurrentMap.class;
         boolean recoveredValue27 = ((java.lang.Class)(recoveredValue26)).isAssignableFrom((java.lang.Class)(arg1));
         if (!((recoveredValue27 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.spryhq recoveredValue29 = new com.spire.presentation.packages.spryhq((com.spire.presentation.packages.sprjjq)(this));
            return (com.spire.presentation.packages.sprbda<T>)((com.spire.presentation.packages.sprbda)(recoveredValue29));
         }
         java.lang.Class recoveredValue30 = java.util.SortedMap.class;
         boolean recoveredValue31 = ((java.lang.Class)(recoveredValue30)).isAssignableFrom((java.lang.Class)(arg1));
         if (!((recoveredValue31 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprgaq recoveredValue33 = new com.spire.presentation.packages.sprgaq((com.spire.presentation.packages.sprjjq)(this));
            return (com.spire.presentation.packages.sprbda<T>)((com.spire.presentation.packages.sprbda)(recoveredValue33));
         }
         boolean recoveredValue34 = ((java.lang.Object)(arg0) instanceof java.lang.reflect.ParameterizedType);
         if ((recoveredValue34 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprphq recoveredValue36 = new com.spire.presentation.packages.sprphq((com.spire.presentation.packages.sprjjq)(this));
            return (com.spire.presentation.packages.sprbda<T>)((com.spire.presentation.packages.sprbda)(recoveredValue36));
         } else {
            java.lang.Class recoveredValue37 = java.lang.String.class;
            java.lang.reflect.ParameterizedType recoveredValue38 = (java.lang.reflect.ParameterizedType)((java.lang.Object)(arg0));
            java.lang.reflect.Type[] recoveredValue39 = ((java.lang.reflect.ParameterizedType)(recoveredValue38)).getActualTypeArguments();
            java.lang.reflect.Type recoveredValue40 = recoveredValue39[0];
            com.spire.presentation.packages.sprwiq recoveredValue41 = com.spire.presentation.packages.sprwiq.spr_u2501__u2530_((java.lang.reflect.Type)(recoveredValue40));
            java.lang.Class recoveredValue42 = ((com.spire.presentation.packages.sprwiq)(recoveredValue41)).spr_u253B__u2530_();
            boolean recoveredValue43 = ((java.lang.Class)(recoveredValue37)).isAssignableFrom((java.lang.Class)(recoveredValue42));
            if (!((recoveredValue43 ? 1 : 0) != 0)) {
               com.spire.presentation.packages.sprdbq recoveredValue45 = new com.spire.presentation.packages.sprdbq((com.spire.presentation.packages.sprjjq)(this));
               return (com.spire.presentation.packages.sprbda<T>)((com.spire.presentation.packages.sprbda)(recoveredValue45));
            }
            com.spire.presentation.packages.sprphq recoveredValue47 = new com.spire.presentation.packages.sprphq((com.spire.presentation.packages.sprjjq)(this));
            return (com.spire.presentation.packages.sprbda<T>)((com.spire.presentation.packages.sprbda)(recoveredValue47));
         }
      }
      return (com.spire.presentation.packages.sprbda<T>)((com.spire.presentation.packages.sprbda)(null));
   }

   private <T> com.spire.presentation.packages.sprbda<T> spr_u21A0__u2532_(java.lang.Class<? super T> arg0) {
      try {
         java.lang.Class[] recoveredValue0 = new java.lang.Class[0];
         java.lang.reflect.Constructor recoveredValue1 = ((java.lang.Class)(arg0)).getDeclaredConstructor((java.lang.Class[])(recoveredValue0));
         java.lang.reflect.Constructor recoveredValue2 = recoveredValue1;
         boolean recoveredValue3 = ((java.lang.reflect.Constructor)(recoveredValue1)).isAccessible();
         if ((recoveredValue3 ? 1 : 0) != 0) {
            com.spire.presentation.packages.sprsyp recoveredValue5 = new com.spire.presentation.packages.sprsyp((com.spire.presentation.packages.sprjjq)(this), (java.lang.reflect.Constructor)(recoveredValue2));
            return (com.spire.presentation.packages.sprbda<T>)((com.spire.presentation.packages.sprbda)(recoveredValue5));
         } else {
            com.spire.presentation.packages.sprkfq recoveredValue6 = ((com.spire.presentation.packages.sprjjq)(this)).spr_u2031_;
            ((com.spire.presentation.packages.sprkfq)(recoveredValue6)).spr_u322B__u20E1__u2532_((java.lang.reflect.AccessibleObject)(recoveredValue2));
            com.spire.presentation.packages.sprsyp recoveredValue8 = new com.spire.presentation.packages.sprsyp((com.spire.presentation.packages.sprjjq)(this), (java.lang.reflect.Constructor)(recoveredValue2));
            return (com.spire.presentation.packages.sprbda<T>)((com.spire.presentation.packages.sprbda)(recoveredValue8));
         }
      } catch (java.lang.NoSuchMethodException recoveredValue9) {
         return (com.spire.presentation.packages.sprbda<T>)((com.spire.presentation.packages.sprbda)(null));
      }
   }
}
