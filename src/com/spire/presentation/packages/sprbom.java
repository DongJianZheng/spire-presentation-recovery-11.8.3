package com.spire.presentation.packages;

public class sprbom extends sprqqe {
   private final sprszm spr_u2031_;

   public static com.spire.presentation.packages.sprbom spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprbom);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprbom)(null);
         } else {
            com.spire.presentation.packages.sprbom recoveredValue3 = new com.spire.presentation.packages.sprbom((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprbom)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprbom recoveredValue4 = (com.spire.presentation.packages.sprbom)(arg0);
         return (com.spire.presentation.packages.sprbom)(recoveredValue4);
      }
   }

   public sprcnm[] spr_u2593__u222B_/* $VF was: spr▓∫ */() {
      sprcnm[] asprcnm1 = new sprcnm[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprcnm[] asprcnm = asprcnm1;

      int i;
      for (int j = i = 0; j != asprcnm.length; j = i) {
         int k = i;
         sprcnm sprcnm = com.spire.presentation.packages.sprcnm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprcnm[k] = sprcnm;
      }

      return asprcnm;
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }

   


   private sprbom(com.spire.presentation.packages.sprszm arg0) {
      super();
      this.spr_u2031_ = arg0;
      return;
   }

   public sprbom(com.spire.presentation.packages.sprcnm[] arg0) {
      super();
      com.spire.presentation.packages.sprcen recoveredValue1 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprco[])(arg0));
      this.spr_u2031_ = recoveredValue1;
      return;
   }

   public sprbom(com.spire.presentation.packages.sprcnm arg0) {
      super();
      com.spire.presentation.packages.sprcen recoveredValue1 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprco)(arg0));
      this.spr_u2031_ = recoveredValue1;
      return;
   }
}
