package com.spire.presentation.packages;

import java.util.Collections;
import java.util.List;

public class sprkug extends sprqqe {
   private final List<sprjfh> spr_u2031_;

   public List<sprjfh> spr_u2533__u232D_/* $VF was: spr┳⌭ */() {
      return this.spr_u2031_;
   }

   public static sprzsg spr_u244A__u232C_/* $VF was: spr⑊⌬ */() {
      return new sprzsg();
   }

   

   public static com.spire.presentation.packages.sprkug spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprkug);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprkug)(null);
         } else {
            com.spire.presentation.packages.sprkug recoveredValue3 = new com.spire.presentation.packages.sprkug((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprkug)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprkug recoveredValue4 = (com.spire.presentation.packages.sprkug)(arg0);
         return (com.spire.presentation.packages.sprkug)(recoveredValue4);
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      List<? extends sprco> list = this.spr_u2031_;
      sprco[] asprco = new sprco[0];
      boolean flag = true;
      return new sprcen(list.toArray(asprco));
   }


   public sprkug(java.util.List<com.spire.presentation.packages.sprjfh> arg0) {
      super();
      java.util.List recoveredValue0 = java.util.Collections.unmodifiableList((java.util.List)(arg0));
      this.spr_u2031_ = (java.util.List<com.spire.presentation.packages.sprjfh>)(recoveredValue0);
      return;
   }

   private sprkug(com.spire.presentation.packages.sprszm arg0) {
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
            this.spr_u2031_ = (java.util.List<com.spire.presentation.packages.sprjfh>)(recoveredValue8);
            return;
         } else {
            java.lang.Object recoveredValue9 = ((java.util.Iterator)(recoveredValue4)).next();
            com.spire.presentation.packages.sprjfh recoveredValue10 = com.spire.presentation.packages.sprjfh.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
            boolean recoveredValue11 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue10));
            java.util.Iterator recoveredValue12 = (java.util.Iterator)(recoveredValue4);
            recoveredValue5 = recoveredValue12;
            continue looprecoveredValue6;
         }
      }
   }
}
