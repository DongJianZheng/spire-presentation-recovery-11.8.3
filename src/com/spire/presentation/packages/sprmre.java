package com.spire.presentation.packages;

public class sprmre extends sprkra {
   private sprije spr_u203C_;
   private sprnte spr_u201D_;
   private sprooe spr_u2031_;

   

   public sprnte spr_u2579__u21C6_/* $VF was: spr╹⇆ */() {
      return this.spr_u201D_;
   }

   public static sprmre spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   public static com.spire.presentation.packages.sprmre spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprmre);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprmre)(null);
         } else {
            com.spire.presentation.packages.sprmre recoveredValue3 = new com.spire.presentation.packages.sprmre((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprmre)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprmre recoveredValue4 = (com.spire.presentation.packages.sprmre)(arg0);
         return (com.spire.presentation.packages.sprmre)(recoveredValue4);
      }
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      return new sprjve(sprlre);
   }

   public sprooe spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2031_;
   }

   public sprije spr_u2159__u21C6_/* $VF was: spr⅙⇆ */() {
      return this.spr_u203C_;
   }


   public sprmre(com.spire.presentation.packages.sprije arg0, com.spire.presentation.packages.sprnte arg1) {
      super();
      com.spire.presentation.packages.sprooe recoveredValue1 = new com.spire.presentation.packages.sprooe((long)(0L));
      this.spr_u2031_ = recoveredValue1;
      this.spr_u203C_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }

   private sprmre(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprooe recoveredValue1 = (com.spire.presentation.packages.sprooe)((java.lang.Object)(recoveredValue0));
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.spra recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprije recoveredValue3 = com.spire.presentation.packages.sprije.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u203C_ = recoveredValue3;
      com.spire.presentation.packages.spra recoveredValue4 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(2));
      com.spire.presentation.packages.sprnte recoveredValue5 = com.spire.presentation.packages.sprnte.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
      this.spr_u201D_ = recoveredValue5;
      return;
   }
}
