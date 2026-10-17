package com.spire.presentation.packages;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

public final class sprrsf implements Serializable {
   private static final long spr_u203C_ = -3464451825208522308L;
   private final Map<Integer, sprqsf> spr_u201D_ ;
   private transient long spr_u2031_;

   public void spr_u2514__u222F_/* $VF was: spr└∯ */(sprvjf sprvjf, long i, byte[] abyte, byte[] abyte1) {
      sprlpf sprlpf;
      int j = (sprlpf = sprvjf.spr_u2519__u222F_/* $VF was: spr┙∯ */()).spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      long k = sprvof.spr_u3004__u222E_/* $VF was: spr〄∮ */(i, j);
      int l = sprvof.spr_u251D__u222F_/* $VF was: spr┝∯ */(i, j);
      sprrqf sprrqf = (sprrqf)new sprtsf().spr_u251C__u222F_/* $VF was: spr├∯ */(k).spr_u2449__u222F_/* $VF was: spr⑉∯ */(l).spr_u2535__u2013_/* $VF was: spr┵– */();
      if (l < (1 << j) - 1) {
         if (this.spr_u2534_/* $VF was: spr┴ */(0) == null || l == 0) {
            boolean flag = false;
            this.spr_u2583__u222F_/* $VF was: spr▃∯ */(0, new sprqsf(sprlpf, abyte, abyte1, sprrqf));
         }

         this.spr_u2527__u222F_/* $VF was: spr┧∯ */(0, abyte, abyte1, sprrqf);
      }

      int i1;
      for (int j1 = i1 = 1; j1 < sprvjf.spr_u322E__u20DE__uFEFF__u2014_/* $VF was: spr㈮⃞﻿— */(); j1 = ++i1) {
         l = sprvof.spr_u251D__u222F_/* $VF was: spr┝∯ */(k, j);
         k = sprvof.spr_u3004__u222E_/* $VF was: spr〄∮ */(k, j);
         sprrqf = (sprrqf)new sprtsf().spr_u2103__u222E_/* $VF was: spr℃∮ */(i1).spr_u251C__u222F_/* $VF was: spr├∯ */(k).spr_u2449__u222F_/* $VF was: spr⑉∯ */(l).spr_u2535__u2013_/* $VF was: spr┵– */();
         if (this.spr_u201D_.get(i1) == null || sprvof.spr_u2243__u222F_/* $VF was: spr≃∯ */(i, j, i1)) {
            this.spr_u201D_.put(i1, new sprqsf(sprlpf, abyte, abyte1, sprrqf));
         }

         if (l < (1 << j) - 1 && sprvof.spr_u258A__u222F_/* $VF was: spr▊∯ */(i, j, i1)) {
            this.spr_u2527__u222F_/* $VF was: spr┧∯ */(i1, abyte, abyte1, sprrqf);
         }
      }
   }

   

   

   public long spr_u2109__u222E_/* $VF was: spr℉∮ */() {
      return this.spr_u2031_;
   }

   public void spr_u2583__u222F_/* $VF was: spr▃∯ */(int i, sprqsf sprqsf) {
      this.spr_u201D_.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(i), sprqsf);
   }

   

   public sprqsf spr_u2527__u222F_/* $VF was: spr┧∯ */(int i, byte[] abyte, byte[] abyte1, sprrqf sprrqf) {
      return this.spr_u201D_
         .put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(i), this.spr_u201D_.get(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(i)).spr_u2019__u222F_/* $VF was: spr’∯ */(abyte, abyte1, sprrqf));
   }

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      return this.spr_u201D_.isEmpty();
   }

   public sprrsf spr_u25CF__u222E_/* $VF was: spr●∮ */(sprlem sprlem) {
      sprrsf sprrsf = new sprrsf(this.spr_u2031_);

      Iterator iterator;
      for (Iterator iterator1 = iterator = this.spr_u201D_.keySet().iterator(); iterator1.hasNext(); iterator1 = iterator) {
         Integer integer = (Integer)iterator.next();
         sprrsf.spr_u201D_.put(integer, this.spr_u201D_.get(integer).spr_u25CF__u222E_/* $VF was: spr●∮ */(sprlem));
      }

      return sprrsf;
   }

   public sprqsf spr_u2534_/* $VF was: spr┴ */(int i) {
      return this.spr_u201D_.get(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(i));
   }


   public sprrsf(com.spire.presentation.packages.sprvjf arg0, long arg1, byte[] arg2, byte[] arg3) {
      super();
      java.util.TreeMap recoveredValue1 = new java.util.TreeMap();
      this.spr_u201D_ = (java.util.Map<java.lang.Integer, com.spire.presentation.packages.sprqsf>)(recoveredValue1);
      int recoveredValue2 = ((com.spire.presentation.packages.sprvjf)(arg0)).spr_u2525__uFEFF__u2014_();
      long recoveredValue3 = (1L << recoveredValue2);
      long recoveredValue4 = (recoveredValue3 - 1L);
      this.spr_u2031_ = recoveredValue4;
      long recoveredValue5 = 0L;
      long recoveredValue6 = (long)(recoveredValue5);
      long recoveredValue7 = (long)(0L);
      looprecoveredValue8: while (true) {
         int recoveredValue9 = (recoveredValue7 > arg1 ? 1 : recoveredValue7 == arg1 ? 0 : -1);
         if (recoveredValue9 >= 0) {
            return;
         } else {
            ((com.spire.presentation.packages.sprrsf)(this)).spr_u2514__u222F_((com.spire.presentation.packages.sprvjf)(arg0), (long)(recoveredValue6), (byte[])(arg2), (byte[])(arg3));
            long recoveredValue10 = (recoveredValue6 + 1L);
            long recoveredValue11 = recoveredValue10;
            long recoveredValue12 = (long)(recoveredValue11);
            long recoveredValue13 = (long)(recoveredValue10);
            recoveredValue6 = recoveredValue12;
            recoveredValue7 = recoveredValue13;
            continue looprecoveredValue8;
         }
      }
   }

   public sprrsf(long arg0) {
      super();
      java.util.TreeMap recoveredValue1 = new java.util.TreeMap();
      this.spr_u201D_ = (java.util.Map<java.lang.Integer, com.spire.presentation.packages.sprqsf>)(recoveredValue1);
      this.spr_u2031_ = arg0;
      return;
   }

   public sprrsf(com.spire.presentation.packages.sprrsf arg0, long arg1) {
      super();
      java.util.TreeMap recoveredValue1 = new java.util.TreeMap();
      this.spr_u201D_ = (java.util.Map<java.lang.Integer, com.spire.presentation.packages.sprqsf>)(recoveredValue1);
      java.util.Map recoveredValue2 = ((com.spire.presentation.packages.sprrsf)(arg0)).spr_u201D_;
      java.util.Set recoveredValue3 = ((java.util.Map)(recoveredValue2)).keySet();
      java.util.Iterator recoveredValue4 = ((java.util.Set)(recoveredValue3)).iterator();
      java.util.Iterator recoveredValue5 = recoveredValue4;
      java.util.Iterator recoveredValue6 = (java.util.Iterator)(recoveredValue4);
      looprecoveredValue7: while (true) {
         boolean recoveredValue8 = ((java.util.Iterator)(recoveredValue6)).hasNext();
         if ((recoveredValue8 ? 1 : 0) == 0) {
            this.spr_u2031_ = arg1;
            return;
         } else {
            java.lang.Object recoveredValue9 = ((java.util.Iterator)(recoveredValue5)).next();
            java.lang.Integer recoveredValue10 = (java.lang.Integer)((java.lang.Object)(recoveredValue9));
            java.lang.Integer recoveredValue11 = recoveredValue10;
            java.util.Map recoveredValue12 = ((com.spire.presentation.packages.sprrsf)(this)).spr_u201D_;
            com.spire.presentation.packages.sprqsf recoveredValue17 = new com.spire.presentation.packages.sprqsf((com.spire.presentation.packages.sprqsf)(((com.spire.presentation.packages.sprqsf)((java.lang.Object)((((java.util.Map)((((com.spire.presentation.packages.sprrsf)(arg0)).spr_u201D_))).get((java.lang.Object)(recoveredValue11))))))));
            java.lang.Object recoveredValue18 = ((java.util.Map)(recoveredValue12)).put((java.lang.Object)(recoveredValue11), (java.lang.Object)(recoveredValue17));
            java.util.Iterator recoveredValue19 = (java.util.Iterator)(recoveredValue5);
            recoveredValue6 = recoveredValue19;
            continue looprecoveredValue7;
         }
      }
   }
}
