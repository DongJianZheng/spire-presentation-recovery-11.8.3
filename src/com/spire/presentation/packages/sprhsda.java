package com.spire.presentation.packages;

import java.util.Map;

@Deprecated
public class sprhsda {
   public static <K, V> boolean spr_u257F__u215F_(java.util.Map<K, V> arg0, K arg1, V[] arg2) {
      boolean recoveredValue0 = ((java.util.Map)(arg0)).containsKey((java.lang.Object)(arg1));
      boolean recoveredValue1 = recoveredValue0;
      if ((recoveredValue0 ? 1 : 0) == 0) {
         try {
            java.lang.Class recoveredValue2 = ((java.lang.Object)(arg2)).getClass();
            java.lang.Class recoveredValue3 = ((java.lang.Class)(recoveredValue2)).getComponentType();
            java.lang.Object recoveredValue4 = com.spire.presentation.packages.sprhsda.spr_u257F__u2122_((java.lang.Class)(recoveredValue3));
            ((java.lang.Object[])(arg2))[0] = recoveredValue4;
            return recoveredValue1;
         } catch (java.lang.Exception recoveredValue5) {
            java.lang.RuntimeException recoveredValue7 = new java.lang.RuntimeException((java.lang.Throwable)(recoveredValue5));
            throw recoveredValue7;
         }
      } else {
         java.lang.Object recoveredValue8 = ((java.util.Map)(arg0)).get((java.lang.Object)(arg1));
         ((java.lang.Object[])(arg2))[0] = recoveredValue8;
         return recoveredValue1;
      }
   }

   private static <V> V spr_u257F__u2122_(java.lang.Class<V> arg0) throws java.lang.reflect.InvocationTargetException, java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.NoSuchMethodException {
      java.lang.Class recoveredValue0 = java.lang.Number.class;
      boolean recoveredValue1 = ((java.lang.Class)(recoveredValue0)).isAssignableFrom((java.lang.Class)(arg0));
      if (!((recoveredValue1 ? 1 : 0) == 0)) {
         java.lang.Class[] recoveredValue2 = new java.lang.Class[1];
         java.lang.Class recoveredValue3 = java.lang.Integer.TYPE;
         ((java.lang.Object[])(recoveredValue2))[0] = recoveredValue3;
         java.lang.reflect.Constructor recoveredValue4 = ((java.lang.Class)(arg0)).getConstructor((java.lang.Class[])(recoveredValue2));
         java.lang.Object[] recoveredValue5 = new java.lang.Object[1];
         java.lang.Integer recoveredValue6 = java.lang.Integer.valueOf((int)(0));
         ((java.lang.Object[])(recoveredValue5))[0] = recoveredValue6;
         java.lang.Object recoveredValue7 = ((java.lang.reflect.Constructor)(recoveredValue4)).newInstance((java.lang.Object[])(recoveredValue5));
         return (V)((java.lang.Object)(recoveredValue7));
      }
      java.lang.Class recoveredValue8 = com.spire.presentation.packages.spryhea.class;
      boolean recoveredValue9 = ((java.lang.Class)(recoveredValue8)).isAssignableFrom((java.lang.Class)(arg0));
      if (!((recoveredValue9 ? 1 : 0) == 0)) {
         java.lang.Object recoveredValue10 = ((java.lang.Class)(arg0)).newInstance();
         return (V)((java.lang.Object)(recoveredValue10));
      }
      return (V)((java.lang.Object)(null));
   }
}
