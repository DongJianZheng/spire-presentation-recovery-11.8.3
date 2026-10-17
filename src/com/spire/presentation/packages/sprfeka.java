package com.spire.presentation.packages;

public class sprfeka<TKey, TValue> implements sprdz<TValue> {
   private sprefka<TKey, TValue> spr_u2031_;

   @Override
   public boolean spr_u2527__u00AC_(java.lang.Object bridgeArgument0) {
      TValue object = (TValue) bridgeArgument0;

      throw new sprmmia();
   }

   public void spr_u244A__u251E_/* $VF was: spr⑊┞ */(sprvvja sprvvja, int i) {
      sprefka.spr_u253D__u2447__uFEFF__u2014_/* $VF was: spr┽⑇﻿— */(this.spr_u2031_, sprvvja, i, 1);
   }

   @Override
   public void spr_u2328__u00A9_/* $VF was: spr⌨© */(int i, TValue object) {
      throw new sprmmia();
   }

   @Override
   public int size() {
      return this.spr_u2031_.size();
   }

   @Override
   public int spr_u2557__u00A9_/* $VF was: spr╗© */(TValue object) {
      return this.spr_u2031_.spr_u3020__u2526_/* $VF was: spr〠┦ */((TValue)object);
   }

   public Object spr_u2557__u2525_/* $VF was: spr╗┥ */() {
      return ((sprww)this.spr_u2031_).getSyncRoot();
   }

   @Override
   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      throw new sprmmia();
   }

   @Override
   public boolean spr_u251A__u00AC_(java.lang.Object bridgeArgument0) {
      TValue object = (TValue) bridgeArgument0;

      return this.spr_u2031_.spr_u3020__u2526_/* $VF was: spr〠┦ */((TValue)object) > -1;
   }

   @Override
   public void clear() {
      throw new sprmmia();
   }

   @Override
   public TValue spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      return this.spr_u2031_.spr_u244A__u2447__uFEFF__u2014_/* $VF was: spr⑊⑇﻿— */(i);
   }

   @Override
   public boolean spr_u232B__u00A9_/* $VF was: spr⌫© */() {
      return true;
   }

   @Override
   public void spr_u2500__u00AC_/* $VF was: spr─¬ */(int i, TValue object) {
      throw new sprmmia(sprqpp.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u0016 \u00079\u0012 B \rt\u000f;\u0006=\u0004-B5B?\u0007-"));
   }

   @Override
   public void spr_u2521__u00AC_(java.lang.Object[] bridgeArgument0, int arg1) {
      TValue[] arg0 = (TValue[]) bridgeArgument0;

      com.spire.presentation.packages.sprefka recoveredValue0 = ((com.spire.presentation.packages.sprfeka)(this)).spr_u2031_;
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
         com.spire.presentation.packages.sprawja recoveredValue11 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprweaa.spr_u2156__u201C_((java.lang.String)(("WwDdOLXaS}\u0016lE%QwSdB`D%BmWk\u0016jD%StCdZ%Bj\u0016dDwW|\u0018ISkQq^"))))));
         throw recoveredValue11;
      }
      int recoveredValue12 = ((com.spire.presentation.packages.sprfeka)(this)).size();
      int recoveredValue13 = arg0.length;
      int recoveredValue14 = (recoveredValue13 - arg1);
      if (!(recoveredValue12 <= recoveredValue14)) {
         com.spire.presentation.packages.sprawja recoveredValue18 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprqpp.spr_u2156__u201C_((java.lang.String)(("\u001a\r B1\f;\u00173\nt\u0011$\u00037\u0007t\u000b:B5\u0010&\u0003-B2\u0010;\u000ft\u0003&\u00105\u001b\u001d\f0\u0007,B \rt\u0007:\u0006t\r2B5\u0010&\u0003-"))))));
         throw recoveredValue18;
      }
      int recoveredValue19 = arg1;
      int recoveredValue20 = 0;
      int recoveredValue21 = (int)(recoveredValue19);
      int recoveredValue22 = (int)(recoveredValue20);
      int recoveredValue23 = (int)(0);
      looprecoveredValue24: while (true) {
         int recoveredValue25 = ((com.spire.presentation.packages.sprfeka)(this)).size();
         if (recoveredValue23 >= recoveredValue25) {
            return;
         } else {
            com.spire.presentation.packages.sprefka recoveredValue26 = ((com.spire.presentation.packages.sprfeka)(this)).spr_u2031_;
            int recoveredValue27 = recoveredValue21 + (1);
            java.lang.Object recoveredValue28 = ((com.spire.presentation.packages.sprefka)(recoveredValue26)).spr_u244A__u2447__uFEFF__u2014_((int)(recoveredValue22));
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

   public sprfeka(sprefka<TKey, TValue> sprefka) {
      if (sprefka == null) {
         throw new sprkyja();
      }

      this.spr_u2031_ = sprefka;
   }

   public boolean spr_u2555__u2525_/* $VF was: spr╕┥ */() {
      return ((sprww)this.spr_u2031_).isSynchronized();
   }

   @Override
   public void spr_u3028__u00AC_(java.lang.Object bridgeArgument0) {
      TValue object = (TValue) bridgeArgument0;

      throw new sprmmia();
   }

   @Override
   public sprmba<TValue> spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new spredka<>(this.spr_u2031_);
   }
   @Override
   public sprtca<TValue> iterator() {
      return this.spr_u222D__u00AC_();
   }
}
