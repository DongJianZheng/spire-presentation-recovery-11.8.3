package com.spire.presentation.packages;

public class sprhlm extends sprqqe implements sprlm {
   private int spr_u201D_;
   private sprco spr_u2031_;

   

   public int spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() {
      return this.spr_u201D_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprycn(false, this.spr_u201D_, this.spr_u2031_);
   }

   

   public static com.spire.presentation.packages.sprhlm spr_u2531__u201C_(java.lang.Object arg0) {
      if (arg0 == null) {
         com.spire.presentation.packages.sprhlm recoveredValue0 = (com.spire.presentation.packages.sprhlm)((java.lang.Object)(arg0));
         return (com.spire.presentation.packages.sprhlm)(recoveredValue0);
      } else {
         boolean recoveredValue1 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprhlm);
         if (!((recoveredValue1 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprhlm recoveredValue2 = (com.spire.presentation.packages.sprhlm)((java.lang.Object)(arg0));
            return (com.spire.presentation.packages.sprhlm)(recoveredValue2);
         }
         boolean recoveredValue3 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprnvm);
         if (!((recoveredValue3 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprhlm recoveredValue6 = new com.spire.presentation.packages.sprhlm((com.spire.presentation.packages.sprnvm)(((com.spire.presentation.packages.sprnvm)((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprhlm)(recoveredValue6);
         }
         java.lang.IllegalArgumentException recoveredValue17 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprarg.spr_u2156__u201C_((java.lang.String)(("SEMEI\\H\u000bIILNE_\u0006BH\u000b@JE_IY_\u0011\u0006"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).toString())));
         throw recoveredValue17;
      }
   }

   public sprco spr_u2591__u201D_/* $VF was: spr░” */() {
      return this.spr_u2031_;
   }

   

   public static sprhlm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprnvm.spr_u251E__u2502_/* $VF was: spr┞│ */());
   }


   public sprhlm(com.spire.presentation.packages.sprrum arg0) {
      super();
      this.spr_u201D_ = 1;
      this.spr_u2031_ = arg0;
      return;
   }

   public sprhlm(int arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }

   public sprhlm() {
      super();
      this.spr_u201D_ = 0;
      com.spire.presentation.packages.sprpen recoveredValue0 = com.spire.presentation.packages.sprpen.spr_u2031_;
      this.spr_u2031_ = recoveredValue0;
      return;
   }

   private sprhlm(com.spire.presentation.packages.sprnvm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      int recoveredValue1 = recoveredValue0;
      switch (recoveredValue0) {
         case 0: {
         com.spire.presentation.packages.sprhlm recoveredValue2 = (com.spire.presentation.packages.sprhlm)(this);
         looprecoveredValue3: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprhlm recoveredValue4 = (com.spire.presentation.packages.sprhlm)(recoveredValue2);
               recoveredValue2 = recoveredValue4;
               continue looprecoveredValue3;
            } else {
               com.spire.presentation.packages.sprfan recoveredValue5 = com.spire.presentation.packages.sprfan.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(arg0), (boolean)(((0 & 1) != 0)));
               ((com.spire.presentation.packages.sprhlm)(recoveredValue2)).spr_u2031_ = recoveredValue5;
               ((com.spire.presentation.packages.sprhlm)(recoveredValue2)).spr_u201D_ = recoveredValue1;
               return;
            }
         }
         }
         case 1: {
         com.spire.presentation.packages.sprrum recoveredValue6 = com.spire.presentation.packages.sprrum.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(arg0), (boolean)(((0 & 1) != 0)));
         this.spr_u2031_ = recoveredValue6;
         this.spr_u201D_ = recoveredValue1;
         return;
         }
         case 2: {
         com.spire.presentation.packages.sprfan recoveredValue7 = com.spire.presentation.packages.sprfan.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(arg0), (boolean)(((0 & 1) != 0)));
         this.spr_u2031_ = recoveredValue7;
         this.spr_u201D_ = recoveredValue1;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue17 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spruir.spr_u2156__u201C_((java.lang.String)(("\u0011|/|+e*20s#2!|'}1|0w6w (d"))))))))).append((java.lang.String)((com.spire.presentation.packages.sprvan.spr_u2594__u2501_((com.spire.presentation.packages.sprnvm)(arg0)))))))).toString())));
         throw recoveredValue17;
         }
      }
   }
}
