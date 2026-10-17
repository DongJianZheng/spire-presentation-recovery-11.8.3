package com.spire.presentation.packages;

public class sprote extends sprkra {
   private sprbne spr_u2031_;

   

   public sprqoe[] spr_u2523__u222B_/* $VF was: spr┣∫ */() {
      sprqoe[] asprqoe1 = new sprqoe[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprqoe[] asprqoe = asprqoe1;

      int i;
      for (int j = i = 0; j != asprqoe.length; j = i) {
         int k = i;
         sprqoe sprqoe = com.spire.presentation.packages.sprqoe.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprqoe[k] = sprqoe;
      }

      return asprqoe;
   }

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.sprote spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprote);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprote)(null);
         } else {
            com.spire.presentation.packages.sprote recoveredValue3 = new com.spire.presentation.packages.sprote((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprote)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprote recoveredValue4 = (com.spire.presentation.packages.sprote)(arg0);
         return (com.spire.presentation.packages.sprote)(recoveredValue4);
      }
   }


   private sprote(com.spire.presentation.packages.sprbne arg0) {
      super();
      this.spr_u2031_ = arg0;
      return;
   }

   public sprote(com.spire.presentation.packages.sprqoe arg0) {
      super();
      com.spire.presentation.packages.sprpse recoveredValue1 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.spra)(arg0));
      this.spr_u2031_ = recoveredValue1;
      return;
   }

   public sprote(com.spire.presentation.packages.sprqoe[] arg0) {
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
            com.spire.presentation.packages.sprqoe recoveredValue11 = arg0[recoveredValue4];
            ((com.spire.presentation.packages.sprlre)(recoveredValue2)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue11));
            int recoveredValue12 = (int)(recoveredValue10);
            int recoveredValue13 = (int)(recoveredValue10);
            recoveredValue4 = recoveredValue12;
            recoveredValue5 = recoveredValue13;
            continue looprecoveredValue6;
         }
      }
   }
}
