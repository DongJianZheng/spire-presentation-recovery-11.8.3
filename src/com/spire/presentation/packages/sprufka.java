package com.spire.presentation.packages;

public class sprufka<TKey, TValue> implements sprdz<TKey> {
   private sprefka<TKey, TValue> spr_u2031_;

   @Override
   public TKey spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      return this.spr_u2031_.spr_u25A0__u2446__uFEFF__u2014_/* $VF was: spr■⑆﻿— */(i);
   }

   @Override
   public void spr_u2521__u00AC_(java.lang.Object[] bridgeArgument0, int arg1) {
      TKey[] arg0 = (TKey[]) bridgeArgument0;

      com.spire.presentation.packages.sprefka recoveredValue0 = ((com.spire.presentation.packages.sprufka)(this)).spr_u2031_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprefka)(recoveredValue0)).size();
      if (!(recoveredValue1 != 0)) {
         return;
      }
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue4 = new com.spire.presentation.packages.sprkyja((java.lang.String)(("array")));
         throw recoveredValue4;
      }
      if (!(arg1 >= 0)) {
         com.spire.presentation.packages.sprawja recoveredValue6 = new com.spire.presentation.packages.sprawja();
         throw recoveredValue6;
      }
      int recoveredValue7 = arg0.length;
      if (!(arg1 < recoveredValue7)) {
         com.spire.presentation.packages.sprawja recoveredValue11 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprqad.spr_u2156__u201C_((java.lang.String)(("\u0006V\u0015E\u001em\t@\u0002\\GM\u0014\u0004\u0000V\u0002E\u0013A\u0015\u0004\u0013L\u0006JGK\u0015\u0004\u0002U\u0012E\u000b\u0004\u0013KGE\u0015V\u0006]Ih\u0002J\u0000P\u000f"))))));
         throw recoveredValue11;
      }
      int recoveredValue12 = ((com.spire.presentation.packages.sprufka)(this)).size();
      int recoveredValue13 = arg0.length;
      int recoveredValue14 = (recoveredValue13 - arg1);
      if (!(recoveredValue12 <= recoveredValue14)) {
         com.spire.presentation.packages.sprawja recoveredValue18 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.spriqy.spr_u2156__u201C_((java.lang.String)(("'B\u001d\r\fC\u0006X\u000eEI^\u0019L\nHID\u0007\r\b_\u001bL\u0010\r\u000f_\u0006@IL\u001b_\bT C\rH\u0011\r\u001dBIH\u0007IIB\u000f\r\b_\u001bL\u0010"))))));
         throw recoveredValue18;
      }
      int recoveredValue19 = arg1;
      int recoveredValue20 = 0;
      int recoveredValue21 = (int)(recoveredValue19);
      int recoveredValue22 = (int)(recoveredValue20);
      int recoveredValue23 = (int)(0);
      looprecoveredValue24: while (true) {
         int recoveredValue25 = ((com.spire.presentation.packages.sprufka)(this)).size();
         if (recoveredValue23 >= recoveredValue25) {
            return;
         } else {
            com.spire.presentation.packages.sprefka recoveredValue26 = ((com.spire.presentation.packages.sprufka)(this)).spr_u2031_;
            int recoveredValue27 = recoveredValue21 + (1);
            java.lang.Object recoveredValue28 = ((com.spire.presentation.packages.sprefka)(recoveredValue26)).spr_u25A0__u2446__uFEFF__u2014_((int)(recoveredValue22));
            int recoveredValue29 = recoveredValue22 + (1);
            ((java.lang.Object[])(arg0))[recoveredValue21] = recoveredValue28;
            int recoveredValue30 = (int)(recoveredValue27);
            int recoveredValue31 = (int)(recoveredValue29);
            int recoveredValue32 = (int)(recoveredValue29);
            recoveredValue21 = recoveredValue30;
            recoveredValue22 = recoveredValue31;
            recoveredValue23 = recoveredValue32;
            continue looprecoveredValue24;
         }
      }
   }

   public Object spr_u2557__u2525_/* $VF was: spr╗┥ */() {
      return ((sprww)this.spr_u2031_).getSyncRoot();
   }

   @Override
   public void clear() {
      throw new sprmmia();
   }

   public boolean spr_u2555__u2525_/* $VF was: spr╕┥ */() {
      return ((sprww)this.spr_u2031_).isSynchronized();
   }

   @Override
   public boolean spr_u232B__u00A9_/* $VF was: spr⌫© */() {
      return true;
   }

   @Override
   public boolean spr_u251A__u00AC_(java.lang.Object bridgeArgument0) {
      TKey object = (TKey) bridgeArgument0;

      return this.spr_u2031_.spr_u2591__u251F_/* $VF was: spr░┟ */((TKey)object) > -1;
   }

   @Override
   public int size() {
      return this.spr_u2031_.size();
   }

   @Override
   public void spr_u2328__u00A9_/* $VF was: spr⌨© */(int i, TKey object) {
      throw new sprmmia();
   }

   public sprufka(sprefka<TKey, TValue> sprefka) {
      if (sprefka == null) {
         throw new sprkyja();
      }

      this.spr_u2031_ = sprefka;
   }

   @Override
   public boolean spr_u2527__u00AC_(java.lang.Object bridgeArgument0) {
      TKey object = (TKey) bridgeArgument0;

      throw new sprmmia();
   }

   @Override
   public void spr_u2500__u00AC_/* $VF was: spr─¬ */(int i, TKey object) {
      throw new sprmmia(sprqad.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006P\u0013A\nT\u0013\u0004\u0013KGI\b@\u000eB\u001e\u0004\u0006\u0004\fA\u001e"));
   }

   public void spr_u244A__u251E_/* $VF was: spr⑊┞ */(sprvvja sprvvja, int i) {
      sprefka.spr_u253D__u2447__uFEFF__u2014_/* $VF was: spr┽⑇﻿— */(this.spr_u2031_, sprvvja, i, 0);
   }

   @Override
   public sprmba<TKey> spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sprfwja<>(this.spr_u2031_);
   }

   @Override
   public void spr_u3028__u00AC_(java.lang.Object bridgeArgument0) {
      TKey object = (TKey) bridgeArgument0;

      throw new sprmmia();
   }

   @Override
   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      throw new sprmmia();
   }

   @Override
   public int spr_u2557__u00A9_/* $VF was: spr╗© */(TKey object) {
      return this.spr_u2031_.spr_u2591__u251F_/* $VF was: spr░┟ */((TKey)object);
   }
   @Override
   public sprtca<TKey> iterator() {
      return this.spr_u222D__u00AC_();
   }
}
