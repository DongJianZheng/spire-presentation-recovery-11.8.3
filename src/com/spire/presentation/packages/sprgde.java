package com.spire.presentation.packages;

public class sprgde extends sprkra implements sprm {
   private sproce spr_u201D_;
   private sprage spr_u2031_ ;

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlrex;
      sprlre sprlrex__local10_14 = sprlrex = new sprlre();
      sprlrex__local10_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprooe(3L));
      sprlrex__local10_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      if (this.spr_u2031_ != null) {
         sprlrex__local10_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      }

      return new sprjve(sprlrex__local10_14);
   }

   

   public sprage spr_u25A0__u21C7_/* $VF was: spr■⇇ */() {
      return this.spr_u2031_;
   }

   public sproce spr_u250B__u21C7_/* $VF was: spr┋⇇ */() {
      return this.spr_u201D_;
   }

   public static com.spire.presentation.packages.sprgde spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprgde);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprgde)(null);
         } else {
            com.spire.presentation.packages.sprgde recoveredValue3 = new com.spire.presentation.packages.sprgde((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprgde)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprgde recoveredValue4 = (com.spire.presentation.packages.sprgde)(arg0);
         return (com.spire.presentation.packages.sprgde)(recoveredValue4);
      }
   }


   private sprgde(com.spire.presentation.packages.sprbne arg0) {
      super();
      this.spr_u2031_ = null;
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprooe recoveredValue1 = (com.spire.presentation.packages.sprooe)((java.lang.Object)(recoveredValue0));
      java.math.BigInteger recoveredValue2 = ((com.spire.presentation.packages.sprooe)(recoveredValue1)).spr_u2540_();
      int recoveredValue3 = ((java.math.BigInteger)(recoveredValue2)).intValue();
      if (!(recoveredValue3 == 3)) {
         java.lang.IllegalArgumentException recoveredValue7 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprdqz.spr_u2156__u201C_((java.lang.String)(("{/c3k}z8~.e2b}j2~}\\\u001bT}\\\u0019Y"))))));
         throw recoveredValue7;
      }
      com.spire.presentation.packages.spra recoveredValue8 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sproce recoveredValue9 = com.spire.presentation.packages.sproce.spr_u2531__u201C_((java.lang.Object)(recoveredValue8));
      this.spr_u201D_ = recoveredValue9;
      int recoveredValue10 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue10 != 3) {
         return;
      } else {
         com.spire.presentation.packages.spra recoveredValue11 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(2));
         com.spire.presentation.packages.sprage recoveredValue12 = com.spire.presentation.packages.sprage.spr_u2531__u201C_((java.lang.Object)(recoveredValue11));
         this.spr_u2031_ = recoveredValue12;
         return;
      }
   }

   public sprgde(com.spire.presentation.packages.sproce arg0, com.spire.presentation.packages.sprage arg1) {
      super();
      this.spr_u2031_ = null;
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }
}
