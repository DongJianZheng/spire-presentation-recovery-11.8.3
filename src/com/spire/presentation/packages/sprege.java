package com.spire.presentation.packages;

public class sprege extends sprkra {
   public sprbne spr_u201D_;
   public sprszd spr_u2031_;

   public boolean spr_u2536__u201D_/* $VF was: spr┶” */() {
      return this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */() == 3;
   }

   public sprooe spr_u2157__u21A0_/* $VF was: spr⅗↠ */() {
      return sprooe.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u201D_.spr_u2026__u222B_/* $VF was: spr…∫ */(0));
   }

   public sprszd spr_u25A1__u201D_/* $VF was: spr□” */() {
      if (this.spr_u2031_ == null && this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */() == 3) {
         this.spr_u2031_ = sprszd.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u201D_.spr_u2026__u222B_/* $VF was: spr…∫ */(2));
      }

      return this.spr_u2031_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u201D_;
   }

   public spruzd spr_u2504__u2030_/* $VF was: spr┄‰ */() {
      return spruzd.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u201D_.spr_u2026__u222B_/* $VF was: spr…∫ */(1));
   }

   public static com.spire.presentation.packages.sprege spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprege);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprege)(null);
         } else {
            com.spire.presentation.packages.sprege recoveredValue3 = new com.spire.presentation.packages.sprege((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprege)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprege recoveredValue4 = (com.spire.presentation.packages.sprege)(arg0);
         return (com.spire.presentation.packages.sprege)(recoveredValue4);
      }
   }


   private sprege(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue0 < 2) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprpsd.spr_u2156__u201C_((java.lang.String)(("p9VxA=C-W6Q=\u0012+[\"Wb\u0012"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      } else {
         int recoveredValue11 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
         if (!(recoveredValue11 <= 3)) {
            java.lang.IllegalArgumentException recoveredValue21 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprpsd.spr_u2156__u201C_((java.lang.String)(("p9VxA=C-W6Q=\u0012+[\"Wb\u0012"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
            throw recoveredValue21;
         }
         this.spr_u201D_ = arg0;
         return;
      }
   }
}
