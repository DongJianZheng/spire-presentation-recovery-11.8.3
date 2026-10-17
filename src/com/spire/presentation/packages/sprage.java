package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprage extends sprkra {
   public byte[] spr_u2026_;
   public BigInteger spr_u203C_;
   public sprnje spr_u201D_;
   private static final BigInteger spr_u2031_ = BigInteger.valueOf(1L);

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlrex;
      sprlre sprlrex__local14_14 = sprlrex = new sprlre();
      sprlrex__local14_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlrex__local14_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprlqe(this.spr_u2026_));
      if (!this.spr_u203C_.equals(spr_u2031_)) {
         sprlrex__local14_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprooe(this.spr_u203C_));
      }

      return new sprpse(sprlrex__local14_14);
   }

   public byte[] spr_u2501__u2031_/* $VF was: spr━‱ */() {
      return this.spr_u2026_;
   }

   public sprnje spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u201D_;
   }

   public BigInteger spr_u25A7__u2030_/* $VF was: spr▧‰ */() {
      return this.spr_u203C_;
   }

   public static com.spire.presentation.packages.sprage spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprage);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprage)(null);
         } else {
            com.spire.presentation.packages.sprage recoveredValue3 = new com.spire.presentation.packages.sprage((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprage)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprage recoveredValue4 = (com.spire.presentation.packages.sprage)(arg0);
         return (com.spire.presentation.packages.sprage)(recoveredValue4);
      }
   }

   


   private sprage(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprnje recoveredValue1 = com.spire.presentation.packages.sprnje.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.spra recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprxue recoveredValue3 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue2));
      byte[] recoveredValue4 = ((com.spire.presentation.packages.sprxue)(recoveredValue3)).spr_u222D__u21C6_();
      this.spr_u2026_ = recoveredValue4;
      int recoveredValue5 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue5 != 3) {
         java.math.BigInteger recoveredValue6 = com.spire.presentation.packages.sprage.spr_u2031_;
         this.spr_u203C_ = recoveredValue6;
         return;
      } else {
         com.spire.presentation.packages.spra recoveredValue7 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(2));
         com.spire.presentation.packages.sprooe recoveredValue8 = (com.spire.presentation.packages.sprooe)((java.lang.Object)(recoveredValue7));
         java.math.BigInteger recoveredValue9 = ((com.spire.presentation.packages.sprooe)(recoveredValue8)).spr_u2540_();
         this.spr_u203C_ = recoveredValue9;
         return;
      }
   }

   public sprage(com.spire.presentation.packages.sprnje arg0, byte[] arg1, int arg2) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2026_ = arg1;
      long recoveredValue0 = (long)(arg2);
      java.math.BigInteger recoveredValue1 = java.math.BigInteger.valueOf((long)(recoveredValue0));
      this.spr_u203C_ = recoveredValue1;
      return;
   }
}
