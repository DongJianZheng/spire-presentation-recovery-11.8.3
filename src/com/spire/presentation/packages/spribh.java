package com.spire.presentation.packages;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class spribh extends sprqqe {
   private final List<sprbvg> spr_u2031_;

   public static com.spire.presentation.packages.spribh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.spribh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.spribh)(null);
         } else {
            com.spire.presentation.packages.spribh recoveredValue3 = new com.spire.presentation.packages.spribh((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.spribh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.spribh recoveredValue4 = (com.spire.presentation.packages.spribh)(arg0);
         return (com.spire.presentation.packages.spribh)(recoveredValue4);
      }
   }

   public List<sprbvg> spr_u215E__u232D_/* $VF was: spr⅞⌭ */() {
      return this.spr_u2031_;
   }

   public static sprnug spr_u244A__u232C_/* $VF was: spr⑊⌬ */() {
      return new sprnug();
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm();
      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u2031_.iterator();

      while (iterator1.hasNext()) {
         sprbvg sprbvg = (sprbvg)iterator.next();
         iterator1 = iterator;
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprbvg.spr_u201C_/* $VF was: spr“ */());
      }

      return new sprcen(sprrvm);
   }

   


   private spribh(com.spire.presentation.packages.sprszm arg0) {
      super();
      java.util.ArrayList recoveredValue1 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue2 = recoveredValue1;
      java.util.Iterator recoveredValue3 = ((com.spire.presentation.packages.sprszm)(arg0)).iterator();
      java.util.Iterator recoveredValue4 = recoveredValue3;
      java.util.Iterator recoveredValue5 = (java.util.Iterator)(recoveredValue3);
      looprecoveredValue6: while (true) {
         boolean recoveredValue7 = ((java.util.Iterator)(recoveredValue5)).hasNext();
         if ((recoveredValue7 ? 1 : 0) == 0) {
            java.util.List recoveredValue8 = java.util.Collections.unmodifiableList((java.util.List)(recoveredValue2));
            this.spr_u2031_ = (java.util.List<com.spire.presentation.packages.sprbvg>)(recoveredValue8);
            return;
         } else {
            java.lang.Object recoveredValue9 = ((java.util.Iterator)(recoveredValue4)).next();
            com.spire.presentation.packages.sprbvg recoveredValue10 = com.spire.presentation.packages.sprbvg.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
            boolean recoveredValue11 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue10));
            java.util.Iterator recoveredValue12 = (java.util.Iterator)(recoveredValue4);
            recoveredValue5 = recoveredValue12;
            continue looprecoveredValue6;
         }
      }
   }

   public spribh(java.util.List<com.spire.presentation.packages.sprbvg> arg0) {
      super();
      java.util.List recoveredValue0 = java.util.Collections.unmodifiableList((java.util.List)(arg0));
      this.spr_u2031_ = (java.util.List<com.spire.presentation.packages.sprbvg>)(recoveredValue0);
      return;
   }
}
