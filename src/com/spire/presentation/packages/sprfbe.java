package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprfbe extends sprkra {
   public sprxue spr_u201D_;
   public sprooe spr_u2031_;

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      return new sprpse(sprlre);
   }

   public static com.spire.presentation.packages.sprfbe spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprfbe);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprfbe)(null);
         } else {
            com.spire.presentation.packages.sprfbe recoveredValue3 = new com.spire.presentation.packages.sprfbe((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprfbe)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprfbe recoveredValue4 = (com.spire.presentation.packages.sprfbe)(arg0);
         return (com.spire.presentation.packages.sprfbe)(recoveredValue4);
      }
   }

   public BigInteger spr_u2243__u21C6_/* $VF was: spr≃⇆ */() {
      return this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
   }

   

   public byte[] spr_u252A_/* $VF was: spr┪ */() {
      return this.spr_u201D_.spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
   }


   public sprfbe(byte[] arg0, int arg1) {
      super();
      com.spire.presentation.packages.sprlqe recoveredValue1 = new com.spire.presentation.packages.sprlqe((byte[])(arg0));
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.sprooe recoveredValue4 = new com.spire.presentation.packages.sprooe((long)(((long)(arg1))));
      this.spr_u2031_ = recoveredValue4;
      return;
   }

   private sprfbe(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprxue recoveredValue1 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue0));
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.spra recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprooe recoveredValue3 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u2031_ = recoveredValue3;
      return;
   }
}
