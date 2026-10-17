package com.spire.presentation.packages;

import java.util.Collections;
import java.util.List;

public class sprvkh extends sprqqe {
   private final List<sprqeh> spr_u2031_;

   public static sprhlh spr_u244A__u232C_/* $VF was: spr⑊⌬ */() {
      return new sprhlh();
   }

   public static com.spire.presentation.packages.sprvkh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprvkh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprvkh)(null);
         } else {
            com.spire.presentation.packages.sprvkh recoveredValue3 = new com.spire.presentation.packages.sprvkh((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprvkh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprvkh recoveredValue4 = (com.spire.presentation.packages.sprvkh)(arg0);
         return (com.spire.presentation.packages.sprvkh)(recoveredValue4);
      }
   }

   

   public List<sprqeh> spr_u222C__u2339_/* $VF was: spr∬⌹ */() {
      return this.spr_u2031_;
   }

   @Override
   public com.spire.presentation.packages.sprxgf spr_u201C_() {
      com.spire.presentation.packages.sprcen recoveredValue5 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprco[])(((com.spire.presentation.packages.sprco[])((((java.util.List)((this.spr_u2031_))).toArray((java.lang.Object[])((new com.spire.presentation.packages.sprco[0]))))))));
      return (com.spire.presentation.packages.sprxgf)(recoveredValue5);
   }


   private sprvkh(com.spire.presentation.packages.sprszm arg0) {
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
            this.spr_u2031_ = (java.util.List<com.spire.presentation.packages.sprqeh>)(recoveredValue8);
            return;
         } else {
            java.lang.Object recoveredValue9 = ((java.util.Iterator)(recoveredValue4)).next();
            com.spire.presentation.packages.sprqeh recoveredValue10 = com.spire.presentation.packages.sprqeh.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
            boolean recoveredValue11 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue10));
            java.util.Iterator recoveredValue12 = (java.util.Iterator)(recoveredValue4);
            recoveredValue5 = recoveredValue12;
            continue looprecoveredValue6;
         }
      }
   }

   public sprvkh(java.util.List<com.spire.presentation.packages.sprqeh> arg0) {
      super();
      java.util.List recoveredValue0 = java.util.Collections.unmodifiableList((java.util.List)(arg0));
      this.spr_u2031_ = (java.util.List<com.spire.presentation.packages.sprqeh>)(recoveredValue0);
      return;
   }
}
