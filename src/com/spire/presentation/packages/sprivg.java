package com.spire.presentation.packages;

import java.util.Collections;
import java.util.List;

public class sprivg extends sprqqe {
   private final List<sprmch> spr_u2031_;

   public List<sprmch> spr_u2328__u232E_/* $VF was: spr⌨⌮ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return sprpch.spr_u2533__u232E_/* $VF was: spr┳⌮ */(this.spr_u2031_);
   }

   

   public static com.spire.presentation.packages.sprivg spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprivg);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprivg)(null);
         } else {
            com.spire.presentation.packages.sprivg recoveredValue3 = new com.spire.presentation.packages.sprivg((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprivg)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprivg recoveredValue4 = (com.spire.presentation.packages.sprivg)(arg0);
         return (com.spire.presentation.packages.sprivg)(recoveredValue4);
      }
   }


   private sprivg(com.spire.presentation.packages.sprszm arg0) {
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
            this.spr_u2031_ = (java.util.List<com.spire.presentation.packages.sprmch>)(recoveredValue8);
            return;
         } else {
            java.lang.Object recoveredValue9 = ((java.util.Iterator)(recoveredValue4)).next();
            com.spire.presentation.packages.sprmch recoveredValue10 = com.spire.presentation.packages.sprmch.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
            boolean recoveredValue11 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue10));
            java.util.Iterator recoveredValue12 = (java.util.Iterator)(recoveredValue4);
            recoveredValue5 = recoveredValue12;
            continue looprecoveredValue6;
         }
      }
   }

   public sprivg(java.util.List<com.spire.presentation.packages.sprmch> arg0) {
      super();
      java.util.List recoveredValue0 = java.util.Collections.unmodifiableList((java.util.List)(arg0));
      this.spr_u2031_ = (java.util.List<com.spire.presentation.packages.sprmch>)(recoveredValue0);
      return;
   }
}
