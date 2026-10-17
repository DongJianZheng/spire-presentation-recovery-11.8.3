package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprvde extends sprkra {
   public sprxue spr_u201D_;
   public sprooe spr_u2031_;

   public byte[] spr_u2501__u2031_/* $VF was: spr━‱ */() {
      return this.spr_u201D_.spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
   }

   public BigInteger spr_u25A7__u2030_/* $VF was: spr▧‰ */() {
      return this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
   }

   public static com.spire.presentation.packages.sprvde spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprvde);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprvde)(null);
         } else {
            com.spire.presentation.packages.sprvde recoveredValue3 = new com.spire.presentation.packages.sprvde((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprvde)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprvde recoveredValue4 = (com.spire.presentation.packages.sprvde)(arg0);
         return (com.spire.presentation.packages.sprvde)(recoveredValue4);
      }
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      return new sprpse(sprlre);
   }

   


   private sprvde(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprxue recoveredValue1 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue0));
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.spra recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprooe recoveredValue3 = (com.spire.presentation.packages.sprooe)((java.lang.Object)(recoveredValue2));
      this.spr_u2031_ = recoveredValue3;
      return;
   }

   public sprvde(byte[] arg0, int arg1) {
      super();
      int recoveredValue0 = arg0.length;
      if (!(recoveredValue0 == 8)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprzgg.spr_u2156__u201C_((java.lang.String)(("\u0013U\f@@X\u0005Z\u0007@\b\u0014\rA\u0013@@V\u0005\u0014X"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprlqe recoveredValue6 = new com.spire.presentation.packages.sprlqe((byte[])(arg0));
      this.spr_u201D_ = recoveredValue6;
      com.spire.presentation.packages.sprooe recoveredValue9 = new com.spire.presentation.packages.sprooe((long)(((long)(arg1))));
      this.spr_u2031_ = recoveredValue9;
      return;
   }
}
