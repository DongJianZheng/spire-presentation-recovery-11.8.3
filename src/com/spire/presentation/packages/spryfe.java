package com.spire.presentation.packages;

import java.util.Enumeration;

public class spryfe extends sprkra {
   private sprbne spr_u2031_;

   

   public static com.spire.presentation.packages.spryfe spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.spryfe);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.spryfe)(null);
         } else {
            com.spire.presentation.packages.spryfe recoveredValue3 = new com.spire.presentation.packages.spryfe((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.spryfe)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.spryfe recoveredValue4 = (com.spire.presentation.packages.spryfe)(arg0);
         return (com.spire.presentation.packages.spryfe)(recoveredValue4);
      }
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }

   public sprpbe[] spr_u2327__u21AE_/* $VF was: spr⌧↮ */() {
      sprpbe[] asprpbe1 = new sprpbe[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      int j = 1;
      sprpbe[] asprpbe = asprpbe1;
      int i = 0;
      Enumeration enumeration;
      Enumeration enumeration1 = enumeration = this.spr_u2031_.spr_u2532__u222B_/* $VF was: spr┲∫ */();

      while (enumeration1.hasMoreElements()) {
         j = i;
         enumeration1 = enumeration;
         Object object = enumeration.nextElement();
         i++;
         asprpbe[j] = sprpbe.spr_u2531__u201C_/* $VF was: spr┱“ */(object);
      }

      return asprpbe;
   }


   public spryfe(com.spire.presentation.packages.sprpbe[] arg0) {
      super();
      com.spire.presentation.packages.sprpse recoveredValue1 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.spra[])(arg0));
      this.spr_u2031_ = recoveredValue1;
      return;
   }

   private spryfe(com.spire.presentation.packages.sprbne arg0) {
      super();
      this.spr_u2031_ = arg0;
      return;
   }
}
