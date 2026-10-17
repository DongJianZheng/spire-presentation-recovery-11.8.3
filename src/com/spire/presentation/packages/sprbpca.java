package com.spire.presentation.packages;

import java.lang.ref.WeakReference;
import java.math.BigInteger;
import java.util.HashMap;

public class sprbpca {
   private static final HashMap<Integer, WeakReference<Object>> spr_u2020_ = new HashMap<>();
   private static int spr_u2026_ = 0;
   private static long spr_u203C_ = 0L;
   private static BigInteger spr_u201D_ = BigInteger.ZERO;
   private static final Object spr_u2031_ = new Object();

   public static int spr_u2504__u2159_(java.lang.Object arg0) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue2 = new com.spire.presentation.packages.sprkyja((java.lang.String)(("data")));
         throw recoveredValue2;
      }
      java.lang.ref.WeakReference recoveredValue4 = new java.lang.ref.WeakReference((java.lang.Object)(arg0));
      java.lang.Integer recoveredValue5 = com.spire.presentation.packages.sprbpca.spr_u2581__u2159_((java.lang.ref.WeakReference)(recoveredValue4));
      int recoveredValue6 = ((java.lang.Integer)(recoveredValue5)).intValue();
      return (int)(recoveredValue6);
   }

   public static BigInteger spr_u257E__u2159_/* $VF was: spr╾⅙ */() {
      synchronized (spr_u2031_) {
         return spr_u201D_;
      }
   }

   public static int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      synchronized (spr_u2031_) {
         if (spr_u2595__u2158_/* $VF was: spr▕⅘ */()) {
            spr_u252F__u2158_/* $VF was: spr┯⅘ */();
         }

         return spr_u2020_.size();
      }
   }

   public static void spr_u2584__u2159_/* $VF was: spr▄⅙ */(Integer integer) {
      synchronized (spr_u2031_) {
         spr_u2020_.remove(integer);
      }
   }

   public static Object spr_u2534_/* $VF was: spr┴ */(int i) {
      synchronized (spr_u2031_) {
         WeakReference weakreference;
         if ((weakreference = spr_u2020_.get(i)) == null) {
            return null;
         }

         Object object;
         if ((object = weakreference.get()) == null) {
            spr_u2020_.remove(i);
         }

         return object;
      }
   }

   private static boolean spr_u2595__u2158_() {
      java.util.HashMap recoveredValue0 = com.spire.presentation.packages.sprbpca.spr_u2020_;
      int recoveredValue1 = ((java.util.HashMap)(recoveredValue0)).size();
      if (recoveredValue1 <= 100) {
         return ((0 & 1) != 0);
      } else {
         long recoveredValue2 = java.lang.System.currentTimeMillis();
         long recoveredValue3 = com.spire.presentation.packages.sprbpca.spr_u203C_;
         long recoveredValue4 = (recoveredValue2 - recoveredValue3);
         int recoveredValue5 = (recoveredValue4 > 100L ? 1 : recoveredValue4 == 100L ? 0 : -1);
         if (recoveredValue5 <= 0) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }

   private static void spr_u252F__u2158_() {
      java.util.ArrayList recoveredValue1 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue2 = recoveredValue1;
      java.util.HashMap recoveredValue3 = com.spire.presentation.packages.sprbpca.spr_u2020_;
      java.util.Set recoveredValue4 = ((java.util.HashMap)(recoveredValue3)).entrySet();
      java.util.Iterator recoveredValue5 = ((java.util.Set)(recoveredValue4)).iterator();
      java.util.Iterator recoveredValue6 = recoveredValue5;
      looprecoveredValue7: while (true) {
         boolean recoveredValue8 = ((java.util.Iterator)(recoveredValue6)).hasNext();
         if ((recoveredValue8 ? 1 : 0) == 0) {
            java.util.Iterator recoveredValue9 = ((java.util.ArrayList)(recoveredValue2)).iterator();
            java.util.Iterator recoveredValue10 = recoveredValue9;
            java.util.Iterator recoveredValue11 = (java.util.Iterator)(recoveredValue9);
            looprecoveredValue12: while (true) {
               boolean recoveredValue13 = ((java.util.Iterator)(recoveredValue11)).hasNext();
               if ((recoveredValue13 ? 1 : 0) == 0) {
                  long recoveredValue14 = java.lang.System.currentTimeMillis();
                  com.spire.presentation.packages.sprbpca.spr_u203C_ = recoveredValue14;
                  return;
               } else {
                  java.lang.Object recoveredValue15 = ((java.util.Iterator)(recoveredValue10)).next();
                  java.lang.Integer recoveredValue16 = (java.lang.Integer)(recoveredValue15);
                  java.lang.Integer recoveredValue17 = recoveredValue16;
                  java.util.HashMap recoveredValue18 = com.spire.presentation.packages.sprbpca.spr_u2020_;
                  java.lang.Object recoveredValue19 = ((java.util.HashMap)(recoveredValue18)).remove((java.lang.Object)(recoveredValue17));
                  java.util.Iterator recoveredValue20 = (java.util.Iterator)(recoveredValue10);
                  recoveredValue11 = recoveredValue20;
                  continue looprecoveredValue12;
               }
            }
         } else {
            java.lang.Object recoveredValue21 = ((java.util.Iterator)(recoveredValue6)).next();
            java.util.Map.Entry recoveredValue22 = (java.util.Map.Entry)(recoveredValue21);
            java.util.Map.Entry recoveredValue23 = recoveredValue22;
            java.lang.Object recoveredValue24 = ((java.util.Map.Entry)(recoveredValue22)).getValue();
            java.lang.ref.WeakReference recoveredValue25 = (java.lang.ref.WeakReference)(recoveredValue24);
            java.lang.Object recoveredValue26 = ((java.lang.ref.WeakReference)(recoveredValue25)).get();
            if (recoveredValue26 != null) {
               continue looprecoveredValue7;
            } else {
               java.lang.Object recoveredValue27 = ((java.util.Map.Entry)(recoveredValue23)).getKey();
               boolean recoveredValue28 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue27));
               continue looprecoveredValue7;
            }
         }
      }
   }


   public sprbpca() {
      super();
      return;
   }

   private static java.lang.Integer spr_u2581__u2159_(java.lang.ref.WeakReference<java.lang.Object> arg0) {
      java.lang.Object recoveredValue0 = com.spire.presentation.packages.sprbpca.spr_u2031_;
      java.lang.Object recoveredValue1 = recoveredValue0;
      java.lang.Integer recoveredValue19;
      java.lang.Integer recoveredValue20;
      monitorExitrecoveredValue2: {
synchronized ((java.lang.Object)(recoveredValue0)) {
      boolean recoveredValue3 = com.spire.presentation.packages.sprbpca.spr_u2595__u2158_();
      joinrecoveredValue4: {
if ((recoveredValue3 ? 1 : 0) == 0) {
         
         break joinrecoveredValue4;
      } else {
         com.spire.presentation.packages.sprbpca.spr_u252F__u2158_();
         
         break joinrecoveredValue4;
      }
      }
      looprecoveredValue7: while (true) {
         int recoveredValue8 = com.spire.presentation.packages.sprbpca.spr_u2447_();
         java.lang.Integer recoveredValue9 = java.lang.Integer.valueOf((int)(recoveredValue8));
         java.lang.Integer recoveredValue10 = recoveredValue9;
         java.util.HashMap recoveredValue11 = com.spire.presentation.packages.sprbpca.spr_u2020_;
         boolean recoveredValue12 = ((java.util.HashMap)(recoveredValue11)).containsKey((java.lang.Object)(recoveredValue10));
         if ((recoveredValue12 ? 1 : 0) != 0) {
            continue looprecoveredValue7;
         } else {
            java.util.HashMap recoveredValue13 = com.spire.presentation.packages.sprbpca.spr_u2020_;
            java.lang.Object recoveredValue14 = ((java.util.HashMap)(recoveredValue13)).put((java.lang.Object)(recoveredValue10), (java.lang.Object)(arg0));
            java.math.BigInteger recoveredValue15 = com.spire.presentation.packages.sprbpca.spr_u201D_;
            java.math.BigInteger recoveredValue16 = java.math.BigInteger.ONE;
            java.math.BigInteger recoveredValue17 = ((java.math.BigInteger)(recoveredValue15)).add((java.math.BigInteger)(recoveredValue16));
            com.spire.presentation.packages.sprbpca.spr_u201D_ = recoveredValue17;
            recoveredValue19 = (java.lang.Integer)(recoveredValue10);
recoveredValue20 = (java.lang.Integer)(recoveredValue10);
            break monitorExitrecoveredValue2;
         }
      }

      }
      }
      return (java.lang.Integer)(recoveredValue20);
   }

   private static int spr_u2447_() {
      int recoveredValue0 = com.spire.presentation.packages.sprbpca.spr_u2026_;
      if (recoveredValue0 != 2147483647) {
         int recoveredValue1 = com.spire.presentation.packages.sprbpca.spr_u2026_;
         int recoveredValue2 = (recoveredValue1 + 1);
         com.spire.presentation.packages.sprbpca.spr_u2026_ = recoveredValue2;
         int recoveredValue3 = com.spire.presentation.packages.sprbpca.spr_u2026_;
         return (int)(recoveredValue3);
      } else {
         com.spire.presentation.packages.sprbpca.spr_u2026_ = 0;
         int recoveredValue4 = com.spire.presentation.packages.sprbpca.spr_u2026_;
         return (int)(recoveredValue4);
      }
   }
}
