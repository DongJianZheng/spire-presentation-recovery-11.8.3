package com.spire.presentation.packages;

import java.util.Collections;
import java.util.List;

public class sprzhh extends sprqqe {
   private final List<sprmhh> spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return sprpch.spr_u2533__u232E_/* $VF was: spr┳⌮ */(this.spr_u2031_);
   }

   

   public static com.spire.presentation.packages.sprzhh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprzhh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprzhh)(null);
         } else {
            com.spire.presentation.packages.sprzhh recoveredValue3 = new com.spire.presentation.packages.sprzhh((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprzhh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprzhh recoveredValue4 = (com.spire.presentation.packages.sprzhh)(arg0);
         return (com.spire.presentation.packages.sprzhh)(recoveredValue4);
      }
   }

   public static sprehh spr_u244A__u232C_/* $VF was: spr⑊⌬ */() {
      return new sprehh();
   }

   public List<sprmhh> spr_u233B__u2021_/* $VF was: spr⌻‡ */() {
      return this.spr_u2031_;
   }


   public sprzhh(java.util.List<com.spire.presentation.packages.sprmhh> arg0) {
      super();
      java.util.List recoveredValue0 = java.util.Collections.unmodifiableList((java.util.List)(arg0));
      this.spr_u2031_ = (java.util.List<com.spire.presentation.packages.sprmhh>)(recoveredValue0);
      return;
   }

   private sprzhh(com.spire.presentation.packages.sprszm arg0) {
      super();
      java.util.Iterator recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).iterator();
      java.util.Iterator recoveredValue1 = recoveredValue0;
      java.util.ArrayList recoveredValue3 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue4 = recoveredValue3;
      java.util.Iterator recoveredValue5 = (java.util.Iterator)(recoveredValue1);
      looprecoveredValue6: while (true) {
         boolean recoveredValue7 = ((java.util.Iterator)(recoveredValue5)).hasNext();
         if ((recoveredValue7 ? 1 : 0) == 0) {
            java.util.List recoveredValue8 = java.util.Collections.unmodifiableList((java.util.List)(recoveredValue4));
            this.spr_u2031_ = (java.util.List<com.spire.presentation.packages.sprmhh>)(recoveredValue8);
            return;
         } else {
            java.lang.Object recoveredValue9 = ((java.util.Iterator)(recoveredValue1)).next();
            com.spire.presentation.packages.sprmhh recoveredValue10 = com.spire.presentation.packages.sprmhh.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
            boolean recoveredValue11 = ((java.util.List)(recoveredValue4)).add((java.lang.Object)(recoveredValue10));
            java.util.Iterator recoveredValue12 = (java.util.Iterator)(recoveredValue1);
            recoveredValue5 = recoveredValue12;
            continue looprecoveredValue6;
         }
      }
   }
}
