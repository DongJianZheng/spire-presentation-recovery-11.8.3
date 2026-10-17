package com.spire.presentation.packages;

public class sprlfh extends sprqqe implements sprlm {
   public static final int spr_u201C_ = 2;
   private final sprco spr_u2018_;
   public static final int spr_u2020_ = 1;
   public static final int spr_u2026_ = 0;
   private final int spr_u203C_;
   public static final int spr_u201D_ = 3;
   public static final int spr_u2031_ = 4;

   public int spr_u2530__u232C_/* $VF was: spr┰⌬ */() {
      return this.spr_u203C_;
   }

   public static sprlfh spr_u257A__u232D_/* $VF was: spr╺⌭ */(sprhgh sprhgh) {
      return new sprlfh(1, sprhgh);
   }

   

   public static sprlfh spr_u25A8__u232D_/* $VF was: spr▨⌭ */(sprcih sprcih) {
      return new sprlfh(2, sprcih);
   }

   public static sprlfh spr_u254B__u232D_/* $VF was: spr╋⌭ */(sprhhh sprhhh) {
      return new sprlfh(0, sprhhh);
   }

   public static sprlfh spr_u257E__u232D_/* $VF was: spr╾⌭ */(sprcih sprcih) {
      return new sprlfh(3, sprcih);
   }

   public static sprlfh spr_u00AE__u232E_/* $VF was: spr®⌮ */(sprcih sprcih) {
      return new sprlfh(4, sprcih);
   }

   public static com.spire.presentation.packages.sprlfh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprlfh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprlfh)(null);
         } else {
            com.spire.presentation.packages.sprlfh recoveredValue3 = new com.spire.presentation.packages.sprlfh((com.spire.presentation.packages.sprnvm)((com.spire.presentation.packages.sprnvm.spr_u233E__u224B_((java.lang.Object)(arg0), (int)(128)))));
            return (com.spire.presentation.packages.sprlfh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprlfh recoveredValue4 = (com.spire.presentation.packages.sprlfh)(arg0);
         return (com.spire.presentation.packages.sprlfh)(recoveredValue4);
      }
   }

   public sprco spr_u2529__u232D_/* $VF was: spr┩⌭ */() {
      return this.spr_u2018_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprycn(this.spr_u203C_, this.spr_u2018_);
   }


   private sprlfh(com.spire.presentation.packages.sprnvm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      this.spr_u203C_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprlfh)(this)).spr_u203C_;
      switch ((int)(recoveredValue1)) {
         case 0: {
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               continue looprecoveredValue2;
            } else {
               com.spire.presentation.packages.sprqqe recoveredValue3 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
               com.spire.presentation.packages.sprhhh recoveredValue4 = com.spire.presentation.packages.sprhhh.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
               this.spr_u2018_ = recoveredValue4;
               return;
            }
         }
         }
         case 1: {
         com.spire.presentation.packages.sprqqe recoveredValue5 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
         com.spire.presentation.packages.sprhgh recoveredValue6 = com.spire.presentation.packages.sprhgh.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         this.spr_u2018_ = recoveredValue6;
         return;
         }
         case 2: case 3: case 4: {
         com.spire.presentation.packages.sprqqe recoveredValue7 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
         com.spire.presentation.packages.sprcih recoveredValue8 = com.spire.presentation.packages.sprcih.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
         this.spr_u2018_ = recoveredValue8;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue18 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spruoo.spr_u2156__u201C_((java.lang.String)(("oHpGjOb\u0006eNiOeC&PgJsC&"))))))))).append((int)((((com.spire.presentation.packages.sprlfh)(this)).spr_u203C_)))))).toString())));
         throw recoveredValue18;
         }
      }
   }

   public sprlfh(int arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u203C_ = arg0;
      this.spr_u2018_ = arg1;
      return;
   }
}
