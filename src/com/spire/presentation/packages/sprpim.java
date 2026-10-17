package com.spire.presentation.packages;

public class sprpim extends sprqqe {
   public sprhgm spr_u201D_;
   public sprszm spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }

   public boolean spr_u2536__u201D_/* $VF was: spr┶” */() {
      return this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */() == 3;
   }

   public static com.spire.presentation.packages.sprpim spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprpim);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprpim)(null);
         } else {
            com.spire.presentation.packages.sprpim recoveredValue3 = new com.spire.presentation.packages.sprpim((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprpim)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprpim recoveredValue4 = (com.spire.presentation.packages.sprpim)(arg0);
         return (com.spire.presentation.packages.sprpim)(recoveredValue4);
      }
   }

   public sprrcm spr_u2504__u2030_/* $VF was: spr┄‰ */() {
      return sprrcm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(1));
   }

   public sprhgm spr_u25A1__u201D_/* $VF was: spr□” */() {
      if (this.spr_u201D_ == null && this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */() == 3) {
         this.spr_u201D_ = sprhgm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(2));
      }

      return this.spr_u201D_;
   }

   public sprktm spr_u2157__u21A0_/* $VF was: spr⅗↠ */() {
      return sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(0));
   }


   private sprpim(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue0 < 2) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlzy.spr_u2156__u201C_((java.lang.String)(("'[\u0001\u001a\u0016_\u0014O\u0000T\u0006_EI\f@\u0000\u0000E"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      } else {
         int recoveredValue11 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (!(recoveredValue11 <= 3)) {
            java.lang.IllegalArgumentException recoveredValue21 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlzy.spr_u2156__u201C_((java.lang.String)(("'[\u0001\u001a\u0016_\u0014O\u0000T\u0006_EI\f@\u0000\u0000E"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
            throw recoveredValue21;
         }
         this.spr_u2031_ = arg0;
         return;
      }
   }
}
