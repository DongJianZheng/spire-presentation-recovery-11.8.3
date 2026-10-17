package com.spire.presentation.packages;

public class spruom extends sprqqe implements sprdl {
   private sprlem spr_u2527__uFEFF__u2014_;
   private sprco spr_u201D_;
   private boolean spr_u2031_ ;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm;
      (sprrvm = new sprrvm(2)).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2527__uFEFF__u2014_);
      if (this.spr_u201D_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprkdn(true, 0, this.spr_u201D_));
      }

      return this.spr_u2031_ ? new sprqcn(sprrvm) : new sprfdn(sprrvm);
   }

   

   public sprco spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */() {
      return this.spr_u201D_;
   }

   public static com.spire.presentation.packages.spruom spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.spruom);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.spruom)(null);
         } else {
            com.spire.presentation.packages.spruom recoveredValue3 = new com.spire.presentation.packages.spruom((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.spruom)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.spruom recoveredValue4 = (com.spire.presentation.packages.spruom)(arg0);
         return (com.spire.presentation.packages.spruom)(recoveredValue4);
      }
   }

   public sprlem spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() {
      return this.spr_u2527__uFEFF__u2014_;
   }


   private spruom(com.spire.presentation.packages.sprszm arg0) {
      super();
      this.spr_u2031_ = ((1 & 1) != 0);
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = ((java.util.Enumeration)(recoveredValue0)).nextElement();
      com.spire.presentation.packages.sprlem recoveredValue3 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue2));
      this.spr_u2527__uFEFF__u2014_ = recoveredValue3;
      boolean recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
      if ((recoveredValue4 ? 1 : 0) == 0) {
         boolean recoveredValue5 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprqcn);
         this.spr_u2031_ = recoveredValue5;
         return;
      } else {
         java.lang.Object recoveredValue6 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
         com.spire.presentation.packages.sprnvm recoveredValue7 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue6));
         com.spire.presentation.packages.sprqqe recoveredValue8 = ((com.spire.presentation.packages.sprnvm)(recoveredValue7)).spr_u2525__u2502_();
         this.spr_u201D_ = recoveredValue8;
         boolean recoveredValue9 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprqcn);
         this.spr_u2031_ = recoveredValue9;
         return;
      }
   }

   public spruom(com.spire.presentation.packages.sprlem arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u2031_ = ((1 & 1) != 0);
      this.spr_u2527__uFEFF__u2014_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }
}
