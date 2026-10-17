package com.spire.presentation.packages;

import java.util.Iterator;

public class sprbdn extends sprqqe implements sprse<sprco> {
   private final sprco[] spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprcen(this.spr_u2031_);
   }

   public static com.spire.presentation.packages.sprbdn spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprbdn);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprbdn)(null);
         } else {
            com.spire.presentation.packages.sprbdn recoveredValue3 = new com.spire.presentation.packages.sprbdn((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprbdn)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprbdn recoveredValue4 = (com.spire.presentation.packages.sprbdn)(arg0);
         return (com.spire.presentation.packages.sprbdn)(recoveredValue4);
      }
   }

   @Override
   public Iterator<sprco> iterator() {
      return new sprief<>(this.spr_u2031_);
   }

   


   private sprbdn(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      com.spire.presentation.packages.sprco[] recoveredValue1 = new com.spire.presentation.packages.sprco[recoveredValue0];
      this.spr_u2031_ = recoveredValue1;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         com.spire.presentation.packages.sprco[] recoveredValue6 = ((com.spire.presentation.packages.sprbdn)(this)).spr_u2031_;
         int recoveredValue7 = recoveredValue6.length;
         if (recoveredValue4 == recoveredValue7) {
            return;
         } else {
            com.spire.presentation.packages.sprco[] recoveredValue8 = ((com.spire.presentation.packages.sprbdn)(this)).spr_u2031_;
            com.spire.presentation.packages.sprco recoveredValue9 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue3));
            com.spire.presentation.packages.sprean recoveredValue10 = com.spire.presentation.packages.sprean.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
            int recoveredValue11 = recoveredValue3 + (1);
            ((java.lang.Object[])(recoveredValue8))[recoveredValue3] = recoveredValue10;
            int recoveredValue12 = (int)(recoveredValue11);
            int recoveredValue13 = (int)(recoveredValue11);
            recoveredValue3 = recoveredValue12;
            recoveredValue4 = recoveredValue13;
            continue looprecoveredValue5;
         }
      }
   }

   public sprbdn(com.spire.presentation.packages.sprean[] arg0) {
      super();
      int recoveredValue0 = arg0.length;
      com.spire.presentation.packages.sprco[] recoveredValue1 = new com.spire.presentation.packages.sprco[recoveredValue0];
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.sprco[] recoveredValue2 = ((com.spire.presentation.packages.sprbdn)(this)).spr_u2031_;
      int recoveredValue3 = arg0.length;
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue2), (int)(0), (int)(recoveredValue3));
      return;
   }
}
