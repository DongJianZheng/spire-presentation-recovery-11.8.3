package com.spire.presentation.packages;

import java.util.Enumeration;

public class sprmae extends sprkra {
   private sprbne spr_u2031_;

   

   

   public static com.spire.presentation.packages.sprmae spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprmae);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprmae)(null);
         } else {
            com.spire.presentation.packages.sprmae recoveredValue3 = new com.spire.presentation.packages.sprmae((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprmae)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprmae recoveredValue4 = (com.spire.presentation.packages.sprmae)(arg0);
         return (com.spire.presentation.packages.sprmae)(recoveredValue4);
      }
   }

   public spryfe[] spr_u258F__u21AE_/* $VF was: spr▏↮ */() {
      spryfe[] aspryfe1 = new spryfe[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      int j = 1;
      spryfe[] aspryfe = aspryfe1;
      int i = 0;
      Enumeration enumeration;
      Enumeration enumeration1 = enumeration = this.spr_u2031_.spr_u2532__u222B_/* $VF was: spr┲∫ */();

      while (enumeration1.hasMoreElements()) {
         j = i;
         enumeration1 = enumeration;
         Object object = enumeration.nextElement();
         i++;
         aspryfe[j] = spryfe.spr_u2531__u201C_/* $VF was: spr┱“ */(object);
      }

      return aspryfe;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }


   public sprmae(com.spire.presentation.packages.sprpbe[] arg0) {
      com.spire.presentation.packages.spryfe recoveredValue1 = new com.spire.presentation.packages.spryfe((com.spire.presentation.packages.sprpbe[])(arg0));
      this((com.spire.presentation.packages.spryfe)(recoveredValue1));
      return;
   }

   private sprmae(com.spire.presentation.packages.sprbne arg0) {
      super();
      this.spr_u2031_ = arg0;
      return;
   }

   public sprmae(com.spire.presentation.packages.spryfe arg0) {
      super();
      com.spire.presentation.packages.sprpse recoveredValue1 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.spra)(arg0));
      this.spr_u2031_ = recoveredValue1;
      return;
   }
}
