package com.spire.presentation.packages;

import java.util.Collections;
import java.util.List;

public class sprlwg extends sprqqe {
   private final List<sproug> spr_u2031_;

   

   public static com.spire.presentation.packages.sprlwg spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprlwg);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprlwg)(null);
         } else {
            com.spire.presentation.packages.sprlwg recoveredValue3 = new com.spire.presentation.packages.sprlwg((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprlwg)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprlwg recoveredValue4 = (com.spire.presentation.packages.sprlwg)(arg0);
         return (com.spire.presentation.packages.sprlwg)(recoveredValue4);
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm();

      int i;
      for (int j = i = 0; j != this.spr_u2031_.size(); j = i) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_.get(i++));
      }

      return new sprcen(sprrvm);
   }

   public List<sproug> spr_u232B__u232E_/* $VF was: spr⌫⌮ */() {
      return this.spr_u2031_;
   }


   private sprlwg(com.spire.presentation.packages.sprszm arg0) {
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
            this.spr_u2031_ = (java.util.List<com.spire.presentation.packages.sproug>)(recoveredValue8);
            return;
         } else {
            java.lang.Object recoveredValue9 = ((java.util.Iterator)(recoveredValue4)).next();
            com.spire.presentation.packages.sproug recoveredValue10 = com.spire.presentation.packages.sprfvg.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
            boolean recoveredValue11 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue10));
            java.util.Iterator recoveredValue12 = (java.util.Iterator)(recoveredValue4);
            recoveredValue5 = recoveredValue12;
            continue looprecoveredValue6;
         }
      }
   }

   public sprlwg(java.util.List<com.spire.presentation.packages.sproug> arg0) {
      super();
      java.util.List recoveredValue0 = java.util.Collections.unmodifiableList((java.util.List)(arg0));
      this.spr_u2031_ = (java.util.List<com.spire.presentation.packages.sproug>)(recoveredValue0);
      return;
   }
}
