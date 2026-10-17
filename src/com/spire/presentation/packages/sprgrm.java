package com.spire.presentation.packages;

public class sprgrm extends sprqqe implements sprlm {
   public static final int spr_u2018_ = 0;
   private sprco spr_u2020_;
   private int spr_u2026_;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 3;

   public sprco spr_u2514__u2022_/* $VF was: spr└• */() {
      return this.spr_u2020_;
   }

   

   public int spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u2026_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprycn(false, this.spr_u2026_, this.spr_u2020_);
   }

   

   public static com.spire.presentation.packages.sprgrm spr_u2531__u201C_(java.lang.Object arg0) {
      if (arg0 == null) {
         com.spire.presentation.packages.sprgrm recoveredValue0 = (com.spire.presentation.packages.sprgrm)((java.lang.Object)(arg0));
         return (com.spire.presentation.packages.sprgrm)(recoveredValue0);
      } else {
         boolean recoveredValue1 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprgrm);
         if (!((recoveredValue1 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprgrm recoveredValue2 = (com.spire.presentation.packages.sprgrm)((java.lang.Object)(arg0));
            return (com.spire.presentation.packages.sprgrm)(recoveredValue2);
         }
         boolean recoveredValue3 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprnvm);
         if (!((recoveredValue3 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprgrm recoveredValue6 = new com.spire.presentation.packages.sprgrm((com.spire.presentation.packages.sprnvm)(((com.spire.presentation.packages.sprnvm)((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprgrm)(recoveredValue6);
         }
         java.lang.IllegalArgumentException recoveredValue17 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprqyy.spr_u2156__u201C_((java.lang.String)(("ukJdPlX%SgV`_q\u0006%"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).toString())));
         throw recoveredValue17;
      }
   }

   


   public sprgrm(int arg0, com.spire.presentation.packages.sprlrm arg1) {
      super();
      this.spr_u2026_ = arg0;
      this.spr_u2020_ = arg1;
      return;
   }

   private sprgrm(com.spire.presentation.packages.sprnvm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      this.spr_u2026_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprgrm)(this)).spr_u2026_;
      switch (recoveredValue1) {
         case 0: {
         com.spire.presentation.packages.sprgrm recoveredValue2 = (com.spire.presentation.packages.sprgrm)(this);
         looprecoveredValue3: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprgrm recoveredValue4 = (com.spire.presentation.packages.sprgrm)(recoveredValue2);
               recoveredValue2 = recoveredValue4;
               continue looprecoveredValue3;
            } else {
               com.spire.presentation.packages.sprpen recoveredValue5 = com.spire.presentation.packages.sprpen.spr_u2031_;
               ((com.spire.presentation.packages.sprgrm)(recoveredValue2)).spr_u2020_ = recoveredValue5;
               return;
            }
         }
         }
         case 1: {
         com.spire.presentation.packages.spraqm recoveredValue6 = com.spire.presentation.packages.spraqm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(arg0), (boolean)(((0 & 1) != 0)));
         this.spr_u2020_ = recoveredValue6;
         return;
         }
         case 2: case 3: {
         com.spire.presentation.packages.sprlrm recoveredValue7 = com.spire.presentation.packages.sprlrm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(arg0), (boolean)(((1 & 1) != 0)));
         this.spr_u2020_ = recoveredValue7;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue17 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlfg.spr_u2156__u201C_((java.lang.String)(("w\u001ci\u001cm\u0005lRv\u0013eH\""))))))))).append((int)((((com.spire.presentation.packages.sprgrm)(this)).spr_u2026_)))))).toString())));
         throw recoveredValue17;
         }
      }
   }

   public sprgrm() {
      super();
      this.spr_u2026_ = 0;
      com.spire.presentation.packages.sprpen recoveredValue0 = com.spire.presentation.packages.sprpen.spr_u2031_;
      this.spr_u2020_ = recoveredValue0;
      return;
   }

   public sprgrm(com.spire.presentation.packages.spraqm arg0) {
      super();
      this.spr_u2026_ = 1;
      this.spr_u2020_ = arg0;
      return;
   }
}
