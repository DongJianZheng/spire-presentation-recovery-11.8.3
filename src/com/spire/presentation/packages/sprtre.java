package com.spire.presentation.packages;

public class sprtre extends sprkra {
   private sprere spr_u2031_;

   

   public static com.spire.presentation.packages.sprtre spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprtre);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprtre)(null);
         } else {
            com.spire.presentation.packages.sprtre recoveredValue3 = new com.spire.presentation.packages.sprtre((com.spire.presentation.packages.sprere)((com.spire.presentation.packages.sprere.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprtre)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprtre recoveredValue4 = (com.spire.presentation.packages.sprtre)(arg0);
         return (com.spire.presentation.packages.sprtre)(recoveredValue4);
      }
   }

   public sprche[] spr_u2042_/* $VF was: spr⁂ */() {
      sprche[] asprche1 = new sprche[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprche[] asprche = asprche1;

      int i;
      for (int j = i = 0; j != asprche.length; j = i) {
         int k = i;
         sprche sprche = com.spire.presentation.packages.sprche.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprche[k] = sprche;
      }

      return asprche;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }


   public sprtre(com.spire.presentation.packages.sprlre arg0) {
      super();
      com.spire.presentation.packages.sprnqe recoveredValue1 = new com.spire.presentation.packages.sprnqe((com.spire.presentation.packages.sprlre)(arg0));
      this.spr_u2031_ = recoveredValue1;
      return;
   }

   private sprtre(com.spire.presentation.packages.sprere arg0) {
      super();
      this.spr_u2031_ = arg0;
      return;
   }
}
