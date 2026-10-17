package com.spire.presentation.packages;

public class sprjme extends sprkra {
   private spreue spr_u203C_;
   private sprome spr_u201D_;
   private sprmee spr_u2031_;

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(0, sprrnr.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u0013m\u0016| _0K6ZeUO\\ _0K6Z\f@#A7C$Z,A+\u0014e"))
         .append(this.spr_u201D_)
         .append("\n")
         .append(sprtbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("M,],\u0013m"))
         .append(this.spr_u203C_)
         .append("\n")
         .append(
            this.spr_u2031_ != null
               ? new StringBuilder().insert(0, sprrnr.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\\$@6O&Z,A+g!K+Z,H,K7\u0014e")).append(this.spr_u2031_).append("\n").toString()
               : ""
         )
         .append(sprtbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("TG"))
         .toString();
   }

   public static sprjme spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   public static com.spire.presentation.packages.sprjme spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprjme);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprjme)(null);
         } else {
            com.spire.presentation.packages.sprjme recoveredValue3 = new com.spire.presentation.packages.sprjme((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprjme)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprjme recoveredValue4 = (com.spire.presentation.packages.sprjme)(arg0);
         return (com.spire.presentation.packages.sprjme)(recoveredValue4);
      }
   }

   

   public sprome spr_u2520__u21C7_/* $VF was: spr┠⇇ */() {
      return this.spr_u201D_;
   }

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlrex;
      sprlre sprlrex__local55_14 = sprlrex = new sprlre();
      sprlrex__local55_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlrex__local55_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      if (this.spr_u2031_ != null) {
         sprlrex__local55_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      }

      return new sprpse(sprlrex__local55_14);
   }

   public sprmee spr_u2512__u2022_/* $VF was: spr┒• */() {
      return this.spr_u2031_;
   }

   public spreue spr_u2534__u00AE_/* $VF was: spr┴® */() {
      return this.spr_u203C_;
   }


   private sprjme(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprome recoveredValue1 = com.spire.presentation.packages.sprome.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.spra recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.spreue recoveredValue3 = com.spire.presentation.packages.spreue.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u203C_ = recoveredValue3;
      int recoveredValue4 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue4 <= 2) {
         return;
      } else {
         com.spire.presentation.packages.spra recoveredValue5 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(2));
         com.spire.presentation.packages.sprmee recoveredValue6 = com.spire.presentation.packages.sprmee.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         this.spr_u2031_ = recoveredValue6;
         return;
      }
   }

   public sprjme(com.spire.presentation.packages.sprome arg0, com.spire.presentation.packages.spreue arg1) {
      this((com.spire.presentation.packages.sprome)(arg0), (com.spire.presentation.packages.spreue)(arg1), (com.spire.presentation.packages.sprmee)(null));
      return;
   }

   public sprjme(com.spire.presentation.packages.sprome arg0, com.spire.presentation.packages.spreue arg1, com.spire.presentation.packages.sprmee arg2) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u203C_ = arg1;
      this.spr_u2031_ = arg2;
      return;
   }
}
