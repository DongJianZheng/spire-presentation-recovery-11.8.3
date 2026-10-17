package com.spire.presentation.packages;

public class sprawe extends sprkra {
   private sprdce spr_u203C_;
   private sprmee spr_u201D_;
   private sprmoe spr_u2031_;

   public sprmee spr_u2588__u21C6_/* $VF was: spr█⇆ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlrex = new sprlre();
      sprlre sprlrex__local15_14 = sprlrex;
      if (this.spr_u201D_ != null) {
         sprlrex__local15_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 0, this.spr_u201D_));
      } else {
         sprlrex__local15_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      }

      sprlrex__local15_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      return new sprpse(sprlrex__local15_14);
   }

   

   public sprdce spr_u2157_/* $VF was: spr⅗ */() {
      return this.spr_u203C_;
   }

   public sprmoe spr_u253D__u222B_/* $VF was: spr┽∫ */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.sprawe spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprawe);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprawe)(null);
         } else {
            com.spire.presentation.packages.sprawe recoveredValue3 = new com.spire.presentation.packages.sprawe((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprawe)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprawe recoveredValue4 = (com.spire.presentation.packages.sprawe)(arg0);
         return (com.spire.presentation.packages.sprawe)(recoveredValue4);
      }
   }

   


   private sprawe(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.spra recoveredValue1 = recoveredValue0;
      boolean recoveredValue2 = ((java.lang.Object)(recoveredValue0) instanceof com.spire.presentation.packages.spryte);
      if ((recoveredValue2 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprmoe recoveredValue3 = com.spire.presentation.packages.sprmoe.spr_u2531__u201C_((java.lang.Object)(recoveredValue1));
         this.spr_u2031_ = recoveredValue3;
         com.spire.presentation.packages.spra recoveredValue4 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sprdce recoveredValue5 = com.spire.presentation.packages.sprdce.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
         this.spr_u203C_ = recoveredValue5;
         return;
      } else {
         com.spire.presentation.packages.spryte recoveredValue6 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue1));
         com.spire.presentation.packages.spryte recoveredValue7 = recoveredValue6;
         int recoveredValue8 = ((com.spire.presentation.packages.spryte)(recoveredValue6)).spr_u2502__uFEFF__u2014_();
         if (!(recoveredValue8 == 0)) {
            java.lang.IllegalArgumentException recoveredValue18 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprkiaa.spr_u2156__u201C_((java.lang.String)(("M!s!w8voy:l'Q!~ 8;y(\"o"))))))))).append((int)((((com.spire.presentation.packages.spryte)(recoveredValue7)).spr_u2502__uFEFF__u2014_())))))).toString())));
            throw recoveredValue18;
         }
         com.spire.presentation.packages.sprvva recoveredValue19 = ((com.spire.presentation.packages.spryte)(recoveredValue7)).spr_u2514__u2022_();
         com.spire.presentation.packages.sprmee recoveredValue20 = com.spire.presentation.packages.sprmee.spr_u2531__u201C_((java.lang.Object)(recoveredValue19));
         this.spr_u201D_ = recoveredValue20;
         com.spire.presentation.packages.spra recoveredValue21 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sprdce recoveredValue22 = com.spire.presentation.packages.sprdce.spr_u2531__u201C_((java.lang.Object)(recoveredValue21));
         this.spr_u203C_ = recoveredValue22;
         return;
      }
   }

   public sprawe(com.spire.presentation.packages.sprmee arg0, com.spire.presentation.packages.sprdce arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u203C_ = arg1;
      return;
   }

   public sprawe(com.spire.presentation.packages.sprmoe arg0, com.spire.presentation.packages.sprdce arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u203C_ = arg1;
      return;
   }
}
