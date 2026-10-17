package com.spire.presentation.packages;

import java.util.Iterator;

public class sprapda extends sprfjda {
   @Override
   public void spr_u2532__u215D_/* $VF was: spr┲⅝ */() {
      this.spr_u2542__u215D_/* $VF was: spr╂⅝ */();
   }

   public sprapda(sprmqda sprmqda) {
      super(sprmqda, (byte)11);
   }

   @Override
   public void spr_u2542__u215D_/* $VF was: spr╂⅝ */() {
      sprhlda sprhlda = new sprhlda();
      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u00A7__u215E_/* $VF was: spr§⅞ */().spr_u233B__u2021_/* $VF was: spr⌻‡ */().iterator();

      while (iterator1.hasNext()) {
         spraxda spraxda = (spraxda)iterator.next();
         sprhlda.spr_u2551__u215D_/* $VF was: spr║⅝ */(spraxda.spr_u2556__u00A9_/* $VF was: spr╖© */().length);
         iterator1 = iterator;
         sprhlda.spr_u25A1__u00A9_/* $VF was: spr□© */(spraxda.spr_u2556__u00A9_/* $VF was: spr╖© */());
      }

      this.spr_u2551__u215D_/* $VF was: spr║⅝ */(sprpkja.spr_u215F__u233E__uFEFF__u2014_/* $VF was: spr⅟⌾﻿— */(sprhlda.spr_u2031__u2013_/* $VF was: spr‱– */()));
      this.spr_u25A1__u00A9_/* $VF was: spr□© */(sprhlda.spr_u2584__u222B_/* $VF was: spr▄∫ */());
      sprhlda.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }
}
