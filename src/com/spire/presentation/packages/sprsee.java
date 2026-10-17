package com.spire.presentation.packages;

public class sprsee extends sprkra {
   public sprrke spr_u201D_;
   public sprjie spr_u2031_;

   public static com.spire.presentation.packages.sprsee spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprsee);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprsee)(null);
         } else {
            com.spire.presentation.packages.sprsee recoveredValue3 = new com.spire.presentation.packages.sprsee((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprsee)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprsee recoveredValue4 = (com.spire.presentation.packages.sprsee)(arg0);
         return (com.spire.presentation.packages.sprsee)(recoveredValue4);
      }
   }

   public sprjie spr_u224C__u21C6_/* $VF was: spr≌⇆ */() {
      return this.spr_u2031_;
   }

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre;
      (sprlre = new sprlre()).spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      if (this.spr_u2031_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 0, this.spr_u2031_));
      }

      return new sprpse(sprlre);
   }

   public sprrke spr_u3181__u21C7_/* $VF was: sprㆁ⇇ */() {
      return this.spr_u201D_;
   }

   public static sprsee spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }


   private sprsee(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprrke recoveredValue1 = com.spire.presentation.packages.sprrke.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u201D_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue2 != 2) {
         return;
      } else {
         com.spire.presentation.packages.spra recoveredValue3 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.spryte recoveredValue4 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue3));
         com.spire.presentation.packages.sprjie recoveredValue5 = com.spire.presentation.packages.sprjie.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue4), (boolean)(((1 & 1) != 0)));
         this.spr_u2031_ = recoveredValue5;
         return;
      }
   }

   public sprsee(com.spire.presentation.packages.sprrke arg0, com.spire.presentation.packages.sprjie arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }
}
