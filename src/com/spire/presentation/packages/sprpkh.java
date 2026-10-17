package com.spire.presentation.packages;

public class sprpkh extends sprqqe implements sprlm {
   private final int spr_u2020_;
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 0;
   private final sprco spr_u201D_;
   public static final int spr_u2031_ = 1;

   public int spr_u2530__u232C_/* $VF was: spr┰⌬ */() {
      return this.spr_u2020_;
   }

   

   public static sprpkh spr_u21C7__u232E_/* $VF was: spr⇇⌮ */(sprzhh sprzhh) {
      return new sprpkh(1, sprzhh);
   }

   public static sprpkh spr_u2156__u232D_/* $VF was: spr⅖⌭ */() {
      return new sprpkh(2, sprpen.spr_u2031_);
   }

   public static sprpkh spr_u2505__u232E_/* $VF was: spr┅⌮ */(sprjfh sprjfh) {
      return new sprpkh(0, sprjfh);
   }

   public static com.spire.presentation.packages.sprpkh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprpkh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprpkh)(null);
         } else {
            com.spire.presentation.packages.sprpkh recoveredValue3 = new com.spire.presentation.packages.sprpkh((com.spire.presentation.packages.sprnvm)((com.spire.presentation.packages.sprnvm.spr_u233E__u224B_((java.lang.Object)(arg0), (int)(128)))));
            return (com.spire.presentation.packages.sprpkh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprpkh recoveredValue4 = (com.spire.presentation.packages.sprpkh)(arg0);
         return (com.spire.presentation.packages.sprpkh)(recoveredValue4);
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprycn(this.spr_u2020_, this.spr_u201D_);
   }

   public sprco spr_uFEFF__u2014__u232D_/* $VF was: spr﻿—⌭ */() {
      return this.spr_u201D_;
   }


   public sprpkh(int arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u2020_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }

   private sprpkh(com.spire.presentation.packages.sprnvm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      this.spr_u2020_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprpkh)(this)).spr_u2020_;
      switch ((int)(recoveredValue1)) {
         case 0: {
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               continue looprecoveredValue2;
            } else {
               com.spire.presentation.packages.sprqqe recoveredValue3 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
               com.spire.presentation.packages.sprjfh recoveredValue4 = com.spire.presentation.packages.sprjfh.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
               this.spr_u201D_ = recoveredValue4;
               return;
            }
         }
         }
         case 1: {
         com.spire.presentation.packages.sprqqe recoveredValue5 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
         com.spire.presentation.packages.sprzhh recoveredValue6 = com.spire.presentation.packages.sprzhh.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         this.spr_u201D_ = recoveredValue6;
         return;
         }
         case 2: {
         com.spire.presentation.packages.sprqqe recoveredValue7 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
         com.spire.presentation.packages.sprfan recoveredValue8 = com.spire.presentation.packages.sprpen.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
         this.spr_u201D_ = recoveredValue8;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue18 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprdfj.spr_u2156__u201C_((java.lang.String)((":t%{?s7:0r<s0\u007fsl2v&\u007fs"))))))))).append((int)((((com.spire.presentation.packages.sprpkh)(this)).spr_u2020_)))))).toString())));
         throw recoveredValue18;
         }
      }
   }
}
