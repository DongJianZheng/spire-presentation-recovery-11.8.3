package com.spire.presentation.packages;

import java.util.Collections;
import java.util.List;

public class sprxdh extends sprqqe {
   private final List<sprjgh> spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      List<? extends sprco> list = this.spr_u2031_;
      sprco[] asprco = new sprco[0];
      boolean flag = true;
      return new sprcen(list.toArray(asprco));
   }

   public static com.spire.presentation.packages.sprxdh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprxdh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprxdh)(null);
         } else {
            com.spire.presentation.packages.sprxdh recoveredValue3 = new com.spire.presentation.packages.sprxdh((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprxdh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprxdh recoveredValue4 = (com.spire.presentation.packages.sprxdh)(arg0);
         return (com.spire.presentation.packages.sprxdh)(recoveredValue4);
      }
   }

   public static sprxhh spr_u244A__u232C_/* $VF was: spr⑊⌬ */() {
      return new sprxhh();
   }

   public List<sprjgh> spr_u2535__u232E_/* $VF was: spr┵⌮ */() {
      return this.spr_u2031_;
   }

   


   private sprxdh(com.spire.presentation.packages.sprszm arg0) {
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
            this.spr_u2031_ = (java.util.List<com.spire.presentation.packages.sprjgh>)(recoveredValue8);
            return;
         } else {
            java.lang.Object recoveredValue9 = ((java.util.Iterator)(recoveredValue4)).next();
            com.spire.presentation.packages.sprjgh recoveredValue10 = com.spire.presentation.packages.sprjgh.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
            boolean recoveredValue11 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue10));
            java.util.Iterator recoveredValue12 = (java.util.Iterator)(recoveredValue4);
            recoveredValue5 = recoveredValue12;
            continue looprecoveredValue6;
         }
      }
   }

   public sprxdh(java.util.List<com.spire.presentation.packages.sprjgh> arg0) {
      super();
      java.util.List recoveredValue0 = java.util.Collections.unmodifiableList((java.util.List)(arg0));
      this.spr_u2031_ = (java.util.List<com.spire.presentation.packages.sprjgh>)(recoveredValue0);
      return;
   }
}
