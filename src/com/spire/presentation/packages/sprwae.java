package com.spire.presentation.packages;

public class sprwae extends sprkra {
   private sprrpe spr_u201D_;
   private sprwke spr_u2031_;

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre;
      (sprlre = new sprlre()).spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      if (this.spr_u2031_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 0, this.spr_u2031_));
      }

      return new sprpse(sprlre);
   }

   public static sprwae spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   public static com.spire.presentation.packages.sprwae spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprwae);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprwae)(null);
         } else {
            com.spire.presentation.packages.sprwae recoveredValue3 = new com.spire.presentation.packages.sprwae((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprwae)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprwae recoveredValue4 = (com.spire.presentation.packages.sprwae)(arg0);
         return (com.spire.presentation.packages.sprwae)(recoveredValue4);
      }
   }

   

   public sprrpe spr_u2540__u21A0_/* $VF was: spr╀↠ */() {
      return this.spr_u201D_;
   }

   public sprwke spr_u203B__u21A0_/* $VF was: spr※↠ */() {
      return this.spr_u2031_;
   }


   private sprwae(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprrpe recoveredValue1 = com.spire.presentation.packages.sprrpe.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u201D_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue2 <= 1) {
         return;
      } else {
         com.spire.presentation.packages.spra recoveredValue3 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.spryte recoveredValue4 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue3));
         com.spire.presentation.packages.sprune recoveredValue5 = com.spire.presentation.packages.sprune.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue4), (boolean)(((1 & 1) != 0)));
         com.spire.presentation.packages.sprwke recoveredValue6 = com.spire.presentation.packages.sprwke.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         this.spr_u2031_ = recoveredValue6;
         return;
      }
   }

   public sprwae(com.spire.presentation.packages.sprrpe arg0, com.spire.presentation.packages.sprwke arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }
}
