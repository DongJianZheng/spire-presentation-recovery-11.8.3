package com.spire.presentation.packages;

public class sprrse extends sprkra {
   private int spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprlqe(this.spr_u2031_));
      if (this.spr_u201D_ != 12) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprooe(this.spr_u201D_));
      }

      return new sprpse(sprlre);
   }

   public byte[] spr_u2587__u2013_/* $VF was: spr▇– */() {
      return sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   public static com.spire.presentation.packages.sprrse spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprrse);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprrse)(null);
         } else {
            com.spire.presentation.packages.sprrse recoveredValue3 = new com.spire.presentation.packages.sprrse((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprrse)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprrse recoveredValue4 = (com.spire.presentation.packages.sprrse)(arg0);
         return (com.spire.presentation.packages.sprrse)(recoveredValue4);
      }
   }

   

   public int spr_u2159__u222B_/* $VF was: spr⅙∫ */() {
      return this.spr_u201D_;
   }


   private sprrse(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprxue recoveredValue1 = com.spire.presentation.packages.sprxue.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      byte[] recoveredValue2 = ((com.spire.presentation.packages.sprxue)(recoveredValue1)).spr_u222D__u21C6_();
      this.spr_u2031_ = recoveredValue2;
      int recoveredValue3 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue3 != 2) {
         this.spr_u201D_ = 12;
         return;
      } else {
         com.spire.presentation.packages.spra recoveredValue4 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sprooe recoveredValue5 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
         java.math.BigInteger recoveredValue6 = ((com.spire.presentation.packages.sprooe)(recoveredValue5)).spr_u2540_();
         int recoveredValue7 = ((java.math.BigInteger)(recoveredValue6)).intValue();
         this.spr_u201D_ = recoveredValue7;
         return;
      }
   }

   public sprrse(byte[] arg0, int arg1) {
      super();
      byte[] recoveredValue0 = com.spire.presentation.packages.sprzra.spr_u2592__u201D_((byte[])(arg0));
      this.spr_u2031_ = recoveredValue0;
      this.spr_u201D_ = arg1;
      return;
   }
}
