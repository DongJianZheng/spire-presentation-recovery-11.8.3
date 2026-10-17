package com.spire.presentation.packages;

public class spruoe extends sprkra {
   private sprbne spr_u2031_;

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.spruoe spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.spruoe);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.spruoe)(null);
         } else {
            com.spire.presentation.packages.spruoe recoveredValue3 = new com.spire.presentation.packages.spruoe((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.spruoe)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.spruoe recoveredValue4 = (com.spire.presentation.packages.spruoe)(arg0);
         return (com.spire.presentation.packages.spruoe)(recoveredValue4);
      }
   }

   public sprooe[][] spr_u2587__u222B_/* $VF was: spr▇∫ */() {
      sprooe[][] asprooe2 = new sprooe[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()][];
      boolean flag = true;
      sprooe[][] asprooe = asprooe2;

      int i;
      for (int j = i = 0; j != asprooe.length; j = i) {
         int k = i;
         sprooe[] asprooe1 = spr_u258F__u21C6_/* $VF was: spr▏⇆ */((sprbne)this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprooe[k] = asprooe1;
      }

      return asprooe;
   }

   

   private static com.spire.presentation.packages.sprooe[] spr_u258F__u21C6_(com.spire.presentation.packages.sprbne arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      com.spire.presentation.packages.sprooe[] recoveredValue1 = new com.spire.presentation.packages.sprooe[recoveredValue0];
      com.spire.presentation.packages.sprooe[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = recoveredValue2.length;
         if (recoveredValue5 == recoveredValue7) {
            return (com.spire.presentation.packages.sprooe[])(recoveredValue2);
         } else {
            com.spire.presentation.packages.spra recoveredValue8 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue4));
            com.spire.presentation.packages.sprooe recoveredValue9 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue8));
            int recoveredValue10 = recoveredValue4 + (1);
            ((java.lang.Object[])(recoveredValue2))[recoveredValue4] = recoveredValue9;
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(recoveredValue10);
            recoveredValue4 = recoveredValue11;
            recoveredValue5 = recoveredValue12;
            continue looprecoveredValue6;
         }
      }
   }


   private spruoe(com.spire.presentation.packages.sprbne arg0) {
      super();
      this.spr_u2031_ = arg0;
      return;
   }

   public spruoe(com.spire.presentation.packages.sprooe arg0) {
      com.spire.presentation.packages.sprpse recoveredValue3 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.spra)((new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.spra)(arg0)))));
      this((com.spire.presentation.packages.sprbne)(recoveredValue3));
      return;
   }
}
