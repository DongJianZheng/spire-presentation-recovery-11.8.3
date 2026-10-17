package com.spire.presentation.packages;

public class sprspe extends sprkra {
   private final spra spr_u201D_;
   private final sprmke spr_u2031_;

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre;
      (sprlre = new sprlre()).spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      if (this.spr_u201D_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      }

      return new sprpse(sprlre);
   }

   public boolean spr_u322E__u20DE__u222B_/* $VF was: spr㈮⃞∫ */() {
      return this.spr_u201D_ instanceof sprxte;
   }

   

   public spra spr_u2503__u21AE_/* $VF was: spr┃↮ */() {
      return this.spr_u201D_;
   }

   

   

   public boolean spr_u252D__u222B_/* $VF was: spr┭∫ */() {
      return this.spr_u201D_ != null;
   }

   public sprmke spr_u25D1__u2042_/* $VF was: spr◑⁂ */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.sprspe spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprspe);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprspe)(null);
         } else {
            com.spire.presentation.packages.sprspe recoveredValue3 = new com.spire.presentation.packages.sprspe((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprspe)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprspe recoveredValue4 = (com.spire.presentation.packages.sprspe)(arg0);
         return (com.spire.presentation.packages.sprspe)(recoveredValue4);
      }
   }


   private sprspe(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprmke recoveredValue1 = com.spire.presentation.packages.sprmke.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u2031_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue2 <= 1) {
         this.spr_u201D_ = null;
         return;
      } else {
         com.spire.presentation.packages.spra recoveredValue3 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
         boolean recoveredValue4 = ((java.lang.Object)(recoveredValue3) instanceof com.spire.presentation.packages.sprxte);
         if ((recoveredValue4 ? 1 : 0) != 0) {
            com.spire.presentation.packages.spra recoveredValue5 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
            this.spr_u201D_ = recoveredValue5;
            return;
         } else {
            com.spire.presentation.packages.spra recoveredValue6 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
            com.spire.presentation.packages.sprmee recoveredValue7 = com.spire.presentation.packages.sprmee.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
            this.spr_u201D_ = recoveredValue7;
            return;
         }
      }
   }

   public sprspe(com.spire.presentation.packages.sprmke arg0, com.spire.presentation.packages.sprmee arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }

   public sprspe(com.spire.presentation.packages.sprmke arg0) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = null;
      return;
   }

   public sprspe(com.spire.presentation.packages.sprmke arg0, com.spire.presentation.packages.sprxte arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }
}
