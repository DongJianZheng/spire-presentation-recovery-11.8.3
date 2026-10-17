package com.spire.presentation.packages;

public class sprode extends sprkra {
   public sprbne spr_u2031_;

   

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */();
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.sprode spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprode);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         boolean recoveredValue1 = (arg0 instanceof com.spire.presentation.packages.sprbne);
         if ((recoveredValue1 ? 1 : 0) == 0) {
            return (com.spire.presentation.packages.sprode)(null);
         } else {
            com.spire.presentation.packages.sprode recoveredValue4 = new com.spire.presentation.packages.sprode((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprode)(recoveredValue4);
         }
      } else {
         com.spire.presentation.packages.sprode recoveredValue5 = (com.spire.presentation.packages.sprode)(arg0);
         return (com.spire.presentation.packages.sprode)(recoveredValue5);
      }
   }

   public sprdje spr_u25CF__u21C7_/* $VF was: spr●⇇ */(int i) {
      return sprdje.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
   }


   public sprode(com.spire.presentation.packages.sprdje[] arg0) {
      super();
      com.spire.presentation.packages.sprlre recoveredValue1 = new com.spire.presentation.packages.sprlre();
      com.spire.presentation.packages.sprlre recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = arg0.length;
         if (recoveredValue5 >= recoveredValue7) {
            com.spire.presentation.packages.sprpse recoveredValue9 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.sprlre)(recoveredValue2));
            this.spr_u2031_ = recoveredValue9;
            return;
         } else {
            int recoveredValue10 = recoveredValue4 + (1);
            com.spire.presentation.packages.sprdje recoveredValue11 = arg0[recoveredValue4];
            ((com.spire.presentation.packages.sprlre)(recoveredValue2)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue11));
            int recoveredValue12 = (int)(recoveredValue10);
            int recoveredValue13 = (int)(recoveredValue10);
            recoveredValue4 = recoveredValue12;
            recoveredValue5 = recoveredValue13;
            continue looprecoveredValue6;
         }
      }
   }

   private sprode(com.spire.presentation.packages.sprbne arg0) {
      super();
      this.spr_u2031_ = arg0;
      return;
   }
}
