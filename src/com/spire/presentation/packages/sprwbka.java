package com.spire.presentation.packages;

import java.util.Iterator;

@sprrsa
public final class sprwbka<TKey, TValue> implements sprgy<TKey>, sprqq<TKey> {
   private sprqbka<TKey, TValue> spr_u2031_;

   public sprwbka(sprqbka<TKey, TValue> sprqbka) {
      this.spr_u2031_ = sprqbka;
   }

   @Override
   public void spr_u3028__u00AC_(java.lang.Object bridgeArgument0) {
      TKey object = (TKey) bridgeArgument0;

      throw new sprmmia();
   }

   @Override
   public boolean spr_u251A__u00AC_(java.lang.Object bridgeArgument0) {
      TKey object = (TKey) bridgeArgument0;

      return this.spr_u2031_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */((TKey)object);
   }

   @Override
   public void spr_u2521__u00AC_(java.lang.Object[] bridgeArgument0, int i) {
      TKey[] aobject = (TKey[]) bridgeArgument0;

      this.spr_u224C__u2447__uFEFF__u2014_/* $VF was: spr≌⑇﻿— */((TKey[])aobject, i);
   }

   public sproaka<TKey, TValue> spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sproaka<>(this.spr_u2031_);
   }

   public sprww spr_u222F__u2328__uFEFF__u2014_/* $VF was: spr∯⌨﻿— */() {
      return new sprdyja(this);
   }

   @Override
   public int size() {
      return this.spr_u2031_.size();
   }

   @sprtea
   public Object spr_u2504__u2447__uFEFF__u2014_/* $VF was: spr┄⑇﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean spr_u2527__u00AC_(java.lang.Object bridgeArgument0) {
      TKey object = (TKey) bridgeArgument0;

      throw new sprmmia();
   }

   public sproq spr_u2511__u2444__uFEFF__u2014_/* $VF was: spr┑⑄﻿— */() {
      return new sprpxja(this);
   }

   public void spr_u215C__u2505_/* $VF was: spr⅜┅ */(TKey[] aobject, int i) {
      this.spr_u224C__u2447__uFEFF__u2014_/* $VF was: spr≌⑇﻿— */((TKey[])aobject, i);
   }

   @Override
   public boolean spr_u232B__u00A9_/* $VF was: spr⌫© */() {
      return true;
   }

   @Override
   public void clear() {
      throw new sprmmia();
   }

   public void spr_u224C__u2447__uFEFF__u2014_(TKey[] arg0, int arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprwbka)(this)).size();
      if (recoveredValue0 != 0) {
         if (arg0 != null) {
            if (arg1 >= 0) {
               int recoveredValue1 = arg0.length;
               if (recoveredValue1 > arg1) {
                  int recoveredValue2 = arg0.length;
                  int recoveredValue3 = (recoveredValue2 - arg1);
                  int recoveredValue4 = ((com.spire.presentation.packages.sprwbka)(this)).size();
                  if (recoveredValue3 >= recoveredValue4) {
                     com.spire.presentation.packages.sprqbka recoveredValue5 = ((com.spire.presentation.packages.sprwbka)(this)).spr_u2031_;
                     com.spire.presentation.packages.sprxaka recoveredValue6 = com.spire.presentation.packages.sprqbka.spr_u2595__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprqbka)(recoveredValue5));
                     com.spire.presentation.packages.sproq recoveredValue7 = ((com.spire.presentation.packages.sprxaka)(recoveredValue6)).spr_u2511__u2444__uFEFF__u2014_();
                     java.util.Iterator recoveredValue8 = ((java.lang.Iterable)(recoveredValue7)).iterator();
                     java.util.Iterator recoveredValue9 = recoveredValue8;
                     int recoveredValue10 = (int)(arg1);
                     java.util.Iterator recoveredValue11 = (java.util.Iterator)(recoveredValue8);
                     looprecoveredValue12: while (true) {
                        boolean recoveredValue13 = ((java.util.Iterator)(recoveredValue11)).hasNext();
                        if ((recoveredValue13 ? 1 : 0) == 0) {
                           return;
                        } else {
                           java.lang.Object recoveredValue14 = ((java.util.Iterator)(recoveredValue9)).next();
                           com.spire.presentation.packages.sprmdka recoveredValue15 = (com.spire.presentation.packages.sprmdka)((java.lang.Object)(recoveredValue14));
                           com.spire.presentation.packages.sprmdka recoveredValue16 = recoveredValue15;
                           java.lang.Object recoveredValue17 = ((com.spire.presentation.packages.sprmdka)(recoveredValue16)).spr_u201D_;
                           int recoveredValue18 = recoveredValue10 + (1);
                           ((java.lang.Object[])(arg0))[recoveredValue10] = recoveredValue17;
                           int recoveredValue19 = (int)(recoveredValue18);
                           java.util.Iterator recoveredValue20 = (java.util.Iterator)(recoveredValue9);
                           recoveredValue10 = recoveredValue19;
                           recoveredValue11 = recoveredValue20;
                           continue looprecoveredValue12;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprquha recoveredValue22 = new com.spire.presentation.packages.sprquha();
                     throw recoveredValue22;
                  }
               } else {
                  com.spire.presentation.packages.sprquha recoveredValue24 = new com.spire.presentation.packages.sprquha();
                  throw recoveredValue24;
               }
            } else {
               com.spire.presentation.packages.sprawja recoveredValue26 = new com.spire.presentation.packages.sprawja();
               throw recoveredValue26;
            }
         } else {
            com.spire.presentation.packages.sprkyja recoveredValue28 = new com.spire.presentation.packages.sprkyja();
            throw recoveredValue28;
         }
      } else {
         return;
      }
   }
   @Override
   public sprtca<TKey> iterator() {
      return this.spr_u222D__u00AC_();
   }

   public static sprqbka spr_u2585__u2447__uFEFF__u2014_(sprwbka arg0) {
      return arg0.spr_u2031_;
   }
}

