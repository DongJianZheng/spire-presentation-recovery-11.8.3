package com.spire.presentation.packages;

public class sprpbe extends sprkra implements sprkj {
   public static final int spr_u2026_ = 1;
   private sprmee spr_u203C_;
   public static final int spr_u201D_ = 0;
   private sprmee spr_u2031_;

   public sprmee spr_u2536__u21AE_/* $VF was: spr┶↮ */() {
      return this.spr_u2031_;
   }

   

   public static com.spire.presentation.packages.sprpbe spr_u2531__u201C_(java.lang.Object arg0) {
      if (arg0 == null) {
         com.spire.presentation.packages.sprpbe recoveredValue0 = (com.spire.presentation.packages.sprpbe)((java.lang.Object)(arg0));
         return (com.spire.presentation.packages.sprpbe)(recoveredValue0);
      } else {
         boolean recoveredValue1 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprpbe);
         if (!((recoveredValue1 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprpbe recoveredValue2 = (com.spire.presentation.packages.sprpbe)((java.lang.Object)(arg0));
            return (com.spire.presentation.packages.sprpbe)(recoveredValue2);
         }
         boolean recoveredValue3 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.spryte);
         if (!((recoveredValue3 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprpbe recoveredValue6 = new com.spire.presentation.packages.sprpbe((com.spire.presentation.packages.spryte)(((com.spire.presentation.packages.spryte)((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprpbe)(recoveredValue6);
         }
         java.lang.IllegalArgumentException recoveredValue16 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprooz.spr_u2156__u201C_((java.lang.String)(("-\t3\t7\u00106G7\u00052\u0002;\u0013x\u000e6G>\u0006;\u00137\u0015!]x"))))))))).append((java.lang.Object)((((java.lang.Object)(arg0)).getClass())))))).toString())));
         throw recoveredValue16;
      }
   }

   public sprmee spr_u222B__u21AE_/* $VF was: spr∫↮ */() {
      return this.spr_u203C_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_ != null ? new sprhse(true, 0, this.spr_u2031_) : new sprhse(true, 1, this.spr_u203C_);
   }


   private sprpbe(com.spire.presentation.packages.spryte arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.spryte)(arg0)).spr_u2502__uFEFF__u2014_();
      switch (recoveredValue0) {
         case 0: {
         com.spire.presentation.packages.sprpbe recoveredValue1 = (com.spire.presentation.packages.sprpbe)(this);
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprpbe recoveredValue3 = (com.spire.presentation.packages.sprpbe)(recoveredValue1);
               recoveredValue1 = recoveredValue3;
               continue looprecoveredValue2;
            } else {
               com.spire.presentation.packages.sprmee recoveredValue4 = com.spire.presentation.packages.sprmee.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(arg0), (boolean)(((1 & 1) != 0)));
               ((com.spire.presentation.packages.sprpbe)(recoveredValue1)).spr_u2031_ = recoveredValue4;
               return;
            }
         }
         }
         case 1: {
         com.spire.presentation.packages.sprmee recoveredValue5 = com.spire.presentation.packages.sprmee.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(arg0), (boolean)(((1 & 1) != 0)));
         this.spr_u203C_ = recoveredValue5;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue15 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprsly.spr_u2156__u201C_((java.lang.String)(("\u0007\u0019\u0019\u0019\u001d\u0000\u001cW\u0006\u0016\u0015MR"))))))))).append((int)((((com.spire.presentation.packages.spryte)(arg0)).spr_u2502__uFEFF__u2014_())))))).toString())));
         throw recoveredValue15;
         }
      }
   }

   public sprpbe(int arg0, com.spire.presentation.packages.sprmee arg1) {
      com.spire.presentation.packages.sprhse recoveredValue1 = new com.spire.presentation.packages.sprhse((int)(arg0), (com.spire.presentation.packages.spra)(arg1));
      this((com.spire.presentation.packages.spryte)(recoveredValue1));
      return;
   }
}
