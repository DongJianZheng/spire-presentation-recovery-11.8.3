package com.spire.presentation.packages;

public class sprrog extends sprqqe {
   private final sprktm spr_u203C_;
   private final sprddm spr_u201D_;
   private final int spr_u2031_;

   public static com.spire.presentation.packages.sprrog spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprrog);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprrog)(null);
         } else {
            com.spire.presentation.packages.sprrog recoveredValue3 = new com.spire.presentation.packages.sprrog((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprrog)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprrog recoveredValue4 = (com.spire.presentation.packages.sprrog)(arg0);
         return (com.spire.presentation.packages.sprrog)(recoveredValue4);
      }
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm();
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(this.spr_u2031_));
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      return new sprcen(sprrvm);
   }

   public sprddm spr_u2579__uFEFF__u2014_/* $VF was: spr╹﻿— */() {
      return this.spr_u201D_;
   }

   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u2031_;
   }


   public sprrog(int arg0, com.spire.presentation.packages.sprddm arg1) {
      super();
      com.spire.presentation.packages.sprktm recoveredValue1 = new com.spire.presentation.packages.sprktm((long)(0L));
      this.spr_u203C_ = recoveredValue1;
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }

   private sprrog(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprktm recoveredValue1 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u203C_ = recoveredValue1;
      com.spire.presentation.packages.sprco recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprktm recoveredValue3 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      int recoveredValue4 = ((com.spire.presentation.packages.sprktm)(recoveredValue3)).spr_u2122__u232E_();
      this.spr_u2031_ = recoveredValue4;
      com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(2));
      com.spire.presentation.packages.sprddm recoveredValue6 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
      this.spr_u201D_ = recoveredValue6;
      return;
   }
}
