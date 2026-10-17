package com.spire.presentation.packages;

import java.util.Comparator;

@sprrsa
public class sprtdka<TKey> implements sprmta<TKey> {
   public Comparator<TKey> spr_u201D_;
   public static sprtdka spr_u2031_ = new sprtdka(sprqtq.spr_u2592__u2534_/* $VF was: spr▒┴ */());

   public static sprtdka spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(Comparator comparator) {
      return comparator != null && comparator != sprqtq.spr_u2592__u2534_/* $VF was: spr▒┴ */() ? new sprtdka(comparator) : spr_u2031_;
   }

   @Override
   public int spr_u2530__u201C_(TKey arg0, com.spire.presentation.packages.spryfka arg1) {
      java.util.Comparator recoveredValue0 = ((com.spire.presentation.packages.sprtdka)(this)).spr_u201D_;
      com.spire.presentation.packages.sprmdka recoveredValue1 = (com.spire.presentation.packages.sprmdka)(arg1);
      java.lang.Object recoveredValue2 = ((com.spire.presentation.packages.sprmdka)(recoveredValue1)).spr_u201D_;
      int recoveredValue3 = ((java.util.Comparator)(recoveredValue0)).compare((java.lang.Object)(arg0), (java.lang.Object)(recoveredValue2));
      return (int)(recoveredValue3);
   }

   @Override
   public spryfka spr_u258F__u201C_/* $VF was: spr▏“ */(TKey object) {
      return new sprmdka<>(object);
   }

   private sprtdka(java.util.Comparator arg0) {
      super();
      this.spr_u201D_ = arg0;
   }
}
