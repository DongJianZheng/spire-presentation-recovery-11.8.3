package com.spire.presentation.packages;

public class sprrre extends sprkra {
   private sprupe spr_u203C_;
   private sprnoe spr_u201D_;
   private sprooe spr_u2031_;

   

   public sprnoe spr_u2103__u21C6_/* $VF was: spr℃⇆ */() {
      return this.spr_u201D_;
   }

   public sprupe spr_u203C__u21AE_/* $VF was: spr‼↮ */() {
      return this.spr_u203C_;
   }

   public sprooe spr_u2103__u222B_/* $VF was: spr℃∫ */() {
      return this.spr_u2031_;
   }

   

   public static com.spire.presentation.packages.sprrre spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprrre);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprrre)(null);
         } else {
            com.spire.presentation.packages.sprrre recoveredValue3 = new com.spire.presentation.packages.sprrre((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprrre)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprrre recoveredValue4 = (com.spire.presentation.packages.sprrre)(arg0);
         return (com.spire.presentation.packages.sprrre)(recoveredValue4);
      }
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlrex;
      sprlre sprlrex__local41_14 = sprlrex = new sprlre();
      sprlrex__local41_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      sprlrex__local41_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      if (this.spr_u201D_ != null) {
         sprlrex__local41_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      }

      return new sprpse(sprlrex__local41_14);
   }


   public sprrre(int arg0, com.spire.presentation.packages.sprupe arg1, com.spire.presentation.packages.sprnoe arg2) {
      com.spire.presentation.packages.sprooe recoveredValue2 = new com.spire.presentation.packages.sprooe((long)(((long)(arg0))));
      this((com.spire.presentation.packages.sprooe)(recoveredValue2), (com.spire.presentation.packages.sprupe)(arg1), (com.spire.presentation.packages.sprnoe)(arg2));
      return;
   }

   public sprrre(com.spire.presentation.packages.sprooe arg0, com.spire.presentation.packages.sprupe arg1, com.spire.presentation.packages.sprnoe arg2) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u203C_ = arg1;
      this.spr_u201D_ = arg2;
      return;
   }

   private sprrre(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.sprooe recoveredValue4 = new com.spire.presentation.packages.sprooe((java.math.BigInteger)((((com.spire.presentation.packages.sprooe)((com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0)))))))).spr_u2540_())));
      this.spr_u2031_ = recoveredValue4;
      com.spire.presentation.packages.spra recoveredValue5 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprupe recoveredValue6 = com.spire.presentation.packages.sprupe.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
      this.spr_u203C_ = recoveredValue6;
      int recoveredValue7 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue7 <= 2) {
         return;
      } else {
         com.spire.presentation.packages.spra recoveredValue8 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(2));
         com.spire.presentation.packages.sprnoe recoveredValue9 = com.spire.presentation.packages.sprnoe.spr_u2531__u201C_((java.lang.Object)(recoveredValue8));
         this.spr_u201D_ = recoveredValue9;
         return;
      }
   }
}
