package com.spire.presentation.packages;

public class spryje extends sprkra {
   public sprlje spr_u201D_;
   public sprmde spr_u2031_;

   public static spryje spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   

   public sprlje spr_u252C__u21C7_/* $VF was: spr┬⇇ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre;
      (sprlre = new sprlre()).spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      if (this.spr_u201D_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 0, this.spr_u201D_));
      }

      return new sprpse(sprlre);
   }

   public sprmde spr_u2529__u21C6_/* $VF was: spr┩⇆ */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.spryje spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.spryje);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.spryje)(null);
         } else {
            com.spire.presentation.packages.spryje recoveredValue3 = new com.spire.presentation.packages.spryje((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.spryje)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.spryje recoveredValue4 = (com.spire.presentation.packages.spryje)(arg0);
         return (com.spire.presentation.packages.spryje)(recoveredValue4);
      }
   }


   public spryje(com.spire.presentation.packages.sprmde arg0, com.spire.presentation.packages.sprlje arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }

   private spryje(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprmde recoveredValue1 = com.spire.presentation.packages.sprmde.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u2031_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue2 != 2) {
         return;
      } else {
         com.spire.presentation.packages.spra recoveredValue3 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.spryte recoveredValue4 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue3));
         com.spire.presentation.packages.sprlje recoveredValue5 = com.spire.presentation.packages.sprlje.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue4), (boolean)(((1 & 1) != 0)));
         this.spr_u201D_ = recoveredValue5;
         return;
      }
   }
}
