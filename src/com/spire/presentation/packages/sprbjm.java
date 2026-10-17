package com.spire.presentation.packages;

import java.util.Enumeration;

public class sprbjm extends sprqqe {
   private sprszm spr_u2031_;

   

   public static com.spire.presentation.packages.sprbjm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprbjm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprbjm)(null);
         } else {
            com.spire.presentation.packages.sprbjm recoveredValue3 = new com.spire.presentation.packages.sprbjm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprbjm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprbjm recoveredValue4 = (com.spire.presentation.packages.sprbjm)(arg0);
         return (com.spire.presentation.packages.sprbjm)(recoveredValue4);
      }
   }

   

   public sprkem[] spr_u258F__u21AE_/* $VF was: spr▏↮ */() {
      sprkem[] asprkem1 = new sprkem[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      int j = 1;
      sprkem[] asprkem = asprkem1;
      int i = 0;
      Enumeration enumeration;
      Enumeration enumeration1 = enumeration = this.spr_u2031_.spr_u2532__u222B_/* $VF was: spr┲∫ */();

      while (enumeration1.hasMoreElements()) {
         j = i;
         enumeration1 = enumeration;
         Object object = enumeration.nextElement();
         i++;
         asprkem[j] = sprkem.spr_u2531__u201C_/* $VF was: spr┱“ */(object);
      }

      return asprkem;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }


   private sprbjm(com.spire.presentation.packages.sprszm arg0) {
      super();
      this.spr_u2031_ = arg0;
      return;
   }

   public sprbjm(com.spire.presentation.packages.sprijm[] arg0) {
      com.spire.presentation.packages.sprkem recoveredValue1 = new com.spire.presentation.packages.sprkem((com.spire.presentation.packages.sprijm[])(arg0));
      this((com.spire.presentation.packages.sprkem)(recoveredValue1));
      return;
   }

   public sprbjm(com.spire.presentation.packages.sprkem arg0) {
      super();
      com.spire.presentation.packages.sprcen recoveredValue1 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprco)(arg0));
      this.spr_u2031_ = recoveredValue1;
      return;
   }
}
