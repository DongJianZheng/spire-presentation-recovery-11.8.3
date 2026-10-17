package com.spire.presentation.packages;

public class spryqe extends sprkra {
   private sprbne spr_u2031_;

   public static com.spire.presentation.packages.spryqe spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.spryqe);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.spryqe)(null);
         } else {
            com.spire.presentation.packages.spryqe recoveredValue3 = new com.spire.presentation.packages.spryqe((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.spryqe)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.spryqe recoveredValue4 = (com.spire.presentation.packages.spryqe)(arg0);
         return (com.spire.presentation.packages.spryqe)(recoveredValue4);
      }
   }

   public sprsoe[] spr_u2593__u222B_/* $VF was: spr▓∫ */() {
      sprsoe[] asprsoe1 = new sprsoe[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprsoe[] asprsoe = asprsoe1;

      int i;
      for (int j = i = 0; j != asprsoe.length; j = i) {
         int k = i;
         sprsoe sprsoe = com.spire.presentation.packages.sprsoe.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprsoe[k] = sprsoe;
      }

      return asprsoe;
   }

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }

   


   public spryqe(com.spire.presentation.packages.sprsoe[] arg0) {
      super();
      com.spire.presentation.packages.sprlre recoveredValue1 = new com.spire.presentation.packages.sprlre();
      com.spire.presentation.packages.sprlre recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = arg0.length;
         if (recoveredValue5 == recoveredValue7) {
            com.spire.presentation.packages.sprpse recoveredValue9 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.sprlre)(recoveredValue2));
            this.spr_u2031_ = recoveredValue9;
            return;
         } else {
            int recoveredValue10 = recoveredValue4 + (1);
            com.spire.presentation.packages.sprsoe recoveredValue11 = arg0[recoveredValue4];
            ((com.spire.presentation.packages.sprlre)(recoveredValue2)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue11));
            int recoveredValue12 = (int)(recoveredValue10);
            int recoveredValue13 = (int)(recoveredValue10);
            recoveredValue4 = recoveredValue12;
            recoveredValue5 = recoveredValue13;
            continue looprecoveredValue6;
         }
      }
   }

   private spryqe(com.spire.presentation.packages.sprbne arg0) {
      super();
      this.spr_u2031_ = arg0;
      return;
   }

   public spryqe(com.spire.presentation.packages.sprsoe arg0) {
      super();
      com.spire.presentation.packages.sprpse recoveredValue1 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.spra)(arg0));
      this.spr_u2031_ = recoveredValue1;
      return;
   }
}
