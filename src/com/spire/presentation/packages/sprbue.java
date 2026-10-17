package com.spire.presentation.packages;

public class sprbue extends sprkra {
   private sprbne spr_u2031_;

   

   public static com.spire.presentation.packages.sprbue spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprbue);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprbue)(null);
         } else {
            com.spire.presentation.packages.sprbue recoveredValue3 = new com.spire.presentation.packages.sprbue((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprbue)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprbue recoveredValue4 = (com.spire.presentation.packages.sprbue)(arg0);
         return (com.spire.presentation.packages.sprbue)(recoveredValue4);
      }
   }

   public sproje[] spr_u21C7__u222B_/* $VF was: spr⇇∫ */() {
      sproje[] asproje1 = new sproje[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sproje[] asproje = asproje1;

      int i;
      for (int j = i = 0; j != asproje.length; j = i) {
         int k = i;
         sproje sproje = com.spire.presentation.packages.sproje.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asproje[k] = sproje;
      }

      return asproje;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }


   private sprbue(com.spire.presentation.packages.sprbne arg0) {
      super();
      this.spr_u2031_ = arg0;
      return;
   }

   public sprbue(com.spire.presentation.packages.sproje arg0) {
      super();
      com.spire.presentation.packages.sprpse recoveredValue1 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.spra)(arg0));
      this.spr_u2031_ = recoveredValue1;
      return;
   }
}
