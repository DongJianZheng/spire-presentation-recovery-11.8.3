package com.spire.presentation.packages;

import java.util.Enumeration;

public class sprkem extends sprqqe {
   private sprszm spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }

   public sprijm[] spr_u2327__u21AE_/* $VF was: spr⌧↮ */() {
      sprijm[] asprijm1 = new sprijm[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      int j = 1;
      sprijm[] asprijm = asprijm1;
      int i = 0;
      Enumeration enumeration;
      Enumeration enumeration1 = enumeration = this.spr_u2031_.spr_u2532__u222B_/* $VF was: spr┲∫ */();

      while (enumeration1.hasMoreElements()) {
         j = i;
         enumeration1 = enumeration;
         Object object = enumeration.nextElement();
         i++;
         asprijm[j] = sprijm.spr_u2531__u201C_/* $VF was: spr┱“ */(object);
      }

      return asprijm;
   }

   public static com.spire.presentation.packages.sprkem spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprkem);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprkem)(null);
         } else {
            com.spire.presentation.packages.sprkem recoveredValue3 = new com.spire.presentation.packages.sprkem((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprkem)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprkem recoveredValue4 = (com.spire.presentation.packages.sprkem)(arg0);
         return (com.spire.presentation.packages.sprkem)(recoveredValue4);
      }
   }

   


   private sprkem(com.spire.presentation.packages.sprszm arg0) {
      super();
      this.spr_u2031_ = arg0;
      return;
   }

   public sprkem(com.spire.presentation.packages.sprijm[] arg0) {
      super();
      com.spire.presentation.packages.sprcen recoveredValue1 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprco[])(arg0));
      this.spr_u2031_ = recoveredValue1;
      return;
   }
}
