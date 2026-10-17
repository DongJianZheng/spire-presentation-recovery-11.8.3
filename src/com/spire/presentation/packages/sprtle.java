package com.spire.presentation.packages;

public class sprtle extends sprkra {
   private sprbne spr_u2031_;

   public static com.spire.presentation.packages.sprtle spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprtle);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprtle)(null);
         } else {
            com.spire.presentation.packages.sprtle recoveredValue3 = new com.spire.presentation.packages.sprtle((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprtle)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprtle recoveredValue4 = (com.spire.presentation.packages.sprtle)(arg0);
         return (com.spire.presentation.packages.sprtle)(recoveredValue4);
      }
   }

   public sprare[] spr_u25D0__u21C6_/* $VF was: spr◐⇆ */() {
      sprare[] asprare1 = new sprare[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprare[] asprare = asprare1;

      int i;
      for (int j = i = 0; j != asprare.length; j = i) {
         int k = i;
         sprare sprare = com.spire.presentation.packages.sprare.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprare[k] = sprare;
      }

      return asprare;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }

   

   


   public sprtle(com.spire.presentation.packages.sprare arg0) {
      super();
      com.spire.presentation.packages.sprpse recoveredValue1 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.spra)(arg0));
      this.spr_u2031_ = recoveredValue1;
      return;
   }

   public sprtle(com.spire.presentation.packages.sprare[] arg0) {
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
            com.spire.presentation.packages.sprare recoveredValue11 = arg0[recoveredValue4];
            ((com.spire.presentation.packages.sprlre)(recoveredValue2)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue11));
            int recoveredValue12 = (int)(recoveredValue10);
            int recoveredValue13 = (int)(recoveredValue10);
            recoveredValue4 = recoveredValue12;
            recoveredValue5 = recoveredValue13;
            continue looprecoveredValue6;
         }
      }
   }

   private sprtle(com.spire.presentation.packages.sprbne arg0) {
      super();
      this.spr_u2031_ = arg0;
      return;
   }
}
