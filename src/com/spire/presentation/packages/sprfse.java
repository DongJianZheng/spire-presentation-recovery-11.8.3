package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprfse extends sprkra {
   private sprxue spr_u203C_;
   private sprooe spr_u201D_;
   private sprkme spr_u2031_;

   

   

   public sprxue spr_u2122__u2021_/* $VF was: spr™‡ */() {
      return this.spr_u203C_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlrex;
      sprlre sprlrex__local28_14 = sprlrex = new sprlre();
      sprlrex__local28_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      sprlrex__local28_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      if (this.spr_u2031_ != null) {
         sprlrex__local28_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      }

      return new sprpse(sprlrex__local28_14);
   }

   public sprooe spr_u2103__u222B_/* $VF was: spr℃∫ */() {
      return this.spr_u201D_;
   }

   public sprkme spr_u2021__u21AE_/* $VF was: spr‡↮ */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.sprfse spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprfse);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprfse)(null);
         } else {
            com.spire.presentation.packages.sprfse recoveredValue3 = new com.spire.presentation.packages.sprfse((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprfse)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprfse recoveredValue4 = (com.spire.presentation.packages.sprfse)(arg0);
         return (com.spire.presentation.packages.sprfse)(recoveredValue4);
      }
   }


   public sprfse(byte[] arg0, java.math.BigInteger arg1) {
      super();
      com.spire.presentation.packages.sprlqe recoveredValue1 = new com.spire.presentation.packages.sprlqe((byte[])(arg0));
      this.spr_u203C_ = recoveredValue1;
      com.spire.presentation.packages.sprooe recoveredValue3 = new com.spire.presentation.packages.sprooe((java.math.BigInteger)(arg1));
      this.spr_u201D_ = recoveredValue3;
      return;
   }

   public sprfse(byte[] arg0, java.math.BigInteger arg1, com.spire.presentation.packages.sprkme arg2) {
      super();
      com.spire.presentation.packages.sprlqe recoveredValue1 = new com.spire.presentation.packages.sprlqe((byte[])(arg0));
      this.spr_u203C_ = recoveredValue1;
      com.spire.presentation.packages.sprooe recoveredValue3 = new com.spire.presentation.packages.sprooe((java.math.BigInteger)(arg1));
      this.spr_u201D_ = recoveredValue3;
      this.spr_u2031_ = arg2;
      return;
   }

   private sprfse(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprxue recoveredValue1 = com.spire.presentation.packages.sprxue.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u203C_ = recoveredValue1;
      com.spire.presentation.packages.spra recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprooe recoveredValue3 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u201D_ = recoveredValue3;
      int recoveredValue4 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue4 <= 2) {
         return;
      } else {
         com.spire.presentation.packages.spra recoveredValue5 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(2));
         com.spire.presentation.packages.sprkme recoveredValue6 = com.spire.presentation.packages.sprkme.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         this.spr_u2031_ = recoveredValue6;
         return;
      }
   }
}
